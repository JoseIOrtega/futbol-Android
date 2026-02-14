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

public class JugadorDefAmericaCali extends AppCompatActivity {

    Button btnRegresarAmericaCaliDef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_jugador_def_america_cali);

        btnRegresarAmericaCaliDef=findViewById(R.id.btnRegresarAmericaCaliDef);

        btnRegresarAmericaCaliDef.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irEquipoAmericaCali=new Intent(JugadorDefAmericaCali.this, EquipoAmericaCali.class);
                startActivity(irEquipoAmericaCali);
            }
        });

    }
}