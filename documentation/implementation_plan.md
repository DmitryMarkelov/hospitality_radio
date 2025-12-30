
# Initialize Project and Customize UI

We successfully cloned the RadioWave repository and identified the project structure (Compose Multiplatform). The goal is to configure the project strings/assets and apply the requested UI styles (Fonts & Colors).

## User Review Required

> [!NOTE]
> The provided `index.css` contains multiple themes (Light, Dark, Midnight, OLED). I will map `root` to Light Theme and `dark` to Dark Theme in the Android app. Other themes (Midnight, OLED) will be omitted for now unless explicitly requested, as Android natively supports Light/Dark modes easiest.

## Proposed Changes

### Assets

#### [NEW] [product_sans_regular.woff2](file:///Users/dmitry_markelov/Downloads/radio/RadioWave/composeApp/src/commonMain/composeResources/font/product_sans_regular.woff2)
- Copy `tasks/product-sans-regular.woff2` to this location.

### Theme

#### [MODIFY] [Color.kt](file:///Users/dmitry_markelov/Downloads/radio/RadioWave/composeApp/src/commonMain/kotlin/org/onedroid/radiowave/app/theme/Color.kt)
- Update color palette to match `index.css`:
    - `bg-app` -> `Background` / `Surface`
    - `text-primary` -> `OnBackground` / `OnSurface`
    - `color-accent` -> `Primary`

#### [MODIFY] [Type.kt](file:///Users/dmitry_markelov/Downloads/radio/RadioWave/composeApp/src/commonMain/kotlin/org/onedroid/radiowave/app/theme/Type.kt)
- Define `ProductSans` font family using the resource.
- Set it as the default font for Typography.

#### [MODIFY] [Theme.kt](file:///Users/dmitry_markelov/Downloads/radio/RadioWave/composeApp/src/commonMain/kotlin/org/onedroid/radiowave/app/theme/Theme.kt)
- Ensure the `AppTheme` uses the updated colors and typography.

## Verification Plan

### Automated Tests
- Run `./gradlew assembleDebug` to verify the project builds with the new resources and code changes.

### Manual Verification
- Launch the app on an Android Emulator/Device.
- Verify:
    - Text is displayed in **Product Sans**.
    - Colors match the requested palette (Slate/Blue).
    - Light/Dark mode switching works and colors adapt accordingly.
