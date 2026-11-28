package chess;

import javafx.scene.media.AudioClip;
import java.io.File;
import java.nio.file.Path;


// Might rework if it poses a problem

public class AudioPlayer {
    public enum Sounds{
        MOVE,
        CAPTURE,
    }

    public void playSound(Sounds fileName){
        String folderPath0 = "%s.mp3".formatted(fileName.toString().toLowerCase());
        Path folderPath = Path.of("src","main","resources","sounds",folderPath0);
        System.out.println(folderPath);
        File file = new File(folderPath.toUri());
        AudioClip clip = new AudioClip(file.toURI().toString());
        clip.play();
    }
}
