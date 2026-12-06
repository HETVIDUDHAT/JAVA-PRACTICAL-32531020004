
interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

public class Question18 implements Camera, MusicPlayer {

    public void takePhoto() {
        System.out.println("Camera is taking a photo.");
    }

    public void playMusic() {
        System.out.println("Music player is playing music.");
    }

    public static void main(String[] args) {
        Question18 obj = new Question18();

        obj.takePhoto();
        obj.playMusic();
    }
}
