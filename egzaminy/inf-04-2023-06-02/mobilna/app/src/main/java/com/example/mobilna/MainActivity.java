package com.example.mobilna;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView tvRozmiar;
    private TextView tvCytat;
    private SeekBar seekBarCzcionka;
    private Button btnZmienTekst;

    private String[] cytaty = {"Dzień dobry", "Good morning", "Buenos dias"};
    private int aktualnyIndeks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvRozmiar = findViewById(R.id.tvRozmiar);
        tvCytat = findViewById(R.id.tvCytat);
        seekBarCzcionka = findViewById(R.id.seekBarCzcionka);
        btnZmienTekst = findViewById(R.id.btnZmienTekst);

        seekBarCzcionka.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                tvRozmiar.setText("Rozmiar: " + i);
                tvCytat.setTextSize(i);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        btnZmienTekst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                aktualnyIndeks = (aktualnyIndeks + 1) % cytaty.length;
                tvCytat.setText(cytaty[aktualnyIndeks]);
            }
        });
    }
}