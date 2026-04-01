# Design System Specification: The Ethereal Productivity Framework

## 1. Overview & Creative North Star: "The Digital Curator"
This design system moves away from the utilitarian "grid of boxes" common in productivity apps. Our Creative North Star is **The Digital Curator**. We treat a To-Do list not as a junk drawer of tasks, but as a high-end editorial gallery of intentions.

To achieve this, we break the "template" look by utilizing:
*   **Intentional Asymmetry:** Off-center headings and varied card widths in 2-pane layouts to create a rhythmic, rather than repetitive, flow.
*   **Fluidity over Friction:** Transitions between states (e.g., pending to complete) must feel like ink washing away, using soft blurs and tonal shifts rather than harsh mechanical movements.
*   **Bespoke Minimalism:** We use the silence of white space as a structural element. The goal is a UI that feels "whisper-quiet" but functionally authoritative.

---

## 2. Colors: Tonal Depth & The "No-Line" Rule
The palette is built on deep, almost black tones (`primary`), supported by an earthy forest green (`secondary`), accented by a bright yellow (`tertiary`), grounded by pure white (`neutral`).

### The "No-Line" Rule
**Explicit Instruction:** Designers are prohibited from using 1px solid borders for sectioning or containment.
*   **The Method:** Boundaries must be defined solely through background color shifts. For example, a task list sitting on `surface` (#f7f9fb) should be contained within a section set to `surface-container-low` (#f2f4f6).
*   **Tonal Transitions:** Use the `surface-container` tiers to guide the eye. Importance is signaled by brightness: the most "active" content sits on `surface-container-lowest` (pure #ffffff).

### Surface Hierarchy & Nesting
Treat the UI as physical layers of frosted glass.
*   **Base Layer:** `surface` (#f7f9fb)
*   **Mid-Ground (Navigation/Sidebar):** `surface-container` (#eceef0)
*   **Focus Area (The Task Card):** `surface-container-lowest` (#ffffff)

### The Glass & Signature Textures
*   **Glassmorphism:** Use `surface_variant` at 60% opacity with a `20px` backdrop-blur for floating action menus or navigation bars. This allows the deep indigos of the primary palette to bleed through softly.
*   **Signature Gradients:** Main CTAs (like "Create Task") should not be flat. Apply a subtle linear gradient from `primary` (#24187c) to `primary_container` (#3b3392) at a 135-degree angle to give the element a "soul."

---

## 3. Typography: Editorial Authority
We utilize **Inter** for its mathematical precision and neutral "high-fashion" legibility.

*   **Display & Headlines:** Use `display-md` (2.75rem) for empty states or "Good Morning" greetings. Tighten the letter-spacing to `-0.02em` to give it a premium, compressed feel.
*   **Titles:** `title-lg` (1.375rem) is used for task names. It must feel like a headline in a boutique magazine—bold and clear.
*   **The Body-Label Contrast:** Pair `body-md` (0.875rem) for task descriptions with `label-sm` (0.6875rem) in all-caps with `0.05em` tracking for metadata like "DUE DATE" or "CATEGORY." This contrast creates an immediate visual hierarchy without needing bold weights.

---

## 4. Elevation & Depth: Tonal Layering
Traditional shadows are a fallback; tonal stacking is the primary driver of depth.

*   **The Layering Principle:** Place a `surface-container-lowest` card on a `surface-container-low` background. The subtle shift from #ffffff to #f2f4f6 provides all the separation needed for a minimalist aesthetic.
*   **Ambient Shadows:** For "floating" elements like a Floating Action Button (FAB) or a Modal, use a high-dispersion shadow:
    *   `box-shadow: 0 12px 32px rgba(25, 28, 30, 0.06);`
    *   The shadow is tinted by the `on-surface` color (#191c1e) at extremely low opacity to mimic natural light.
*   **The Ghost Border:** If a divider is required for accessibility, use `outline-variant` (#c8c4d4) at **15% opacity**. This creates a "suggestion" of a line rather than a hard break.

---

## 5. Components

### Task Cards & Lists
*   **Constraint:** Zero divider lines.
*   **Structure:** Use vertical white space (Spacing `4` or `5`) to separate tasks. When a task is hovered or selected, shift its background from `surface` to `primary_fixed` (#e3dfff) with a `lg` (1rem) corner radius.

### Buttons
*   **Primary:** Gradient-filled (Primary to Primary-Container), `full` (pill) radius.
*   **Secondary:** No background, `on-primary-fixed-variant` text, with a `surface-container-high` background on hover.

### 2-Pane Adaptive Layout
*   **Left Pane (Navigation/Lists):** `surface-container` background.
*   **Right Pane (Details/Editor):** `surface` background.
*   **The "Overlap" Effect:** In 2-pane mode, the detail card in the right pane should have a `xl` (1.5rem) radius and "float" slightly over the background to signify its role as the active work surface.

### Checkboxes
*   Instead of a standard box, use a circular "Ring" using `outline`. When checked, it morphs into a solid `primary` circle with a `soft_lavender` checkmark. The animation must be a "scale-in" with a slight bounce (cubic-bezier 0.34, 1.56, 0.64, 1).

---

## 6. Do’s and Don’ts

### Do:
*   **Do** use the `16` (5.5rem) spacing token for top-level page margins to create a gallery-like "breathing" effect.
*   **Do** use `tertiary` (#4a2000) sparingly as an accent for "High Priority" flags—it provides a sophisticated "Burnt Sienna" contrast to the indigos.
*   **Do** favor `surface-tint` for subtle overlays to maintain color harmony.

### Don't:
*   **Don't** use pure black (#000000) for text. Use `on-surface` (#191c1e) to maintain the soft, premium feel.
*   **Don't** use `none` or `sm` roundedness for interactive elements. This system requires `md` (0.75rem) or higher to feel "fluid."
*   **Don't** use "Drop Shadows" on flat cards sitting on the base background; use background-color nesting instead.