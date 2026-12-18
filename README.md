# Kotlin Projects

A collection of hands-on Kotlin exercises and small projects from **Hyperskill by JetBrains Academy**. I use them to practice Kotlin and revisit software design fundamentals, from basic control flow to domain modeling and application architecture.

## Projects

Projects are grouped by the difficulty levels used in this repository.

### Easy

| Project | Focus |
| --- | --- |
| **Coffee Machine** | Console application with MVC separation, encapsulated machine state, typed results, and explicit interaction-state transitions. |
| **Simple Tic-Tac-Toe** | Game-state modeling, sealed interfaces, win-condition logic, and board analysis. |
| **Simple Chat Bot** | Console interaction, branching, loops, and input handling. |
| **Zookeeper** | Basic console output and control flow. |
| **My First Project with Kotlin** | Introductory calculations, including income and pricing. |
| **Kotlin Problems** | Short exercises on arrays, loops, and related fundamentals. |

### Medium

| Project | Focus |
| --- | --- |
| **Chuck Norris Cipher Encoder** | Text encoding and decoding using a zero-based representation. |

## Design highlights

**Coffee Machine** is an exercise in separating responsibilities:

- The **model** owns resources and business rules.
- The **controller** handles input, workflow, and state transitions.
- The **console view** formats prompts and results without directly changing the model.
- Sealed interfaces represent interaction states, prompts, and operation outcomes.

**Simple Tic-Tac-Toe** explores domain modeling and API design through typed game states, composable win-condition predicates, and immutable board analysis.

## Repository notes

This repository intentionally contains **Kotlin source files**, rather than IDE settings, build outputs, or full Gradle project configurations. It is primarily a collection of solutions for reading and reviewing, not a set of standalone, ready-to-build applications.

The difficulty folders reflect the exercise organization, not a claim about the complexity of every implementation.
