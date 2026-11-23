# Chess-Group8
A simple chess game for CSC-331 (Group #8)

# NOTES (Aidan):
Added Piece.checkValidMoves() to be used in future when determining check.

Changed Tile.setColor() to take an enum instead of a bool. adjusted all preexisting instances of method.

When selecting a piece, valid moves are now highlighted.

BUG: When piece row == col, valid squares in row aren't highlighted? I'll fix tmr.

# NTOES (Gabe):
All the pieces can move now. Click a piece then click where you want it to go and it switches turns after. White goes first.

Fixed the white pawns being black.

Still gotta do check, checkmate, castling and all that stuff so the king can just get taken right now lol.

It'd be great if someone can do the highlighting a next possible move. Im done for the day.

# TO RUN:
Windows (PowerShell or Command Prompt):
.\mvnw.cmd clean javafx:run

Mac / Linux (or Git Bash on Windows):
./mvnw clean javafx:run
