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

public class EquipoAmericaCali extends AppCompatActivity {


    Button btnAmericaCaliArq,btnAmericaCaliDef,btnAmericaCaliMed,btnAmericaCaliDel,btnRegresarAmericaCaliJugadores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipo_america_cali);

        btnAmericaCaliArq=findViewById(R.id.btnAmericaCaliArq);
        btnAmericaCaliDef=findViewById(R.id.btnAmericaCaliDef);
        btnAmericaCaliMed=findViewById(R.id.btnAmericaCaliMed);
        btnAmericaCaliDel=findViewById(R.id.btnAmericaCaliDel);
        btnRegresarAmericaCaliJugadores=findViewById(R.id.btnRegresarAmericaCaliJugadores);

        btnAmericaCaliArq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irAmericaCaliArq=new Intent(EquipoAmericaCali.this, JugadorArqAmericaCali.class);
                startActivity(irAmericaCaliArq);
            }
        });

        btnAmericaCaliDef.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irAmericaCaliArq=new Intent(EquipoAmericaCali.this, JugadorDefAmericaCali.class);
                startActivity(irAmericaCaliArq);
            }
        });

        btnAmericaCaliMed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irAmericaCaliArq=new Intent(EquipoAmericaCali.this, JugadorMedAmericaCali.class);
                startActivity(irAmericaCaliArq);
            }
        });

        btnAmericaCaliDel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irAmericaCaliArq=new Intent(EquipoAmericaCali.this, JugadorDelAmericaCali.class);
                startActivity(irAmericaCaliArq);
            }
        });

        btnRegresarAmericaCaliJugadores.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irAmericaCaliArq=new Intent(EquipoAmericaCali.this, MenuEquiposNacionales.class);
                startActivity(irAmericaCaliArq);
            }
        });

    }
}