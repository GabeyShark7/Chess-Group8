//Dont delete these or the images wont work
import javafx.scene.image.Image;
import java.io.InputStream;

public abstract class Piece {
    //When color is "white" the player is white
    //When color is "black" the player is black
    protected String color;
    protected Image image;

    public Piece (String color) {
        this.color = color;
        setImage();
    }

    //So each piece will be able to set an image extended from the piece class
    protected void setImage() {
        /*This basically translates the class name to match the naming of the image
        So look carefully when naming an image if you make a new one*/
        String name = getClass().getSimpleName().toLowerCase();
        //Images must be named like this and in this path in order to display properly
        String path = "/images/" + name + "_" + color + ".png";

        //Read the image files raw bytes
        InputStream stream = getClass().getResourceAsStream(path);
        if (stream != null) {
            image = new Image(stream);
        } else {
            //This will say the exact need path
            System.out.println("Missing image: " + path);
        }
    } 

    //Pretty self explanatory
    public Image getImage() {
        return image;
    }

    //Also pretty self explanatory
    public String getColor() {
        return color;
    }
}