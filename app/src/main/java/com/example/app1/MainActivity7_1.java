package com.example.app1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity7_1 extends AppCompatActivity {
    Button btn71;
    EditText txti71;
    EditText txti71_2;
    EditText txti71_3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main71);
        btn71 = findViewById(R.id.btn71);
        txti71 = findViewById(R.id.txti71);
        txti71_2 = findViewById(R.id.txti71_2);
        txti71_3 = findViewById(R.id.txti71_3);
        btn71.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text1 = txti71.getText().toString();
                String text2 = txti71_2.getText().toString();
                String text3 = txti71_3.getText().toString();
                Intent i71 = new Intent(getApplicationContext(), MainActivity72.class);
                i71.putExtra("k_71", text1);
                i71.putExtra("k_71_2", text2);
                i71.putExtra("k_71_3", text3);
                startActivity(i71);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}