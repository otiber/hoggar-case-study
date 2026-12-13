# Design decisions: Hoggar in code

One line per decision: the element (a UML element, a change request), what you wrote, and why.
"Why" names the rule, the multiplicity, the principle or the pattern, **and** what would go wrong
otherwise. Delete the example text.

## Session 1: from the models to code

| # | UML element (diagram, element) | What I wrote in the code | Why |
|---|---|---|---|
| 1 | Class diagram, `Project -- Student`, multiplicity `1..*` | | |
| 2 | Class diagram, `Student *-- Quota` (composition) | | |
| 3 | Class diagram, `User` written in italics | | |
| 4 | Class diagram, `Period` (data type) | | |
| 5 | Class diagram, `Booking.reservationId [0..1]` | | |
| 6 | Class diagram, `Node -- Booking`, navigability | | |
| 7 | Sequence diagram UC-1, reply "booking or nothing" of `hold` | | |
| 8 | Sequence diagram UC-1, `alt` fragments | | |
| 9 | State machine, a transition with a guard | | |
| 10 | State machine, an event in a state with no such transition | | |

Where the models were silent (at least two), and what you decided:

1.
2.

P-1 (optional), the threads test: with synchronization ___ failed rounds; without it ___ / ___ / ___.
What this proves, and what it does not prove:

## Session 2: principles in code

| CR | Classes created or changed | Principle | What would go wrong with the obvious edit |
|---|---|---|---|
| CR-1 | | | |
| CR-2 | | | |
| CR-3 | | | |
| CR-4 | | | |

Tests of earlier sessions that you had to change, and why that was legitimate:

LSP critique (L-1 to L-4): violates / respects, and the caller that breaks:

## Session 3: patterns in code

| CR | Pattern (or none) | Participants in your code (role -> class) | The variation it absorbs | Its cost |
|---|---|---|---|---|
| CR-5 | | | | |
| CR-6 | | | | |
| CR-7 | | | | |
| CR-8 | | | | |

"Pattern or not?" (Q1 to Q6): keep / drop, and the reason:
