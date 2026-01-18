# Hytale Hologram Plugin

A Hytale plugin that allows you to create floating text holograms with Minecraft-style color codes and formatting.

## Features

- Create holograms with custom text
- Minecraft-style color codes support (`&a`, `&c`, `&e`, etc.)
- Multi-line support using `\n` or `|`
- In-memory storage (lightweight)
- List and remove holograms

## Commands

### Creating a Hologram
- `/holo <text>` - Creates a hologram at your current location with the specified text

Example:
```
/holo &aHello &bWorld!
```

### Listing Holograms
- `/hololist` - Shows all existing holograms with their IDs and locations

### Removing a Hologram
- `/holorem <id>` - Removes a hologram by its ID (get IDs from `/hololist`)

Example:
```
/holorem abc123-def456-ghi789-jkl012
```

## Color Codes

Use `&` followed by a character for colors:
- `&0` - Black
- `&1` - Dark Blue
- `&2` - Dark Green
- `&3` - Dark Aqua
- `&4` - Dark Red
- `&5` - Dark Purple
- `&6` - Gold
- `&7` - Gray
- `&8` - Dark Gray
- `&9` - Blue
- `&a` - Green
- `&b` - Aqua
- `&c` - Red
- `&d` - Light Purple
- `&e` - Yellow
- `&f` - White
- `&l` - Bold
- `&m` - Strikethrough
- `&n` - Underline
- `&o` - Italic
- `&r` - Reset

## Examples

### Create a simple colored hologram:
```
/holo &aHello &bWorld!
```

### Create a multi-line hologram:
```
/holo &lBold Text&r\n&oItalic Line 2
```

### Create a hologram with multiple colors:
```
/holo &6Gold|&cRed|&9Blue
```

### List all holograms:
```
/hololist
```

### Remove a hologram:
```
/holorem abc123-def456-ghi789-jkl012
```

## Setup

### 1. Build the Plugin

```bash
./gradlew build
```

### 2. Run the Server

```bash
./gradlew runServer
```

## Important Notes

1. **In-Memory Storage**: Holograms are stored in-memory and will not persist between server restarts. This is a lightweight implementation for testing and development.

