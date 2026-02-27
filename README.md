# Chat Hider (Forge 1.7.10 / GTNH ExampleMod-style)

This is a small client-side-only chat filter for Minecraft Forge 1.7.10.
It listens to `ClientChatReceivedEvent` and cancels matching messages before they render.

Default hidden messages:
- `Jetpack engine on`
- `Jetpack engine off`

## Files

- `Tags.java`
- `ChatHiderMod.java`
- `CommonProxy.java`
- `ClientProxy.java`
- `client/ChatMessageFilterHandler.java`
- `config/ChatFilterConfig.java`
- `client/config/ConfigChangeHandler.java`
- `client/config/ChatFilterGuiFactory.java`

## Wiring into GTNH ExampleMod1.7.10

If you already have a project generated from the GTNH template:

1. Replace the package names (`com.example.chathider`) with your own package.
2. Either:
   - merge the logic into your existing `Tags`, main mod class, and proxy classes, or
   - rename these classes to match your current template.
3. Keep the `guiFactory` entry in the `@Mod` annotation if you want a Mods-menu config screen.
4. Build normally with `./gradlew build`.

## Behavior

- Uses plain substring filters by default.
- Supports optional regex filters too.
- Config lives in the usual Forge `.cfg` file.
- Includes a Forge config GUI via the Mods menu.
