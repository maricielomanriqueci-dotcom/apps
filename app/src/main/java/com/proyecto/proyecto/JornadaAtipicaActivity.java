package com.proyecto.proyecto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class JornadaAtipicaActivity extends AppCompatActivity {

    EditText txtDT, txtDD, txtJornada;
    TextView txtResultado, txtDesglose;
    LinearLayout containerResultado;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jornada);

        txtDT = findViewById(R.id.txtDT);
        txtDD = findViewById(R.id.txtDD);
        txtJornada = findViewById(R.id.txtJornada);

        txtResultado = findViewById(R.id.txtResultado);
        txtDesglose = findViewById(R.id.txtDesglose);
        containerResultado = findViewById(R.id.containerResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(v -> {

            if (txtDT.getText().toString().isEmpty() ||
                    txtDD.getText().toString().isEmpty() ||
                    txtJornada.getText().toString().isEmpty()) {

                txtResultado.setText("Completa todos los campos.");
                txtDesglose.setText("");
                containerResultado.setVisibility(View.VISIBLE);
                return;
            }

            int DT = Integer.parseInt(txtDT.getText().toString());
            int DD = Integer.parseInt(txtDD.getText().toString());
            double horas = Double.parseDouble(txtJornada.getText().toString());

            int totalDias = DT + DD;
            double totalHoras = totalDias * horas;

            txtResultado.setText(totalHoras + " horas");

            String desglose =
                    "• Días trabajados: " + DT + "\n" +
                            "• Días descansados: " + DD + "\n" +
                            "• Total días del ciclo: " + totalDias + "\n" +
                            "• Horas por día: " + horas + "\n" +
                            "• Total horas = días × horas\n" +
                            "• Total = " + totalDias + " × " + horas + " = " + totalHoras;

            txtDesglose.setText(desglose);
            containerResultado.setVisibility(View.VISIBLE);
        });
    }
}
