# Chess-Group8
A simple chess game for CSC-331 (Group #8)

# NOTES (Aidan):
Board.makePiece() now additionally takes row and col, and directly places a new piece on the board,
instead of returning a new piece.

Pieces now have enum Rank rank, int row, and int col attributes. (I think enums are cool)

Board and Piece can now be printed.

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
