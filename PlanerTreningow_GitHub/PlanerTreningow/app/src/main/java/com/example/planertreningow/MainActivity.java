
package com.example.planertreningow;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button przyciskLosuj;
    Button przyciskMinus;
    Button przyciskPlus;
    Button przyciskNastepne;
    Button przyciskReset;

    TextView nazwaCwiczenia;
    TextView licznikSerii;
    TextView lacznaLiczbaSerii;

    ImageView obrazCwiczenia;

    int liczbaSerii = 0;
    int sumaSerii = 0;

    Random losowanie = new Random();

    int[] obrazyCwiczen = {
            R.drawable.cwiczenie0,
            R.drawable.cwiczenie1,
            R.drawable.cwiczenie2,
            R.drawable.cwiczenie3,
            R.drawable.cwiczenie4,
            R.drawable.cwiczenie5,
            R.drawable.cwiczenie6
    };

    String[] nazwyCwiczen = {
            "Losuj ćwiczenie",
            "Przysiad",
            "Pompki",
            "Plank",
            "Wykroki",
            "Burpees",
            "Podciąganie"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        przyciskLosuj = findViewById(R.id.przyciskLosuj);
        przyciskMinus = findViewById(R.id.przyciskMinus);
        przyciskPlus = findViewById(R.id.przyciskPlus);
        przyciskNastepne = findViewById(R.id.przyciskNastepne);
        przyciskReset = findViewById(R.id.przyciskReset);

        nazwaCwiczenia = findViewById(R.id.nazwaCwiczenia);
        licznikSerii = findViewById(R.id.licznikSerii);
        lacznaLiczbaSerii = findViewById(R.id.lacznaLiczbaSerii);

        obrazCwiczenia = findViewById(R.id.obrazCwiczenia);

        przyciskLosuj.setOnClickListener(v -> {
            losujCwiczenie();
        });

        przyciskPlus.setOnClickListener(v -> {
            liczbaSerii++;
            aktualizujLicznik();
        });

        przyciskMinus.setOnClickListener(v -> {
            if (liczbaSerii > 0) {
                liczbaSerii--;
                aktualizujLicznik();
            }
        });

        przyciskNastepne.setOnClickListener(v -> {
            sumaSerii = sumaSerii + liczbaSerii;

            aktualizujSume();

            losujCwiczenie();
        });

        przyciskReset.setOnClickListener(v -> {
            liczbaSerii = 0;
            sumaSerii = 0;

            obrazCwiczenia.setImageResource(obrazyCwiczen[0]);
            nazwaCwiczenia.setText(nazwyCwiczen[0]);

            aktualizujLicznik();
            aktualizujSume();
        });
    }

    private void losujCwiczenie() {

        int numer = losowanie.nextInt(6) + 1;

        obrazCwiczenia.setImageResource(obrazyCwiczen[numer]);
        nazwaCwiczenia.setText(nazwyCwiczen[numer]);

        liczbaSerii = 0;

        aktualizujLicznik();
    }

    private void aktualizujLicznik() {
        licznikSerii.setText(String.valueOf(liczbaSerii));
    }

    private void aktualizujSume() {
        lacznaLiczbaSerii.setText("Łączna liczba serii: " + sumaSerii);
    }
}
