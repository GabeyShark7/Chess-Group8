# Chess-Group8
A simple chess game for CSC-331 (Group #8)

# NOTES (Aidan):
Piece color is now an enum, code updated accordingly. (This was kinda needed for what I did)

Implemented boolean[grid row][grid col][player color] array for checking what cells are being targeted currently by what player. For check and checkmate.

King cannot move itself into check. 

Discovered attacks are not implemented

Checkmate is not implemented

![readmesceenshot.png](readmesceenshot.png)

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
