package com.joseort.futbol;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class JugadorMedAmericaCali extends AppCompatActivity {

    Button btnRegresarAmericaCaliMed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jugador_med_america_cali);

        btnRegresarAmericaCaliMed=findViewById(R.id.btnRegresarAmericaCaliMed);

        btnRegresarAmericaCaliMed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irEquipoAmericaCali=new Intent(JugadorMedAmericaCali.this, EquipoAmericaCali.class);
                startActivity(irEquipoAmericaCali);
            }
        });

    }
}