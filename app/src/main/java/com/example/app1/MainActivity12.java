package com.example.app1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity12 extends AppCompatActivity {
    ImageView imgBear, imgCat, imgDog, imgLion, imgPenguin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main12);
        imgBear = findViewById(R.id.imgBear);
        imgCat = findViewById(R.id.imgCat);
        imgDog = findViewById(R.id.imgDog);
        imgLion = findViewById(R.id.imgLion);
        imgPenguin = findViewById(R.id.imgPenguin);
        imgBear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAnimalDetail(
                        R.drawable.bear,
                        "L'ours est un grand mammifère carnivore de la famille des Ursidés."
                );
            }
        });
        imgCat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAnimalDetail(
                  R.drawable.chat,
                  "Le Chat est un petit mammifère carnivore domestique."
                );
            }
        });
        imgDog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAnimalDetail(
                  R.drawable.chien,
                        "Le chien est un mammifère domestique de la famille des Canidés. Fidèle compagnon de l'homme depuis des millénaires, il est réputé pour sa loyauté, son intelligence et sa capacité à être dressé pour diverses tâches."
                        );
            }
        });
        imgLion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAnimalDetail(
                        R.drawable.lion,
                        "Le lion est un grand félin carnivore surnommé 'le roi des animaux'. Vivant principalement en Afrique, il est reconnaissable à la crinière du mâle. Les lions vivent en groupe appelé troupe et sont d'excellents chasseurs."

                );
            }
        });

        imgPenguin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAnimalDetail(
                        R.drawable.penguin,
                        "Le manchot est un oiseau marin incapable de voler, vivant principalement dans l'hémisphère sud. Excellent nageur, il possède des ailes transformées en nageoires. Les manchots sont parfaitement adaptés à la vie aquatique et aux climats froids."

                );
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void openAnimalDetail(int imageResId, String description) {
        Intent intent = new Intent(getApplicationContext(), AnimalDetailActivity.class);
        intent.putExtra("IMAGE_ID", imageResId);
        intent.putExtra("DESC", description);
        startActivity(intent);
    }
}