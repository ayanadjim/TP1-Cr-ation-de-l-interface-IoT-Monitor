
package com.example.myapp;


import android.os.Bundle;
import android.graphics.Color;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Déclaration des composants
    TextView tvTitle, tvStatus, tvTemperature, tvHumidity;
    TextView tvLedStatus, tvAlert;

    EditText etThreshold;
    Switch switchLed;

    Button btnSimulate, btnReset;

    // Dernière température générée
    double temperature = 0;
    boolean mesureEffectuee = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison XML et Java
        tvTitle = findViewById(R.id.tvTitle);
        tvStatus = findViewById(R.id.tvStatus);
        tvTemperature = findViewById(R.id.tvTemperature);
        tvHumidity = findViewById(R.id.tvHumidity);
        tvLedStatus = findViewById(R.id.tvLedStatus);
        tvAlert = findViewById(R.id.tvAlert);

        etThreshold = findViewById(R.id.etThreshold);
        switchLed = findViewById(R.id.switchLed);

        btnSimulate = findViewById(R.id.btnSimulate);
        btnReset = findViewById(R.id.btnReset);

        // Génération d'une mesure simulée
        btnSimulate.setOnClickListener(v -> {

            Random random = new Random();

            temperature = 20 + random.nextDouble() * 15;
            int humidite = 30 + random.nextInt(51);

            mesureEffectuee = true;

            tvTemperature.setText(
                    String.format(Locale.FRANCE,
                            "Température : %.1f °C", temperature)
            );

            tvHumidity.setText("Humidité : " + humidite + " %");

            // Afficher la date et l'heure
            SimpleDateFormat format =
                    new SimpleDateFormat("HH:mm:ss", Locale.FRANCE);

            String heure = format.format(new Date());

            tvStatus.setText(
                    "État : mesure simulée - Dernière mesure : " + heure
            );

            // Vérifier le seuil d'alerte
            verifierAlerte();
        });

        // Contrôle de la LED
        switchLed.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {

                tvLedStatus.setText("LED : ON");

                tvLedStatus.setTextColor(
                        Color.parseColor("#4CAF50")
                );

                Log.d("IoTMonitor", "LED activée");

            } else {

                tvLedStatus.setText("LED : OFF");

                tvLedStatus.setTextColor(Color.GRAY);

                Log.d("IoTMonitor", "LED désactivée");
            }
        });

        // Réinitialisation
        btnReset.setOnClickListener(v -> {

            temperature = 0;
            mesureEffectuee = false;

            tvTemperature.setText("Température : -- °C");
            tvHumidity.setText("Humidité : -- %");

            tvStatus.setText("État : non connecté");

            tvAlert.setText("Alerte : aucune");
            tvAlert.setTextColor(Color.GRAY);

            etThreshold.setText("30");

            switchLed.setChecked(false);

            tvLedStatus.setText("LED : OFF");
            tvLedStatus.setTextColor(Color.GRAY);

            Log.d("IoTMonitor", "Interface réinitialisée");
        });
    }

    // Vérification du seuil d'alerte
    private void verifierAlerte() {

        String seuilTexte =
                etThreshold.getText().toString().trim();

        try {

            if (seuilTexte.isEmpty()) {
                throw new NumberFormatException();
            }

            double seuil = Double.parseDouble(
                    seuilTexte.replace(",", ".")
            );

            if (seuil <= 0) {
                throw new NumberFormatException();
            }

            if (temperature >= seuil) {

                tvAlert.setText(
                        "Alerte : température élevée"
                );

                tvAlert.setTextColor(Color.RED);

            } else {

                tvAlert.setText("Température normale");

                tvAlert.setTextColor(
                        Color.parseColor("#4CAF50")
                );
            }

        } catch (NumberFormatException e) {

            tvAlert.setText("Seuil invalide");

            tvAlert.setTextColor(
                    Color.parseColor("#FF9800")
            );
        }
    }
}
