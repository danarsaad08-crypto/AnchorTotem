# AnchorTotem 1.0.0

A client-side Fabric HUD mod for Minecraft **1.21.11**.

## What it does
- Displays `Totem Counter: X` in the top-left corner by default.
- Counts Totems of Undying in the 36 main inventory slots (hotbar included) and offhand.
- Updates the count while playing.
- Uses Cloth Config through Mod Menu to edit the HUD X/Y position.
- Does not track other players and does not send pop notifications.

## Requirements
- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18.4 or newer
- Fabric API 0.141.3+1.21.11
- Cloth Config (Fabric)
- Mod Menu 17.0.0
- Java 21

## Build
Open this folder in a Gradle-capable IDE or terminal and run:

```bash
gradle build
```

The installable mod jar will be in `build/libs/AnchorTotem-1.0.0.jar`.

## Compatibility note
This first source build targets **1.21.11 only**. Minecraft 1.21 through 1.21.10 need separately compiled compatibility variants because Fabric/Minecraft HUD and mapping APIs change between releases. Do not install this 1.21.11 jar on earlier versions.
