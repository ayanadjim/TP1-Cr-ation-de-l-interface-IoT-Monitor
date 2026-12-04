package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfilActivity extends AppCompatActivity {

    private TextView tvNom, tvPrenom, tvAge, tvVille;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        // Initialisation des TextView
        tvNom     = findViewById(R.id.tvNom);
        tvPrenom  = findViewById(R.id.tvPrenom);
        tvAge     = findViewById(R.id.tvAge);
        tvVille   = findViewById(R.id.tvVille);
        btnRetour = findViewById(R.id.btnRetour);

        // Récupérer les données envoyées depuis MainActivity
        String nom    = getIntent().getStringExtra("NOM");
        String prenom = getIntent().getStringExtra("PRENOM");
        String age    = getIntent().getStringExtra("AGE");
        String ville  = getIntent().getStringExtra("VILLE");

        // Afficher les informations dans les TextView
        tvNom.setText("Nom : " + nom.toUpperCase());
        tvPrenom.setText("Prénom : " + prenom);
        tvAge.setText("Âge : " + age + " ans");
        tvVille.setText("📍 Ville : " + ville);

        // Bouton Retour
        btnRetour.setOnClickListener(v -> finish());
    }
}
