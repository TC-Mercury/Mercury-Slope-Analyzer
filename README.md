# Mercury Slope Analyzer

**Mercury Slope Analyzer** is a specialized desktop application built with Java Swing. It is designed to assist architects, engineers, and construction professionals in calculating roof slopes, converting angles, and analyzing rafter lengths with visual precision.

## Key Features

* **Dual Input System:** Calculates slope by entering either the **Angle (Degrees)** or **Slope Percentage (%)**. Automatically converts between the two units.
* **Dynamic Visual Analysis:** Utilizes `Java 2D API` (`Graphics2D`, `AffineTransform`) to render a real-time, scaled diagram of the roof slope.
* **Rafter Segmentation Logic:** Automatically analyzes a **10-meter span**, dividing it into **20 segments (50cm each)** to determine precise elevation at specific points.
* **Detailed Metrics:** Displays the "Rafter Length" (Hypotenuse) for both a single segment (50cm) and the total span (10m).
* **Validation & Safety:** Includes robust error handling for non-numeric inputs and logical constraints (0-45 degree limits) to prevent calculation errors.

## Tech Stack

* **Language:** Java
* **GUI Framework:** Swing (JFrame, JPanel)
* **Graphics:** Java AWT (Advanced rendering with Anti-Aliasing)
* **Math:** Trigonometric algorithmic logic for real-time conversion.

## Screenshots
<img width="1358" height="802" alt="Mercury Slope Analyzer" src="https://github.com/user-attachments/assets/9ff48da2-7629-4bc5-a8e0-5f1b7d2686b7" />
<img width="1357" height="802" alt="Mercury Slope Analyzer-1" src="https://github.com/user-attachments/assets/fd8849d1-2b09-4a01-a900-9e43388d121e" />

## Download & Run

You don't need to compile the code! Just download the executable Java file:

1. **[Download MercurySlopeAnalyzer.jar](https://github.com/TC-Mercury/Mercury-Slope-Analyzer/releases/download/v1.0.0/Mercury.Slope.Analyzer.jar)**
2. Double-click the file to run.
*(Requires Java Installed)*
