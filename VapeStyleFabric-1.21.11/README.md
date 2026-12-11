# VapeStyle Fabric client mod

A clean, client-side Minecraft utility GUI for **Minecraft Java 1.21.11** and Fabric.

## Included
- Right Shift opens the category GUI.
- Eight categories: Combat, Render, Utility, Network, Favorites, World, Inventory, Profile.
- Clickable module switches and persistent enabled-state configuration.
- Toggle Sprint is implemented as a convenience feature.
- Save profile writes the current settings to `config/vapestyle.properties`.

## Important scope
This is an original Fabric mod, not the proprietary Vape client. It is **not an injector** and does not bypass anti-cheat or modify another process. The other listed modules currently provide working GUI/configuration toggles but are extension points; their feature logic is not implemented yet. No combat automation, aim assistance, packet manipulation, or anti-cheat evasion is included.

## Build
1. Install a Java 21 JDK.
2. Open this folder in IntelliJ IDEA as a Gradle project, or run `gradle build`.
3. The built mod JAR will be in `build/libs/`.
4. Install Fabric Loader for Minecraft 1.21.11 and place the JAR in your `.minecraft/mods` folder. Fabric API is also required.

Version pins are based on the current Fabric 1.21.11 documentation: Minecraft 1.21.11, Fabric Loader 0.18.1, Fabric API 0.141.1+1.21.11, and Loom 1.14.
