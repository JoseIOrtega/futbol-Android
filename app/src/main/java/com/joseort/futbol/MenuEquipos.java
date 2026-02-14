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

public class MenuEquipos extends AppCompatActivity {

    Button btnEquiposNacionales, btnEquiposInternacionales, btnRegresarMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_equipos);

        btnEquiposNacionales=findViewById(R.id.btnEquiposNacionales);
        btnEquiposInternacionales=findViewById(R.id.btnEquiposInternacionales);
        btnRegresarMenu=findViewById(R.id.btnRegresarMenu);

        btnEquiposNacionales.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irEquipoNacionales=new Intent(MenuEquipos.this, MenuEquiposNacionales.class);
                startActivity(irEquipoNacionales);
            }
        });
        btnEquiposInternacionales.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irEquipoInternacional=new Intent(MenuEquipos.this, MenuEquiposInternacionales.class);
                startActivity(irEquipoInternacional);
            }
        });
        btnRegresarMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irRegresarMenu=new Intent(MenuEquipos.this, MainActivity.class);
                startActivity(irRegresarMenu);
            }
        });


    }
}