# Chess-Group8
A simple chess game for CSC-331 (Group #8)

# NOTES (Aidan):
Added Piece.checkValidMoves() to be used in future when determining check.

Changed Tile.setColor() to take an enum instead of a bool. adjusted all preexisting instances of method.

When selecting a piece, valid moves are now highlighted.

BUG: When piece row == col, valid squares in row aren't highlighted? I'll fix tmr. <--(Found the bug - "tiles[x][x]" on line 85 (Main.java) <--- Set it to tiles[x][y] - Gabe)

# NOTES (Gabe):
Mades a small bug fix.

Added a wood texture and a side panel system. (Used a github repo i found to generate the wood texture using noise maps in python)

Also added the ability to change highlighting next move based off whos turn it is.

Have not added pawn promotion, castling, en passant, check or checkmate yet.

# TO RUN:
Windows (PowerShell or Command Prompt):
.\mvnw.cmd clean javafx:run

Mac / Linux (or Git Bash on Windows):
./mvnw clean javafx:run
