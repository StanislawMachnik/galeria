package com.example.zadania;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private ImageView zdj;
    private Button prev;
    private Button next;
    private Switch kolor;
    private EditText numer;
    Integer numerZdj = 0;
    int[] tabelaZdjecia = new int[]{R.drawable.kot1, R.drawable.kot2, R.drawable.kot3, R.drawable.kot4};
    private LinearLayout tlo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        zdj = findViewById(R.id.zdj);
        prev = findViewById(R.id.prev);
        next = findViewById(R.id.next);
        kolor = findViewById(R.id.kolor);
        tlo = findViewById(R.id.main);
        numer = findViewById(R.id.numer);

        numer.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void afterTextChanged(Editable editable) {

                    }

                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if(!charSequence.toString().isEmpty()){
                            numerZdj = Integer.parseInt(charSequence.toString());
                            if(numerZdj > 0 && numerZdj < 5) zdj.setImageResource(tabelaZdjecia[numerZdj-1]);
                        }
                    }
                }
        );
        next.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        numerZdj++;
                        if(numerZdj > 3){
                            numerZdj = 0;
                        }
                        zdj.setImageResource(tabelaZdjecia[numerZdj]);
                    }
                }
        );
        prev.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        numerZdj--;
                        if(numerZdj < 0){
                            numerZdj = 3;
                        }
                        zdj.setImageResource(tabelaZdjecia[numerZdj]);
                    }
                }
        );
        kolor.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if(b) tlo.setBackgroundColor(Color.parseColor("#1565c0"));
                        else tlo.setBackgroundColor(Color.parseColor("#00796B"));
                    }
                }
        );
    }
}