package com.example.app1;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class SpinnerActivity extends AppCompatActivity {

    private ArrayList<String> countries;
    private ArrayAdapter<String> adapter;
    private Spinner spinner;
    private TextView tvSelected;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner);

        countries = new ArrayList<>(Arrays.asList(
                "Algeria", "Angola", "Argentina", "Australia", "Brazil",
                "Canada", "China", "Colombia", "DR Congo", "Egypt",
                "Ethiopia", "France", "Germany", "India", "Indonesia",
                "Iran", "Italy", "Japan", "Kenya", "Mexico",
                "Morocco", "Nigeria", "Pakistan", "Peru", "Philippines",
                "Russia", "Saudi Arabia", "South Africa", "Spain", "Sudan",
                "Tanzania", "Thailand", "Turkey", "Uganda", "Ukraine",
                "United Kingdom", "United States", "Uzbekistan", "Venezuela", "Vietnam"
        ));

        spinner = findViewById(R.id.spinner);
        tvSelected = findViewById(R.id.tvSelected);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, countries);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedPosition = position;
                tvSelected.setText("Selected: " + countries.get(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tvSelected.setText("Selected: none");
            }
        });

        // Add button
        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddDialog();
            }
        });

        // Long click on spinner: Edit or Delete selected item
        spinner.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                if (selectedPosition >= 0) {
                    showEditDeleteDialog(selectedPosition);
                }
                return true;
            }
        });
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Country");

        final EditText input = new EditText(this);
        input.setHint("Country name");
        builder.setView(input);

        builder.setPositiveButton("Add", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String name = input.getText().toString().trim();
                if (!name.isEmpty()) {
                    countries.add(name);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(SpinnerActivity.this, "Added: " + name, Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showEditDeleteDialog(final int position) {
        String[] options = {"Edit", "Delete"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(countries.get(position));
        builder.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    showUpdateDialog(position);
                } else {
                    countries.remove(position);
                    adapter.notifyDataSetChanged();
                    selectedPosition = -1;
                    tvSelected.setText("Selected: none");
                    Toast.makeText(SpinnerActivity.this, "Deleted", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.show();
    }

    private void showUpdateDialog(final int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Country");

        final EditText input = new EditText(this);
        input.setText(countries.get(position));
        builder.setView(input);

        builder.setPositiveButton("Update", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String name = input.getText().toString().trim();
                if (!name.isEmpty()) {
                    countries.set(position, name);
                    adapter.notifyDataSetChanged();
                    tvSelected.setText("Selected: " + name);
                    Toast.makeText(SpinnerActivity.this, "Updated: " + name, Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}