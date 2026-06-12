# Leaves Be Gone (1.16.5 Fabric Backport)

This is a backport of the [Leaves Be Gone](https://github.com/Fuzss/leaves-be-gone) mod by Fuzss to Minecraft 1.16.5 Fabric.

## Features
- Quick leaf decay (0.25 to 1 second) after cutting down a tree.
- High performance: uses native block ticking.
- No external dependencies (other than Fabric API).
- Simple JSON configuration in `config/leavesbegone.json`.

## Configuration
The config file allows you to set the minimum and maximum decay delay (in ticks):
```json
{
  "minimumDecayTicks": 5,
  "maximumDecayTicks": 20
}
```

## License
Licensed under MPL-2.0 (Mozilla Public License 2.0).
