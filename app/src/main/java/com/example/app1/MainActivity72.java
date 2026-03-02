package com.example.app1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity72 extends AppCompatActivity {
    Button btn72;
    TextView txt72_1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main72);
        btn72 = findViewById(R.id.btn72);
        txt72_1 = findViewById(R.id.txt72_1);
        btn72.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i72 = new Intent(getApplicationContext(), MainActivity7_1.class);
                startActivity(i72);
            }
        });
        Intent intent = getIntent();
        String s72_1 = intent.getStringExtra("k_71");
        String s72_2 = intent.getStringExtra("k72_2");
        String s72_3 = intent.getStringExtra("k72_3");
        txt72_1.setText("Bonjour "+ s72_1 + " Votre adresse mail est: " + s72_3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}