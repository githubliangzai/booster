# Booster Android Gradle Plugin 8.x Compatibility

This module provides compatibility support for Android Gradle Plugin (AGP) 8.x series.

## Supported Versions

- Android Gradle Plugin: 8.0 - 8.6+
- Gradle: 8.0+

## Key Features

- Full support for AGP 8.x internal APIs
- Namespace-aware variant configuration
- Enhanced artifact access through new Artifact API
- Compatible with Gradle 8.x configuration cache

## Version Mapping

| AGP Version | Minimum Gradle Version |
|:-----------:|:----------------------:|
| 8.0         | 8.0                    |
| 8.1         | 8.0                    |
| 8.2         | 8.2                    |
| 8.3         | 8.4                    |
| 8.4         | 8.6                    |
| 8.5+        | 8.7                    |

## Implementation Details

This module implements the `AGPInterface` by adapting to AGP 8.x specific APIs:

- **ComponentImpl Access**: Uses reflection to access internal component structure
- **Artifact Resolution**: Leverages `ArtifactsImpl.get()` and `getAll()` methods
- **Namespace Support**: Utilizes `component.namespace.get()` for application ID
- **Sealed Class Scanning**: Dynamically discovers artifact types from sealed class hierarchies

## Dependencies

- `booster-android-gradle-compat`: Core compatibility interfaces
- `com.android.tools.build:gradle:8.2.0`: AGP compile-time dependency
- `com.google.auto.service`: SPI annotation processor

## Usage

This module is automatically loaded via Java SPI when AGP 8.x is detected. No manual configuration required.
