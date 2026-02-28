package com.storm.lws;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {
    Button btnPlay;
    Button btnStop;
    Button btnPause;
    PlayerMusic playerMusic;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        btnPlay = findViewById(R.id.btnPlay);
        btnPause = findViewById(R.id.btnPause);
        btnPause.setEnabled(false);
        btnStop = findViewById(R.id.btnStop);
        btnStop.setEnabled(false);
        playerMusic=new PlayerMusic();
        intent = new Intent(this,PlayerMusic.class);

        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startService(intent);
                btnStop.setEnabled(true);
                btnPlay.setEnabled(false);
                btnPause.setEnabled(true);
            }
        });
        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stopService(intent);
                btnStop.setEnabled(false);
                btnPlay.setEnabled(true);
                btnPause.setEnabled(false);
            }
        });
        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startService(intent);
                btnStop.setEnabled(true);
                btnPlay.setEnabled(true);
                btnPause.setEnabled(false);

            }
        });


    }
}