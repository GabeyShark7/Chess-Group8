# Chess-Group8
A simple chess game for CSC-331 (Group #8)

# NOTES (Aidan):

Added Sounds. 

Added a new "dependency" to the pom.xml file. being javafx-media.

If I did it wrong and yall know, tell me because I have zero clue.

When I was looking how to do that I saw that we should have a "module-info.java" file, that makes people require javafx before they run the program, instead of them not having it and it crashing.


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



test