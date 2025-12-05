package musicPlayerAap;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;


import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;

import java.net.URL;
import java.util.ArrayList;

public class AppPanel extends JPanel {

    private ArrayList<SongModel> songList;
    private boolean isPlaying = false;
    
    SongPlayer sPlayer = new SongPlayer();
    Timer timer;
    JButton playPauseButton;
    JButton previousButton;
    JButton nextButton;
    ArrayList<SongModel> list = SongClient.convertSongs("https://itunes.apple.com/search?term=Arijit+singh&limit=25");
    int currentSongIndex = 0;
    BufferedImage songImage;

    AppPanel() {
        setLayout(null);
        setSize(600, 600);
        setBackground(Color.CYAN);

        ImageIcon start=new ImageIcon("photo/startButton1.png");
        playPauseButton = new JButton(start);
        playPauseButton.setBounds(250, 450, 47, 47);
        add(playPauseButton);
        
        ImageIcon Previous=new ImageIcon("photo/previousButton.jpg");
        previousButton = new JButton(Previous);
        previousButton.setBounds(175, 450, 47, 47);
        add(previousButton);
        
        ImageIcon Next=new ImageIcon("photo/nextButton.png");
        nextButton = new JButton(Next);
        nextButton.setBounds(325, 450, 47, 47);     
        add(nextButton);

        loadImage(list.get(currentSongIndex)._songImage);
        appLoop();
        buttonControls();
        setFocusable(true);
    }

    void appLoop() {
        timer = new Timer(80, (abc) -> {
            repaint();
        });
        timer.start();
    }

    void loadImage(String path) {
        try {
            songImage = ImageIO.read(new URL(path));
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void buttonControls() {
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(currentSongIndex!=list.size()-1) {
            		currentSongIndex++;
                    loadImage(list.get(currentSongIndex)._songImage);
            	} else {
            		currentSongIndex=0;
            	}
            }
        });
        previousButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(currentSongIndex!=0){
                currentSongIndex--;
                loadImage(list.get(currentSongIndex)._songImage);
                }else{
                    currentSongIndex=list.size()-1;
                }
                
            }
        });
        // playPauseButton.addActionListener(new ActionListener() {
        //     @Override
        //     public void actionPerformed(ActionEvent e) {
        //         sPlayer.callStart(list.get());//here u have to pass 2 variables one is the song url and the second one is the playing status of the song.
        //     }
        // });

        playPauseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //sPlayer.callStart();  // pass the list and the playing status
                sPlayer.playSong(list.get(currentSongIndex)._audioUrl);
            }
        });
    }

    void showText(Graphics pen, String data, int xPos, int yPos) {
        pen.drawString(data, xPos, yPos);
    }

    @Override
    protected void paintComponent(Graphics pen) {
        super.paintComponent(pen);
        pen.drawImage(songImage, 180, 90, 200, 200, null);
        pen.setFont(new Font("Raleway", Font.BOLD, 20));
        pen.setColor(Color.BLACK);
        showText(pen, list.get(currentSongIndex)._songName, 150, 350);
        showText(pen, list.get(currentSongIndex)._singerName, 150, 400);

    }
}
