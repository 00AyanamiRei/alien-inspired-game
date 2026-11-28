# Alien-Inspired Game

**Alien-Inspired Game** is a 2D pixel-art adventure game written in Java and inspired by the _Alien_ universe. The player explores a station, collects items and ammunition, opens doors, and fights aliens.

This project was created to study object-oriented programming and the Gamelib game framework.

## Features

- Explore the station using TMX-format maps.
- Control the character and shoot weapons.
- Manage an inventory and collect resources.
- Use doors, locks, and access cards.
- Encounter aliens with random or observing artificial intelligence.
- Track health, ammunition, and usable items.
- Play multiple game scenarios with character and object animations.

## Technologies

- Java 11
- Gradle 6.6.1
- Gamelib Framework 2.6.1
- LWJGL/LWJGL2 backend

## Requirements

- JDK 11 or a compatible newer Java version
- Graphics-mode support and a keyboard

## Running the Game

### Windows

```bat
gradlew.bat run
```

### Linux or macOS

```bash
./gradlew run
```

Alternatively, build the project:

```bash
./gradlew build
```

The compiled JVM application is launched through the Gradle application plugin.

## Controls

| Key        | Action                         |
| ---------- | ------------------------------ |
| Arrow keys | Move the character             |
| Enter      | Pick up an item                |
| Backspace  | Drop an item                   |
| S          | Move an item into the backpack |
| U          | Use a nearby item              |
| B          | Use an item from the backpack  |
| Space      | Shoot                          |
| Esc        | Exit the game                  |

## Project Structure

```text
src/main/java/
└── sk/tuke/kpi/oop/game/
    ├── actions/       Character and item actions
    ├── behaviours/    Alien behaviors
    ├── characters/    Player and enemies
    ├── controllers/   Keyboard controls
    ├── items/         Items and inventory
    ├── openables/     Doors and locks
    ├── scenarios/     Game scenarios
    └── weapons/       Weapons and ammunition

src/main/resources/
├── maps/              Maps and tilesets
└── sprites/           Character and object sprites
```

## License

The project code is distributed under the MIT License. See [LICENSE](LICENSE).

Dependencies and resources have their own licenses or sources. Before redistributing the project, verify the rights for the sprites, tilesets, and Gamelib, because the project license does not change the licensing terms of third-party components.
