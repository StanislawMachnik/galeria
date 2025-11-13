package com.example.zadania;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;


public class MainActivity extends AppCompatActivity {

    private Button buttonReset;
    private Button buttonRzuc;
    private TextView textViewWynik;
    private TextView textViewWynikSuma;
    private ImageView[] imagesView;
    private int wartosciKosci[];
    private int wynikRzutow = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        buttonReset = findViewById(R.id.button2);
        buttonRzuc = findViewById(R.id.button);
        textViewWynik = findViewById(R.id.textView);
        textViewWynikSuma = findViewById(R.id.textView2);
        imagesView = new ImageView[]{
                findViewById(R.id.imageView),
                findViewById(R.id.imageView2),
                findViewById(R.id.imageView3),
                findViewById(R.id.imageView4),
                findViewById(R.id.imageView5)
        };
        int[] obrazyDoWyswietlenia = new int[]{
                R.drawable.question,
                R.drawable.k1,
                R.drawable.k2,
                R.drawable.k3,
                R.drawable.k4,
                R.drawable.k5,
                R.drawable.k6
        };
        buttonRzuc.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        losujKosci();
                        for (int i = 0; i < wartosciKosci.length; i++) {
                            imagesView[i].setImageResource(obrazyDoWyswietlenia[wartosciKosci[i]]);
                        }
                        int wynikRzutuKoscmi = wynikRzutu();
                        textViewWynik.setText("Wynik tego losowania: " + wynikRzutuKoscmi);
                        wynikRzutow += wynikRzutuKoscmi;
                        textViewWynikSuma.setText("Wynik gry: " + wynikRzutow);
                    }
                }
        );
        buttonReset.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (int i = 0; i < imagesView.length; i++) {
                            imagesView[i].setImageResource(obrazyDoWyswietlenia[0]);
                        }
                        wynikRzutow = 0;
                        textViewWynik.setText("Wynik tego losowania: ?");
                        textViewWynikSuma.setText("Wynik gry: 0");
                    }
                }
        );
    }
    private int wynikRzutu(){
        int suma = 0;
        int licznik;
        for(int i = 1; i<7; i++) {
            licznik = 0;
            for (int wartosckosci : wartosciKosci) {
                if(wartosckosci == i) {
                    licznik++;
                }
            }
            if(licznik > 1){
                suma += licznik * i;
            }
        }
        return suma;
    }
    private void losujKosci(){
        wartosciKosci = new int[5];
        Random random = new Random();
        for(int i = 0; i < wartosciKosci.length; i++){
            wartosciKosci[i] = random.nextInt(6)+1;
        }
    }
}