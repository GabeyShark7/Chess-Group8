# Chess-Group8
A simple chess game for CSC-331 (Group #8)

# NOTES (Aidan):
Board.makePiece() now additionally takes row and col, and directly places a new piece on the board,
instead of returning a new piece.

Pieces now have enum Rank rank, int row, and int col attributes. (I think enums are cool)

Board and Piece can now be printed.

# Notes (Gabe):
I made it so when you click on a cell it highlights that cell which we can use later on when implementing the pieces movement.

I have also added two canMove() methods, the rest should return false for now but we gonna have to fix that soon.

I've tried to comment as much as I can and I apologize if it's a mess. If it's jank, ask Claude. He knows better than me.

# TO RUN:
Windows (PowerShell or Command Prompt):
.\mvnw.cmd clean javafx:run

Mac / Linux (or Git Bash on Windows):
./mvnw clean javafx:run
