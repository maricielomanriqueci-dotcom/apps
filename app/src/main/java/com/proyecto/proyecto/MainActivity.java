package com.proyecto.proyecto;

import android.content.Intent;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    CardView btnCTS, btnVac, btnJornada, btnHoras;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        btnCTS = findViewById(R.id.btnCTS);
        btnVac = findViewById(R.id.btnVacaciones);
        btnJornada = findViewById(R.id.btnJornada);
        btnHoras = findViewById(R.id.btnHorasExtras);

        btnCTS.setOnClickListener(v ->
                startActivity(new Intent(this, CTSActivity.class)));

        btnVac.setOnClickListener(v ->
                startActivity(new Intent(this, VacacionesActivity.class)));

        btnJornada.setOnClickListener(v ->
                startActivity(new Intent(this, JornadaAtipicaActivity.class)));

        btnHoras.setOnClickListener(v ->
                startActivity(new Intent(this, HorasExtrasActivity.class)));
    }
}