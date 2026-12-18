# Coffee Machine

A Kotlin command-line coffee machine simulator developed as a [Hyperskill](https://hyperskill.org/) exercise. Beyond the basic simulation, I used the project to explore **Model-View-Controller (MVC)**, encapsulation, and typed interaction workflows.

## Features

- Buy espresso, latte, or cappuccino, with distinct ingredient requirements and prices.
- Check available water, milk, coffee beans, disposable cups, and money.
- Refill supplies in a guided sequence.
- Collect accumulated money.
- Report the first missing resource when a purchase cannot be completed.
- Handle invalid menu choices and refill amounts without abandoning the current menu.
- Exit the application.

## Design

The application separates three responsibilities:

| Component | Responsibility |
| --- | --- |
| `CoffeeMachine` | Owns inventory and money, validates operations, checks resources, and performs sales. |
| `MachineController` | Interprets input, owns interaction state, coordinates operations, and determines the next prompt. |
| `ConsoleUI` | Reads input and renders prompts and results; it does not mutate the model directly. |

`Main.kt` creates the model and controller, turns the controller on, and starts the console loop.

### Explicit state and response types

`MachineState` is a sealed interface with `Off`, `Action`, `Coffee`, and `Filling(supply)` variants. The controller translates the current state into a `Prompt`, rather than exposing its state to the view.

Each input produces a `Response` containing:

- An optional `ActionResult` (for example, `SoldCoffee`, `GaveMoney`, `Display`, or `InvalidInput`).
- An optional `nextPrompt`; `null` ends the console loop.

`SellResult` distinguishes `Sold` from `Missing(supply)`, so the model reports a domain outcome and the view chooses its wording. `CoffeeOption.Back` is a typed navigation choice rather than a magic `null` value.

### Resource integrity

`CoffeeMachine` keeps its resource counters private and rejects negative initial reserves and refill amounts. Before a sale, it checks the required ingredients and disposable cups. A failed sale returns `Missing` without deducting inventory; a successful sale deducts supplies and adds the price to the money reserve.

### Input flow

The controller handles `buy`, `fill`, `take`, `remaining`, and `exit`. Filling proceeds through water, milk, coffee beans, and cups. Invalid input returns an error result while retaining the current interaction state. The console loop follows the response's next prompt instead of hard-coding the workflow.

## Kotlin concepts practiced

- Sealed interfaces and data objects for finite sets of outcomes and states
- Enums with associated values for coffee recipes
- Data classes for payload-bearing choices and responses
- Exhaustive `when` expressions
- Private mutable state and read-only snapshots of reserves
- Tail-recursive console interaction

## Source layout

The Kotlin files are under `Coffee Machine (Kotlin)/task/src/machine/` in this project directory. Start with `Main.kt`, then `MachineController.kt`, `CoffeeMachine.kt`, and `ConsoleUI.kt`.

## Notes

This is a learning exercise, not a production service. The repository intentionally tracks Kotlin sources rather than the full Gradle/Hyperskill project setup; a fresh clone may require recreating the build configuration to run it.
