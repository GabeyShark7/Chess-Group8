# Chess-Group8
A simple chess game for CSC-331 (Group #8)

# CURRENT LOOK

<img width="1404" height="754" alt="image" src="https://github.com/user-attachments/assets/49a17a1e-fce8-4f43-996f-ee5a97625ead" />

# NOTES (Aidan):

Added Sounds. 

Added a new "dependency" to the pom.xml file. being javafx-media.

If I did it wrong and yall know, tell me because I have zero clue.

When I was looking how to do that I saw that we should have a "module-info.java" file, that makes people require javafx before they run the program, instead of them not having it and it crashing.


# NOTES (Gabe):

Added pawn promotion (pick the piece in the side panel)

Added checkmate / stalemate screen with a New Game button

Fixed castling through check and an en passant bug

# TO RUN:
Windows (PowerShell or Command Prompt):
.\mvnw.cmd clean javafx:run

Mac / Linux (or Git Bash on Windows):
./mvnw clean javafx:run
