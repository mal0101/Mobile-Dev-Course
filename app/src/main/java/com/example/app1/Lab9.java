package com.example.test;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity9 extends AppCompatActivity {

    Button btnList, btnGrid, btnSpinner, btnRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_9);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnList = findViewById(R.id.btn9List);
        btnGrid = findViewById(R.id.btn9Grid);
        btnSpinner = findViewById(R.id.btn9Spinner);
        btnRecyclerView = findViewById(R.id.btn9RecyclerView);

        btnList.setOnClickListener(v ->
                startActivity(new Intent(Activity9.this, ListActivity.class)));

        btnGrid.setOnClickListener(v ->
                startActivity(new Intent(Activity9.this, GridActivity.class)));

        btnSpinner.setOnClickListener(v ->
                startActivity(new Intent(Activity9.this, SpinnerActivity.class)));

        btnRecyclerView.setOnClickListener(v ->
                startActivity(new Intent(Activity9.this, activity9_recycler.class)));
    }
}