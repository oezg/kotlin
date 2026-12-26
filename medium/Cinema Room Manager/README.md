# Cinema Room

A small Kotlin console application for managing cinema seating and ticket sales. Built as a JetBrains Academy practice project, with an emphasis on straightforward domain modeling and clean separation of responsibilities.

## Features

- Display the seating plan (`S` for available, `B` for purchased).
- Purchase a ticket by row and seat number.
- Reject invalid positions and already-purchased seats.
- Show the number and percentage of tickets sold, current income, and maximum possible income.

## Ticket pricing

- **60 seats or fewer:** all tickets cost **$10**.
- **More than 60 seats:** tickets in the front half of the rows cost **$10**; tickets in the remaining rows cost **$8**.
- For an odd number of rows, the front half uses integer division. For example, in a room with 9 rows, rows 1–4 have the front-row price.

## Design

The application deliberately keeps a small structure:

- **`Main.kt`** collects the configuration through the UI, creates the `Room`, and starts the interaction loop.
- **`ConsoleUI.kt`** handles console input, menus, and output formatting.
- **`Room.kt`** owns seat availability, pricing, ticket sales, and statistics.
- **`SellResult.kt`** models purchase outcomes with a sealed interface.
- **`Statistics.kt`** holds the statistics returned by the room.

`Room` keeps its mutable seating data private and exposes a read-only snapshot for display. Pricing rules are defined in one place and reused for sales and maximum-income calculations. The project avoids an extra service or manager layer because it would not add a meaningful responsibility at this scale.

## Usage

Run the `main()` function in `Main.kt` from a Kotlin-capable IDE or using your project's Kotlin build setup. Enter the number of rows and seats per row, then choose an option from the menu:

```text
1. Show the seats
2. Buy a ticket
3. Statistics
0. Exit
```

Room dimensions must be positive integers. Input is expected to be numeric where numbers are requested.

## Technology

- Kotlin
- Standard console input/output
