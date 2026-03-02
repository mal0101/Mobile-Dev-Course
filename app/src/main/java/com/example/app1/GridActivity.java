package com.example.app1;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class GridActivity extends AppCompatActivity {

    private ArrayList<String> countries;
    private ArrayAdapter<String> adapter;
    private GridView gridView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid);

        countries = new ArrayList<>(Arrays.asList(
                "Algeria", "Angola", "Argentina", "Australia", "Brazil",
                "Canada", "China", "Colombia", "DR Congo", "Egypt",
                "Ethiopia", "France", "Germany", "Ghana", "India",
                "Indonesia", "Iran", "Italy", "Japan", "Kenya",
                "Libya", "Mexico", "Morocco", "Mozambique", "Nigeria",
                "Pakistan", "Peru", "Philippines", "Russia", "Saudi Arabia",
                "Senegal", "South Africa", "Spain", "Sudan", "Tanzania",
                "Thailand", "Turkey", "Uganda", "Ukraine", "United Kingdom",
                "United States", "Uzbekistan", "Venezuela", "Vietnam", "Yemen",
                "Zambia", "Zimbabwe", "Tunisia", "Iraq", "Syria"
        ));

        gridView = findViewById(R.id.gridView);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, countries);
        gridView.setAdapter(adapter);

        // Toast on click
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(getApplicationContext(), countries.get(position), Toast.LENGTH_SHORT).show();
            }
        });

        // Long click: Edit or Delete
        gridView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, final int position, long id) {
                showEditDeleteDialog(position);
                return true;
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
                    Toast.makeText(GridActivity.this, "Added: " + name, Toast.LENGTH_SHORT).show();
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
                    Toast.makeText(GridActivity.this, "Deleted", Toast.LENGTH_SHORT).show();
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
                    Toast.makeText(GridActivity.this, "Updated: " + name, Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}