# Java Shape Area Calculator & Manager

This is a Java-based Object-Oriented Programming (OOP) project designed to manage and calculate the properties of various geometric shapes. The project supports both **Command Line Interface (CLI)** and **Graphical User Interface (GUI)** interactions.

## 🚀 Features
* **OOP Principles:** Demonstrates effective use of Abstraction, Inheritance, and Interfaces.
* **Supported Shapes:** Supports 2D and 3D shapes (Circle and Cube).
* **Dual Interface:** * `AppCmd`: Command-line version for fast execution via arguments.
    * `AppGui`: Swing-based GUI for interactive user input.
* **Area & Volume Calculation:** Automatically calculates total surface area and volumes for specific shapes.

## 🛠️ Project Structure
The project is organized under the `CollageProject` package and follows this hierarchy:

* **Interfaces:**
    * `Drawable`: Defines the drawing behavior.
* **Abstract Classes:**
    * `Shape`: The base class for all shapes.
    * `ThreeDShape`: Specifically for 3D objects, adding volume capabilities.
* **Concrete Classes:**
    * `Circle`: Extends `Shape` for circular calculations.
    * `Cube`: Extends `ThreeDShape` for cubic calculations.
* **Main Apps:**
    * `AppCmd`: Entry point for CLI.
    * `AppGui`: Entry point for GUI.

## 💻 Usage

### 1. Command Line Version (AppCmd)
Run the program by passing arguments in the following format:
`[Number of shapes] [ShapeName] [Value] [ShapeName] [Value] ...`

**Example:**
```bash
java CollageProject.AppCmd 2 circle 10 cube 5
