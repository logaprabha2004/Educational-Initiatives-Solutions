package structural.adapter;

public class MediaAdapter implements MediaPlayer {
    private AdvancedPlayer advancedPlayer = new AdvancedPlayer();
    private String format;

    public MediaAdapter(String format) {
        this.format = format;
    }

    public void play(String filename) {
        if (format.equalsIgnoreCase("mp4")) advancedPlayer.playMp4(filename);
        else new Mp3Player().play(filename);
    }
}
