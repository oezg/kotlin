# Zookeeper

A small console-based habitat viewer created as a [Hyperskill](https://hyperskill.org/) Kotlin exercise.

## What it does

- Stores ASCII-art descriptions for six animal habitats: camel, lion, deer, goose, bat, and rabbit.
- Accepts a habitat index from 0 to 5 and prints the corresponding scene.
- Continues accepting input until the user enters `exit`.

## Kotlin concepts

Multiline string literals, lists, indexing, console input/output, and tail recursion.

## Source

`Zookeeper (Kotlin)/task/src/Zookeeper.kt`

The implementation assumes valid numeric habitat indices; it does not validate malformed or out-of-range input. The repository includes only the tracked Kotlin sources, not a complete standalone build setup.
