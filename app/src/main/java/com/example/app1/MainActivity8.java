package com.example.app1;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity8 extends AppCompatActivity {
    ImageView imgChat;
    ImageView imgChien;

    MediaPlayer mpChat, mpChien;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main8);
        imgChat = findViewById(R.id.imgChat);
        imgChien = findViewById(R.id.imgChien);
        mpChat = MediaPlayer.create(getApplicationContext(), R.raw.chat);
        mpChien = MediaPlayer.create(getApplicationContext(), R.raw.chien);

        imgChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Vous avez cliquer sur le chat", Toast.LENGTH_SHORT).show();
                mpChat.start();
            }
        });
        imgChien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Vous avez cliquer sur le chien", Toast.LENGTH_SHORT).show();
                mpChien.start();
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}