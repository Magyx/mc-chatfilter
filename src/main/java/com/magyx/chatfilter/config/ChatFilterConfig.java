package com.magyx.chatfilter.config;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

public final class ChatFilterConfig {

    private static final String CATEGORY = Configuration.CATEGORY_GENERAL;
    private static final String[] DEFAULT_CONTAINS_FILTERS = new String[] {
            "Jetpack engine on",
            "Jetpack engine off"
    };

    private static Configuration configuration;
    private static File configFile;

    public static boolean enabled = true;
    public static boolean caseSensitive = false;
    public static boolean matchFormattedText = false;
    public static String[] containsFilters = DEFAULT_CONTAINS_FILTERS.clone();
    public static String[] regexFilters = new String[0];

    private ChatFilterConfig() {
    }

    public static void init(final File file) {
        if (configuration == null) {
            configuration = new Configuration(file);
            configFile = file;
        }
        sync();
    }

    public static void sync() {
        if (configuration == null) {
            return;
        }

        final Property enabledProp = configuration.get(
                CATEGORY,
                "enabled",
                true,
                "Master switch for the chat filter.");
        enabled = enabledProp.getBoolean(true);

        final Property caseSensitiveProp = configuration.get(
                CATEGORY,
                "caseSensitive",
                false,
                "If true, text matching is case-sensitive.");
        caseSensitive = caseSensitiveProp.getBoolean(false);

        final Property formattedTextProp = configuration.get(
                CATEGORY,
                "matchFormattedText",
                false,
                "If true, check formatted chat text (with formatting codes) instead of plain text.");
        matchFormattedText = formattedTextProp.getBoolean(false);

        final Property containsProp = configuration.get(
                CATEGORY,
                "containsFilters",
                DEFAULT_CONTAINS_FILTERS,
                "Hide a chat line if it contains any of these snippets.");
        containsFilters = clean(containsProp.getStringList());

        final Property regexProp = configuration.get(
                CATEGORY,
                "regexFilters",
                new String[0],
                "Optional Java regex patterns. A chat line is hidden if any pattern matches.");
        regexFilters = clean(regexProp.getStringList());

        if (configuration.hasChanged()) {
            configuration.save();
        }
    }

    public static boolean matches(final String rawText, final String formattedText) {
        if (!enabled) {
            return false;
        }

        final String haystack = matchFormattedText && formattedText != null ? formattedText : rawText;
        if (haystack == null || haystack.isEmpty()) {
            return false;
        }

        if (matchesContains(haystack)) {
            return true;
        }

        return matchesRegex(haystack);
    }

    private static boolean matchesContains(final String haystack) {
        final String normalizedHaystack = caseSensitive ? haystack : haystack.toLowerCase(Locale.ROOT);

        for (final String filter : containsFilters) {
            if (filter == null || filter.isEmpty()) {
                continue;
            }

            final String normalizedFilter = caseSensitive ? filter : filter.toLowerCase(Locale.ROOT);
            if (normalizedHaystack.contains(normalizedFilter)) {
                return true;
            }
        }

        return false;
    }

    private static boolean matchesRegex(final String haystack) {
        final int flags = caseSensitive ? 0 : Pattern.CASE_INSENSITIVE;

        for (final String regex : regexFilters) {
            if (regex == null || regex.isEmpty()) {
                continue;
            }

            try {
                if (Pattern.compile(regex, flags).matcher(haystack).find()) {
                    return true;
                }
            } catch (final PatternSyntaxException ignored) {
                // Ignore invalid regex entries so one bad pattern doesn't break the whole mod.
            }
        }

        return false;
    }

    private static String[] clean(final String[] input) {
        final List<String> cleaned = new ArrayList<String>();
        if (input != null) {
            for (final String value : input) {
                if (value == null) {
                    continue;
                }

                final String trimmed = value.trim();
                if (!trimmed.isEmpty()) {
                    cleaned.add(trimmed);
                }
            }
        }

        return cleaned.toArray(new String[cleaned.size()]);
    }

    public static Configuration getConfiguration() {
        return configuration;
    }

    public static String getConfigPath() {
        return configFile == null ? "" : configFile.getAbsolutePath();
    }
}
