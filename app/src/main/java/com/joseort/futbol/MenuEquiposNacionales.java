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

public class MenuEquiposNacionales extends AppCompatActivity {

    Button btnAmericaCali,btnNacional,btnMillonarios,btnRegresarEquiposNacionales;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_equipos_nacionales);

        btnAmericaCali=findViewById(R.id.btnAmericaCali);
        btnNacional=findViewById(R.id.btnNacional);
        btnMillonarios=findViewById(R.id.btnMillonarios);
        btnRegresarEquiposNacionales=findViewById(R.id.btnRegresarEquiposNacionales);

        btnAmericaCali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irAmericaCali=new Intent(MenuEquiposNacionales.this, EquipoAmericaCali.class);
                startActivity(irAmericaCali);
            }
        });


        btnRegresarEquiposNacionales.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irRegresarEquiposNacionales=new Intent(MenuEquiposNacionales.this, MenuEquipos.class);
                startActivity(irRegresarEquiposNacionales);
            }
        });

    }
}