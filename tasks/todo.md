# Flappy Bird Watch Game - Implementation Plan

## Architecture: Clean Architecture + SOLID + Koin DI

### Layer structure
```
domain/     - pure Kotlin, no Android deps
data/       - Android sensor + game engine implementations
di/         - Koin modules
presentation/ - Compose UI + ViewModel
```

## Tasks

- [x] Write plan
- [x] Add Koin, coroutines, lifecycle deps to libs.versions.toml
- [x] Update app/build.gradle.kts with new deps
- [x] Create WatchGamesApp (Application + Koin init)
- [x] Domain: GameConfig, Bird, Pipe, GameState models
- [x] Domain: GameEngine interface (O, D principles)
- [x] Domain: SensorController interface (I, D principles)
- [x] Data: GyroSensorController (TYPE_ROTATION_VECTOR)
- [x] Data: FlappyBirdEngine (physics - gravity, pipes, collision)
- [x] DI: AppModule (Koin module wiring)
- [x] Presentation: FlappyBirdViewModel (game loop + sensor lifecycle)
- [x] Presentation: FlappyBirdScreen (Canvas rendering, overlays)
- [x] Presentation: GameActivity
- [x] Update MainActivity with Play button
- [x] Update AndroidManifest.xml
- [x] Update strings.xml

## SOLID mapping
- S: Bird/Pipe/GameState are pure data; GameEngine handles physics only; SensorController handles sensor only
- O: GameEngine + SensorController are interfaces — new implementations without modifying existing code
- L: GyroSensorController substitutable for any SensorController
- I: GameEngine and SensorController are narrow, focused interfaces
- D: ViewModel depends on GameEngine + SensorController abstractions, not concretions
