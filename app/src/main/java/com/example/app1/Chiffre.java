package com.example.app1;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Chiffre extends AppCompatActivity {
    private ImageView[] images;
    private MediaPlayer[] audios;
    private final int[] imageIds = {
            R.id.img0, R.id.img1, R.id.img2, R.id.img3,
            R.id.img4, R.id.img5, R.id.img6, R.id.img7,
            R.id.img8, R.id.img9
    };
    private final int[] audioIds = {
            R.raw.a1, R.raw.a1, R.raw.a2, R.raw.a3,
            R.raw.a4, R.raw.a5, R.raw.a6, R.raw.a7,
            R.raw.a8, R.raw.a9
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chiffre);
        initializeViews();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.a1) {

        }
        return onOptionsItemSelected(item);
    }
    private void initializeViews() {
        images = new ImageView[10];
        audios = new MediaPlayer[10];
        for (int i = 0; i < 10; i++) {
            images[i] = findViewById(imageIds[i]);
            audios[i] = MediaPlayer.create(this, audioIds[i]);
            final int index=i;
            images[i].setOnClickListener(v->audios[index].start());
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        for (MediaPlayer audio : audios) {
            if (audio != null)
                audio.release();
        }
    }
}