# Google Play Families Program — Kids Habits

## Designed for Families

Kids Habits is designed for children ages **3–7** and targets the [Google Play Designed for Families](https://support.google.com/googleplay/android-developer/answer/9893335) program.

### Age-appropriate content

- All habit and safety lessons (brush teeth, road safety, stranger danger, etc.) are curated in-app with no user-generated content.
- STORY, QUIZ, and STICKER modes contain **no third-party advertising**.

### COPPA compliance

- No personal information is collected from children without verifiable parental consent.
- Analytics and ads are gated behind the consent/onboarding flow in the app shell.
- Learning screens (`GameScreen` / `SchoolPlannerBoard`) do **not** display ads during active play.

### Advertising policy

- `AdBanner` may remain in the app shell (home, settings, post-level dialogs) for monetization of non-learning surfaces.
- **Recommendation:** Implement a **parent gate** (math problem or hold-to-unlock) before showing any interstitial or rewarded ad, especially when navigating away from learning content.
- Do not show ads on STORY / QUIZ / STICKER screens.

### Privacy

- See [PRIVACY_POLICY.md](PRIVACY_POLICY.md) for data handling details.
- Replace the stub `google-services.json` with your Firebase project before release.

### Store listing

- Set **Target audience** to ages 5 and under in Play Console.
- Enable **Designed for Families** and complete the Families Policy questionnaire.
- Declare ads and COPPA status accurately.
