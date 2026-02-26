package com.example.mp3;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    // Declare the MediaPlayer and Buttons
    MediaPlayer mediaPlayer;
    Button btnPlay, btnPause, btnStop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link the variables to the UI components
        btnPlay = findViewById(R.id.btnPlay);
        btnPause = findViewById(R.id.btnPause);
        btnStop = findViewById(R.id.btnStop);

        // Initialize the MediaPlayer with your audio file
        // Replace 'my_audio' with the exact name of your mp3 file
        mediaPlayer = MediaPlayer.create(this, R.raw.hotel_california);

        // PLAY BUTTON LOGIC
        btnPlay.setOnClickListener(v -> {
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        });

        // PAUSE BUTTON LOGIC
        btnPause.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });

        // STOP BUTTON LOGIC
        btnStop.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                // When you call stop(), the MediaPlayer needs to be re-initialized
                // to play again from the beginning.
                mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.hotel_california);
            }
        });
    }

    // Good practice: Release the media player when the app closes to free up memory
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}