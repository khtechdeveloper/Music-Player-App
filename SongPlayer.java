package musicPlayerAap;

// import java.util.ArrayList;
// import javafx.application.Application;
// import javafx.scene.media.Media;
// import javafx.scene.media.MediaPlayer;
// import javafx.stage.Stage;

// public class SongPlayer extends Application {
//     String args[];
//     boolean isPlaying = false;
//    // String musicUrl;
//        private ArrayList<SongModel> songList;
   
//        @Override
//        public void start(Stage arg0) {
//            try {
//                 String musicUrl = "https://audio-ssl.itunes.apple.com/itunes-assets/AudioPreview122/v4/25/cf/8b/25cf8b36-9dbc-685e-c278-ba0555064b1d/mzaf_10687199736926696665.plus.aac.p.m4a";
//                Media media = new Media(musicUrl);
//                MediaPlayer player = new MediaPlayer(media);
//                if (isPlaying == false) {
//                    player.play();
//                    isPlaying = true;
//                } else if (isPlaying == true) {
//                    player.pause();
//                    isPlaying = false;
//                }
//                // player.pause();
//                System.out.println("The song is playing");
//            } catch (Exception e) {
//                System.out.println("Song is not Playing " + e);
//            }
   
//        }
   
//        void callStart() {
//            launch(args);
//        }     
// }

import javafx.application.Platform;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SongPlayer {

    SongPlayer() {
        Platform.startup(() -> {
        });
    }

    boolean isPlaying = false;
    MediaPlayer player;

    void playSong(String musicUrl) {
        Platform.runLater(() -> {
            if (player == null || player.getMedia().getSource().equals(musicUrl) == false) {
                if (player != null) {
                    player.stop();
                }
                Media media = new Media(musicUrl);
                player = new MediaPlayer(media);
            }

            if (isPlaying == false) {
                player.play();
                System.out.println("Playing");
            } else if (isPlaying == true) {
                player.pause();
                System.out.println("Paused");
            }
            isPlaying = !isPlaying;
        });

    }
}