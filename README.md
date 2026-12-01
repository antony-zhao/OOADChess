# 1. Design Patterns
### Strategy Pattern

We are using the strategy pattern to define what 
moves each kind of piece can take. As an example, the
queen moves are basically a combination of rook and bishop 
moves. 

This is also very relevant for pawn promotion logic, where 
piece strategy needs to change partway through the game.

### Observer Pattern

We use this to log things like moves, captures, checks, and checkmates. 
This is then fed to a viewer created with Swing, allowing us to display the game in realtime.

### Factory Pattern

We use this to create our pieces, making it simple to create a lot pieces at once for setting up the board.

### Builder Pattern

We are using a builder pattern for the context for any events 
being observed in the game, since there are many possible options 
for moves that we might want to have reported, such as if a move 
captures a piece, is a check, or any combination of these.

### Singleton Pattern
Our event bus is a singleton like how we had it in Polymorphia.
We use this to manage our updates and feed them to the observer, allowing the display to stay up to date.
