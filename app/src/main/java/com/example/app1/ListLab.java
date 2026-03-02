package com.example.test;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListActivity extends AppCompatActivity {

    ListView listView;
    Toast currentToast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listView = findViewById(R.id.list9);

        String[] countries = {
                "Maroc", "France", "Espagne", "Italie", "Allemagne",
                "Portugal", "USA", "Canada", "Brésil", "Argentine",
                "Chine", "Japon", "Corée", "Inde", "Egypte",
                "Tunisie", "Algérie", "Belgique", "Pays-Bas", "Suisse",
                "Royaume-Uni", "Irlande", "Suède", "Norvège", "Danemark",
                "Finlande", "Pologne", "Autriche", "Grèce", "Turquie",
                "Russie", "Mexique", "Australie", "Nouvelle-Zélande", "Afrique du Sud",
                "Nigéria", "Kenya", "Arabie Saoudite", "Émirats Arabes Unis", "Qatar"
        };

        String[] descriptions = {
                "Country in North Africa.",
                "Country in Western Europe.",
                "Country famous for Barcelona and Madrid.",
                "Home of Rome and pizza.",
                "European country known for engineering.",
                "Country famous for Cristiano Ronaldo.",
                "United States of America.",
                "Second largest country in the world.",
                "Largest country in South America.",
                "Famous for tango.",
                "Most populated country.",
                "Land of the rising sun.",
                "Known for K-pop.",
                "Second most populated country.",
                "Home of the pyramids.",
                "North African country.",
                "Neighbor of Morocco.",
                "Capital is Brussels.",
                "Famous for Amsterdam.",
                "Known for banks and mountains.",
                "Capital is London.",
                "Known for Dublin.",
                "Scandinavian country.",
                "Known for fjords.",
                "Capital is Copenhagen.",
                "Land of a thousand lakes.",
                "European country.",
                "Famous for Vienna.",
                "Capital is Athens.",
                "Between Europe and Asia.",
                "Largest country in the world.",
                "Famous for tacos.",
                "Home of kangaroos.",
                "Beautiful islands.",
                "Southernmost African country.",
                "Most populated African country.",
                "Famous safari destination.",
                "Middle East oil-rich country.",
                "Famous for Dubai.",
                "Rich Gulf country."
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                countries
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {

            if (currentToast != null) {
                currentToast.cancel();
            }

            String message = descriptions[position];

            currentToast = Toast.makeText(ListActivity.this, message, Toast.LENGTH_SHORT);


            View toastView = currentToast.getView();
            if (toastView != null) {
                TextView textView = toastView.findViewById(android.R.id.message);
                if (textView != null) {
                    textView.setGravity(Gravity.CENTER);
                }
            }

            currentToast.show();
        });
    }
}