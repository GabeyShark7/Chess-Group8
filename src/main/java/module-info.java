module chess {
    requires javafx.controls;
    requires javafx.media;
    requires java.desktop;
    
    opens images;

    exports chess;
}