# Design Notes

## Why `ArrayList`

The repositories hold small, changing collections of records in `ArrayList`, which grows as records are added and supports simple iteration. This storage is in memory only and is not saved after exit.

## Static members

`IdGenerator` keeps static counters and static methods because each ID sequence belongs to the application, not to an individual generator object. The entity ID counters are separate so student, course, and enrollment IDs each progress independently.

## Inheritance and polymorphism

`Student` extends `Person` and reuses its identity and contact fields through `super`. `Student` overrides `getDisplayName()` to include its batch, demonstrating runtime method overriding while keeping common person data in the base class.

## Package responsibilities

- `entity` contains the student, course, enrollment, and person data classes.
- `repository` owns the in-memory collections and basic data access.
- `service` contains application operations and business rules.
- `Main` displays the menu and handles user input/output.
- `exception` contains clear application exceptions for missing entities and invalid input.
- `util` contains the shared ID generator and input validation.
- `constants` contains the menu option numbers and shared application text.
- `enums` defines the fixed enrollment states.
