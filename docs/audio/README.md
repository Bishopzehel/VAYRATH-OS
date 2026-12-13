# VAYRATH Audio Identity — v0.1

The first VAYRATH sound collection contains three original synthesized WAV notification tones.

## Sound palette

| Asset | Display name | Intended character | Suggested role |
|---|---|---|---|
| `01_Imperial_Resonance.wav` | Imperial Resonance | Warm metallic strike with a bright harmonic answer | Default notification |
| `02_Command_Signal.wav` | Command Signal | Low electronic pulse with a precise ascending signal | Message / communication notification |
| `03_Sanctum_Bell.wav` | Sanctum Bell | Deep two-note bell with a longer atmospheric decay | Priority / important notification |

All three are selectable notification sounds. These roles are defaults, not restrictions.

## Design rules

- Keep notification sounds concise, recognizable, and non-intrusive.
- Preserve the obsidian / antique-gold visual identity in naming and presentation; do not add spoken voice or copyrighted samples.
- Use separate Android notification channels so users can assign a tone per notification category.
- Respect Android notification volume and user channel settings. Never force-play audio over user preferences.
- Avoid looping notification playback.
- Provide a silent option and retain the device's normal notification controls.

## Android integration plan

When the WAV assets are added to the Android project, place them in:
`app/src/main/res/raw/`

Use lowercase resource names:
- `imperial_resonance.wav`
- `command_signal.wav`
- `sanctum_bell.wav`

Expose them through Android notification-channel sound selection. Android notification channel settings are user-controlled after channel creation; changing a channel's sound may require users to change it in system settings or create a new channel ID.

## Asset status

The three preview WAV files have been generated and supplied as a separate download collection. This documentation commit does not embed those binary files into the APK. Binary asset import and device playback verification remain pending.
