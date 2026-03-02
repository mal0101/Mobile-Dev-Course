package com.example.app1;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {
    EditText txt15, txt25;
    TextView txt35;
    Button btn55, btnsum, btn25, btn35, btn45;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);
        txt15 = findViewById(R.id.txt15);
        txt25 = findViewById(R.id.txt25);
        txt35 = findViewById(R.id.txt35);
        btn55 = findViewById(R.id.btn55);
        btnsum = findViewById(R.id.btnsum);
        btn25 = findViewById(R.id.btn25);
        btn35 = findViewById(R.id.btn35);
        btn45 = findViewById(R.id.btn45);

        btn55.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txt15.setText("");
                txt25.setText("");
                txt35.setText("");
            }
        });
        btnsum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer("+");
            }
        });
        btn25.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer("-");
            }
        });
        btn35.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer("*");
            }
        });
        btn45.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer("/");
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void calculer(String op) {
        String val1 = txt15.getText().toString();
        String val2 = txt25.getText().toString();

        if (val1.isEmpty() || val2.isEmpty()) {
            txt35.setText("Veuillez remplir les deux champs");
        }
        try {
            float num1 = Float.parseFloat(val1);
            float num2 = Float.parseFloat(val2);
            float res = 0;
            switch (op) {
                case "+":
                    res = num1 + num2;
                    break;
                case "-":
                    res = num1 - num2;
                    break;
                case "*":
                    res = num1*num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        txt35.setText("ERROR");
                        return;
                    }
                    res = num1/num2;
                    break;
            }
            txt35.setText(String.valueOf(res));
        } catch (NumberFormatException e) {
            txt35.setText("ERROR: INVALID NUMBER");
        }
    }
}