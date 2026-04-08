# Design System Document: Prismatic Minimalism

## 1. Overview & Creative North Star
The Creative North Star for this design system is **"The Prismatic Gallery."** 

We are moving away from the "app-as-a-tool" aesthetic and toward "app-as-an-exhibit." The interface acts as a pristine, high-end gallery space—airy, expansive, and flooded with light—where the user’s content is the primary masterpiece. We reject the cluttered "container-heavy" layouts of standard mobile apps. Instead, we embrace intentional asymmetry, generous negative space, and high-contrast editorial typography. The signature gradient is not just a color; it is the "refracted light" that guides the user’s eye to the most critical interactions.

## 2. Colors & Tonal Architecture
The palette is built on a foundation of "Crisp Whites" and "Oxygenated Grays," allowing the signature spectrum to feel earned and impactful when it appears.

*   **The "No-Line" Rule:** To maintain a premium, editorial feel, **1px solid borders are strictly prohibited for sectioning.** Boundaries must be defined through background value shifts. For example, a `surface-container-low` section should sit against a `surface` background to denote a change in context. Let the change in tone do the heavy lifting.
*   **The Signature Spectrum:** Use the core gradient (Purple `#8A2BE2` → Blue `#40A4F4` → Pink `#FF84AA`) for primary actions and active states. This gradient represents the "soul" of the experience.
*   **Surface Hierarchy & Nesting:** Treat the UI as a series of physical layers.
    *   **Base:** `background` (#f8f9fa)
    *   **Level 1 (Sections):** `surface-container-low` (#f3f4f5)
    *   **Level 2 (Cards/Interaction):** `surface-container-lowest` (#ffffff)
*   **Signature Textures:** For Hero sections or high-impact areas, use a subtle 5% opacity "grain" overlay or a very soft linear gradient transitioning from `primary` to `primary-container` to add tactile depth that avoids the "flat" look of generic UI.

## 3. Typography: The Editorial Voice
We use **Manrope** as a geometric, modern workhorse. The hierarchy is designed to feel like a high-end magazine layout.

*   **Display & Headlines:** Use `display-lg` and `headline-lg` with tight letter-spacing (-0.02em) to create an authoritative, "branded" look. These should be set in `on-surface`.
*   **Body Copy:** Use `body-lg` for readability. Maintain a generous line-height (1.6x) to contribute to the "airy" feel.
*   **Labels:** Use `label-md` in `on-surface-variant` for metadata. The contrast between the heavy headlines and the light, spaced-out labels creates the "High-End Editorial" tension.

## 4. Elevation & Depth
Depth in this system is achieved through "Atmospheric Layering" rather than traditional skeuomorphism.

*   **The Layering Principle:** Instead of shadows, stack surface tiers. A `surface-container-lowest` card placed on a `surface-container` background creates a natural, soft lift.
*   **Ambient Shadows:** If a floating element (like a FAB or Menu) requires a shadow, it must be an "Ambient Glow." Use a 24px-32px blur with 4% opacity of the `on-surface` color. It should feel like a soft hum of light, not a drop shadow.
*   **The Ghost Border:** For high-density areas where containment is a functional necessity, use a 1px "Ghost Border" using the `outline-variant` token at **15% opacity**. It should be felt rather than seen.
*   **Glassmorphism:** For top navigation bars or floating action menus, use `surface` at 80% opacity with a `20px` backdrop-blur. This allows the signature gradient accents to "bleed" through the interface, keeping the experience integrated.

## 5. Components

### Buttons
*   **Primary:** Filled with the Signature Gradient. Text is `on-primary` (White). Rounding is `DEFAULT` (8px). Apply a subtle `primary-container` glow on hover.
*   **Secondary:** `surface-container-highest` background with `primary` colored text. No border.
*   **Tertiary:** No background. Text in `primary`.

### Input Fields
*   **Style:** Abandon the "box." Use `surface-container-lowest` as the fill. On focus, the bottom edge gains a 2px "Spectrum Line" using the signature gradient. Labels should use the floating `body-sm` style in `on-surface-variant`.

### Chips
*   **Action Chips:** Use `full` rounding (pill-shape). Background `surface-container-high`. Active state uses a soft tint of `primary_fixed`.

### Cards & Lists
*   **The Divider-Free Rule:** Dividers are forbidden. Use a 16px or 24px vertical gap from the spacing scale to separate list items. For cards, use a subtle shift from `surface` to `surface-container-low` to define the hit area.

### Signature Component: The Spectrum Progress Bar
*   Instead of a solid color bar, all progress indicators must use the signature gradient. This reinforces the "ToneShift" identity in every loading and progress state.

## 6. Do’s and Don’ts

### Do:
*   **Embrace White Space:** If a screen feels "crowded," double the padding. This system relies on breathing room.
*   **Use Asymmetry:** Place headlines slightly off-center or use varying card widths in a horizontal scroll to break the "grid" feel.
*   **Highlight with Intent:** Only one element per view should use the full signature gradient.

### Don’t:
*   **No Black:** Never use `#000000`. Use `on-background` (#191c1d) for the deepest tones to maintain the "airy" quality.
*   **No Hard Borders:** Avoid 100% opaque outlines. They trap the eye and ruin the "Prismatic" flow.
*   **No Over-Shadowing:** If you can see the shadow clearly, it’s too dark. Dial the opacity back until it nearly disappears.