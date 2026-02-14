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

public class JugadorDelAmericaCali extends AppCompatActivity {

    Button btnRegresarAmericaCaliDel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jugador_del_america_cali);

        btnRegresarAmericaCaliDel=findViewById(R.id.btnRegresarAmericaCaliDel);

        btnRegresarAmericaCaliDel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irEquipoAmericaCali=new Intent(JugadorDelAmericaCali.this, EquipoAmericaCali.class);
                startActivity(irEquipoAmericaCali);
            }
        });

    }
}