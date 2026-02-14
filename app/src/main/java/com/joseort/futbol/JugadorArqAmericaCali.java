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

public class JugadorArqAmericaCali extends AppCompatActivity {

    Button btnRegresarAmericaCaliArq;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jugador_arq_america_cali);

        btnRegresarAmericaCaliArq=findViewById(R.id.btnRegresarAmericaCaliArq);

        btnRegresarAmericaCaliArq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irEquipoAmericaCali=new Intent(JugadorArqAmericaCali.this, EquipoAmericaCali.class);
                startActivity(irEquipoAmericaCali);
            }
        });
    }
}