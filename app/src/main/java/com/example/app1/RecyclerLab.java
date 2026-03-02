package com.example.test;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.*;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

public class activity9_recycler extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText search;
    TextView countText, btnPlus, btnMinus;
    ImageView btnEditIcon;

    ArrayList<String> cities = new ArrayList<>(Arrays.asList(
            "Assilah","Casablanca","Marrakech",
            "Rabat","Houceima","Nador","Ifrane"
    ));

    ArrayList<String> regions = new ArrayList<>(Arrays.asList(
            "Nord","Grand Casablanca","Marrakech-Safi",
            "Rabat-Salé","Rif","Oriental","Moyen Atlas"
    ));

    ArrayList<Integer> populations = new ArrayList<>(Arrays.asList(
            35000,3700000,1000000,577000,56000,161000,14000
    ));

    ArrayList<Integer> images = new ArrayList<>(Arrays.asList(
            R.drawable.city_assilah,
            R.drawable.city_casablanca,
            R.drawable.city_marrakech,
            R.drawable.city_rabat,
            R.drawable.city_houceima,
            R.drawable.city_nador,
            R.drawable.city_ifrane
    ));

    ArrayList<String> cityList;
    CityAdapter adapter;

    SharedPreferences sharedPreferences;
    Gson gson;

    boolean deleteMode = false;
    boolean editMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity9_recycler);

        recyclerView = findViewById(R.id.recyclerViewCities);
        search = findViewById(R.id.search);
        countText = findViewById(R.id.count);
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnEditIcon = findViewById(R.id.btnEditIcon);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        sharedPreferences = getSharedPreferences("RECYCLER_APP", MODE_PRIVATE);
        gson = new Gson();

        loadData();

        cityList = new ArrayList<>(cities);
        adapter = new CityAdapter();
        recyclerView.setAdapter(adapter);

        updateCount();

        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            @Override public void afterTextChanged(Editable s){}
            @Override
            public void onTextChanged(CharSequence s,int start,int before,int count){
                filter(s.toString());
            }
        });

        btnPlus.setOnClickListener(v -> showAddDialog());

        btnMinus.setOnClickListener(v -> {
            deleteMode = !deleteMode;
            editMode = false;
            Toast.makeText(this,
                    deleteMode ? "Mode suppression activé" : "Mode suppression désactivé",
                    Toast.LENGTH_SHORT).show();
        });

        btnEditIcon.setOnClickListener(v -> {
            editMode = !editMode;
            deleteMode = false;
            Toast.makeText(this,
                    editMode ? "Mode modification activé" : "Mode modification désactivé",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void updateCount() {
        countText.setText(cityList.size() + " villes");
    }

    private void filter(String text) {
        cityList.clear();
        for (String city : cities) {
            if (city.toLowerCase().contains(text.toLowerCase())) {
                cityList.add(city);
            }
        }
        updateCount();
        adapter.notifyDataSetChanged();
    }

    private String formatPopulation(int pop) {
        if (pop >= 1_000_000)
            return String.format(Locale.getDefault(),"%.1fM habitants", pop / 1_000_000.0);
        else if (pop >= 1_000)
            return String.format(Locale.getDefault(),"%.0fK habitants", pop / 1_000.0);
        else
            return pop + " habitants";
    }

    // ================= REFLECTION =================

    private ArrayList<String> getDrawableImageNames() {

        ArrayList<String> imageList = new ArrayList<>();
        Field[] fields = R.drawable.class.getFields();

        for (Field field : fields) {
            String name = field.getName();
            if (name.startsWith("city_")) {
                imageList.add(name);
            }
        }
        return imageList;
    }

    // ================= ADD DIALOG =================

    private void showAddDialog() {

        View dialogView = getLayoutInflater()
                .inflate(R.layout.dialog_add_city, null);

        EditText inputName = dialogView.findViewById(R.id.inputName);
        EditText inputRegion = dialogView.findViewById(R.id.inputRegion);
        EditText inputPopulation = dialogView.findViewById(R.id.inputPopulation);
        Spinner spinnerImage = dialogView.findViewById(R.id.spinnerImage);
        ImageView preview = dialogView.findViewById(R.id.imagePreview);

        ArrayList<String> imageNamesList = getDrawableImageNames();
        String[] imageNames = imageNamesList.toArray(new String[0]);

        ArrayAdapter<String> imageAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        imageNames);

        spinnerImage.setAdapter(imageAdapter);

        spinnerImage.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int resId = getResources().getIdentifier(
                        imageNames[position],
                        "drawable",
                        getPackageName()
                );
                preview.setImageResource(resId);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Ajouter une ville")
                .setView(dialogView)
                .setPositiveButton("Ajouter", null)
                .setNegativeButton("Annuler", null)
                .create();

        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {

            String name = inputName.getText().toString().trim();
            String region = inputRegion.getText().toString().trim();
            String popStr = inputPopulation.getText().toString().trim();

            if (name.isEmpty() || popStr.isEmpty()) {
                Toast.makeText(this,"Remplir tous les champs",Toast.LENGTH_SHORT).show();
                return;
            }

            for (String city : cities) {
                if (city.equalsIgnoreCase(name)) {
                    Toast.makeText(this,"Cette ville existe déjà !",Toast.LENGTH_LONG).show();
                    return;
                }
            }

            int population = Integer.parseInt(popStr);

            int imageResId = getResources().getIdentifier(
                    spinnerImage.getSelectedItem().toString(),
                    "drawable",
                    getPackageName()
            );

            cities.add(name);
            regions.add(region);
            populations.add(population);
            images.add(imageResId);
            cityList.add(name);

            saveData();
            updateCount();
            adapter.notifyDataSetChanged();

            dialog.dismiss();
        });
    }

    // ================= EDIT DIALOG =================

    private void showEditDialog(int position, int index) {

        View dialogView = getLayoutInflater()
                .inflate(R.layout.dialog_add_city, null);

        EditText inputName = dialogView.findViewById(R.id.inputName);
        EditText inputRegion = dialogView.findViewById(R.id.inputRegion);
        EditText inputPopulation = dialogView.findViewById(R.id.inputPopulation);
        Spinner spinnerImage = dialogView.findViewById(R.id.spinnerImage);
        ImageView preview = dialogView.findViewById(R.id.imagePreview);

        inputName.setText(cities.get(index));
        inputRegion.setText(regions.get(index));
        inputPopulation.setText(String.valueOf(populations.get(index)));

        ArrayList<String> imageNamesList = getDrawableImageNames();
        String[] imageNames = imageNamesList.toArray(new String[0]);

        ArrayAdapter<String> imageAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        imageNames);

        spinnerImage.setAdapter(imageAdapter);

        int currentImageResId = images.get(index);
        String currentImageName = getResources().getResourceEntryName(currentImageResId);
        int spinnerPosition = imageNamesList.indexOf(currentImageName);

        if (spinnerPosition >= 0)
            spinnerImage.setSelection(spinnerPosition);

        preview.setImageResource(currentImageResId);

        spinnerImage.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                int resId = getResources().getIdentifier(
                        imageNames[pos],
                        "drawable",
                        getPackageName()
                );
                preview.setImageResource(resId);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Modifier la ville")
                .setView(dialogView)
                .setPositiveButton("Modifier", null)
                .setNegativeButton("Annuler", null)
                .create();

        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {

            String newName = inputName.getText().toString().trim();
            String newRegion = inputRegion.getText().toString().trim();
            String popStr = inputPopulation.getText().toString().trim();

            if (newName.isEmpty() || popStr.isEmpty()) {
                Toast.makeText(this,"Remplir tous les champs",Toast.LENGTH_SHORT).show();
                return;
            }

            int newPopulation = Integer.parseInt(popStr);

            int imageResId = getResources().getIdentifier(
                    spinnerImage.getSelectedItem().toString(),
                    "drawable",
                    getPackageName()
            );

            cities.set(index, newName);
            regions.set(index, newRegion);
            populations.set(index, newPopulation);
            images.set(index, imageResId);
            cityList.set(position, newName);

            saveData();
            adapter.notifyItemChanged(position);

            dialog.dismiss();
        });
    }

    private void saveData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("cities", gson.toJson(cities));
        editor.putString("regions", gson.toJson(regions));
        editor.putString("populations", gson.toJson(populations));
        editor.apply();
    }

    private void loadData() {
        Type typeString = new TypeToken<ArrayList<String>>(){}.getType();
        Type typeInt = new TypeToken<ArrayList<Integer>>(){}.getType();

        cities = gson.fromJson(sharedPreferences.getString("cities", gson.toJson(cities)), typeString);
        regions = gson.fromJson(sharedPreferences.getString("regions", gson.toJson(regions)), typeString);
        populations = gson.fromJson(sharedPreferences.getString("populations", gson.toJson(populations)), typeInt);
    }

    // ================= ADAPTER =================

    class CityAdapter extends RecyclerView.Adapter<CityAdapter.ViewHolder> {

        class ViewHolder extends RecyclerView.ViewHolder {

            ImageView image;
            TextView name, region, population;

            public ViewHolder(View itemView) {
                super(itemView);

                image = itemView.findViewById(R.id.imageCity);
                name = itemView.findViewById(R.id.textCity);
                region = itemView.findViewById(R.id.textRegion);
                population = itemView.findViewById(R.id.textInfo);

                itemView.setOnClickListener(v -> {

                    int position = getAdapterPosition();
                    if (position == RecyclerView.NO_POSITION) return;

                    String selected = cityList.get(position);
                    int index = cities.indexOf(selected);

                    if (deleteMode) {

                        new AlertDialog.Builder(activity9_recycler.this)
                                .setTitle("Confirmation")
                                .setMessage("Voulez-vous vraiment supprimer \"" + selected + "\" ?")
                                .setPositiveButton("Oui", (dialog, which) -> {

                                    cities.remove(index);
                                    regions.remove(index);
                                    populations.remove(index);
                                    images.remove(index);
                                    cityList.remove(position);

                                    saveData();
                                    updateCount();
                                    notifyItemRemoved(position);
                                })
                                .setNegativeButton("Annuler", null)
                                .show();

                    } else if (editMode) {

                        showEditDialog(position, index);

                    } else {

                        Toast.makeText(
                                activity9_recycler.this,
                                regions.get(index),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
            }
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_city, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {

            String cityName = cityList.get(position);
            int index = cities.indexOf(cityName);

            holder.name.setText(cityName);
            holder.region.setText(regions.get(index));
            holder.population.setText(formatPopulation(populations.get(index)));
            holder.image.setImageResource(images.get(index));
        }

        @Override
        public int getItemCount() {
            return cityList.size();
        }
    }
}