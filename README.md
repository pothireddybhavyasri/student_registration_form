<p align="center">
  <img src="./public/readme/animated-hero.svg" alt="Student Registration Form — Java Swing Desktop GUI. Capture student details. Validate selections. Confirm registration." width="100%">
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-Swing%20GUI-007BA7?style=flat-square&labelColor=050505&logo=openjdk&logoColor=F8FAFC">
  <img alt="AWT" src="https://img.shields.io/badge/Events-ActionListener-00A6D6?style=flat-square&labelColor=050505">
  <img alt="Branch" src="https://img.shields.io/badge/Source-javacode%20branch-8B5CF6?style=flat-square&labelColor=050505">
</p>

<h3 align="center">A clean Java Swing desktop application for capturing, validating, and confirming student enrollment details.</h3>

<p align="center">
  <a href="#-the-problem">The problem</a> ·
  <a href="#-the-solution">The solution</a> ·
  <a href="#-how-it-works">How it works</a> ·
  <a href="#-swing-form-controls">Swing Form Controls</a> ·
  <a href="#-workflow">Workflow</a> ·
  <a href="#-architecture">Architecture</a> ·
  <a href="#-local-setup--usage">Setup</a>
</p>

---

## ◆ The problem

Manual paper registration slips lead to illegible handwriting, missing course selections, and inconsistent student records.

Learning desktop UI development starts with building structured forms that handle user input cleanly:

**How do text fields, radio groups, combo boxes, and action events coordinate in Java Swing?**

---

## ◆ The solution

Student Registration Form (`StudentRegistration.java`) provides a responsive `GridLayout(6, 2, 10, 10)` Swing dialog for capturing and resetting student records:

- Text fields (`JTextField`) for student `Name` and `Age`
- Mutually exclusive `Male` / `Female` selection via `ButtonGroup` + `JRadioButton`
- Academic department dropdown (`JComboBox`) supporting `CSE`, `ECE`, `EEE`, `IT`, `MECH`, and `CIVIL`
- `Submit` button displaying a structured summary inside `JOptionPane.showMessageDialog`
- `Clear` button resetting text inputs, radio group selection, and course dropdown state

```text
Student Input (Name, Age)
       ↓
Gender Selection (ButtonGroup)
       ↓
Course Selection (JComboBox)
       ↓
ActionListener Event Dispatch
       ↓
JOptionPane Confirmation / Form Reset
       ↺
```

Source code (`StudentRegistration.java`) is hosted on the `javacode` branch of the repository.

---

## ◆ How it works

<p align="center">
  <b>Launch Frame → Enter Name & Age → Select Gender → Pick Course → Submit → Reset</b>
</p>

<table>
<tr>
<td width="33%" valign="top">

**Structured Grid**

Arranges labels and input widgets symmetrically using `GridLayout(6, 2, 10, 10)` inside a centered `JFrame`.

</td>
<td width="33%" valign="top">

**Grouped Radio State**

Enforces single-choice gender selection with `ButtonGroup` and defaults cleanly when cleared.

</td>
<td width="33%" valign="top">

**Department Selector**

Offers pre-populated engineering streams (`CSE`, `ECE`, `EEE`, `IT`, `MECH`, `CIVIL`) via `JComboBox`.

</td>
</tr>
<tr>
<td valign="top">

**Instant Confirmation**

Reads all active field values on `Submit` and renders a summary popup via `JOptionPane`.

</td>
<td valign="top">

**One-Click Reset**

Clears `nameField`, `ageField`, `ButtonGroup`, and `courseBox` cleanly when `Clear` is clicked.

</td>
<td valign="top">

**Zero External Deps**

Built purely with standard JDK `javax.swing.*` and `java.awt.*` packages.

</td>
</tr>
</table>

---

## ◆ Swing Form Controls

`StudentRegistration` extends `JFrame` and implements `ActionListener` to handle both form submission and reset events:

- Window initialized at `400x300` centered via `setLocationRelativeTo(null)`.
- Gender radio buttons grouped inside a dedicated `JPanel` and `ButtonGroup`.
- Supports instant re-entry after confirmation or reset.

<table>
<tr>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/swing-components.svg" alt="Form Input Components" width="100%"></td>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/event-handling.svg" alt="Submit & Clear Dispatch" width="100%"></td>
</tr>
</table>

---

## ◆ Workflow

<p align="center">
  <img src="./public/readme/workflow.svg" alt="Student Registration Form Workflow" width="100%">
</p>

A single `ActionListener` callback handles both confirmation dialogs and form resets predictably.

---

## ◆ Why Student Registration Form

Clean desktop forms teach how layout managers, component grouping, and event listeners interact.

Student Registration Form isolates these core Swing fundamentals in a single readable Java class.

**One JFrame. Clean GridLayout. Instant feedback.**

---

## ◆ Product

### Registration Window (`StudentRegistration`)

Configures `JFrame`, `GridLayout`, labels, input controls, and centered placement.

### Action Handler (`actionPerformed`)

Collects field states on `Submit` and resets inputs on `Clear`.

---

## ◆ Technology

| Layer | Technology |
| --- | --- |
| Language | Java (JDK) |
| UI Framework | Java Swing (`javax.swing.*`) & AWT (`java.awt.event.*`) |
| Layout | `GridLayout(6, 2, 10, 10)` |
| Source Branch | `javacode` (`StudentRegistration.java`) |

---

## ◆ Architecture

<p align="center">
  <img src="./public/readme/architecture.svg" alt="Student Registration Form System Architecture" width="100%">
</p>

- Source code resides on the `javacode` branch (`StudentRegistration.java`).

---

## ◆ Local Setup & Usage

Checkout the `javacode` branch where `StudentRegistration.java` is located:

```bash
git clone https://github.com/pothireddybhavyasri/student_registration_form.git
cd student_registration_form
git checkout javacode
javac StudentRegistration.java
java StudentRegistration
```

---

## ◆ Source

[**https://github.com/pothireddybhavyasri/student_registration_form**](https://github.com/pothireddybhavyasri/student_registration_form)

---

## ◆ Built with purpose

> **Great desktop tools start with clear layouts, predictable event handling, and immediate user feedback.**

**One JFrame. Clean controls. Instant registration summary.**
