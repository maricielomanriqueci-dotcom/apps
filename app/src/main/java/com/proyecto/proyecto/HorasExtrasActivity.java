package com.proyecto.proyecto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HorasExtrasActivity extends AppCompatActivity {

    EditText txtRem, txtJornada, txtHE12, txtHE3;
    TextView txtResultado, txtDesglose;
    LinearLayout containerResultado;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_horas_extras);

        txtRem = findViewById(R.id.txtRem);
        txtJornada = findViewById(R.id.txtJornada);
        txtHE12 = findViewById(R.id.txtHE12);
        txtHE3 = findViewById(R.id.txtHE3);

        txtResultado = findViewById(R.id.txtResultado);
        txtDesglose = findViewById(R.id.txtDesglose);
        containerResultado = findViewById(R.id.containerResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(v -> {

            if (txtRem.getText().toString().isEmpty() ||
                    txtJornada.getText().toString().isEmpty() ||
                    txtHE12.getText().toString().isEmpty() ||
                    txtHE3.getText().toString().isEmpty()) {

                txtResultado.setText("Completa todos los campos");
                txtDesglose.setText("");
                containerResultado.setVisibility(View.VISIBLE);
                return;
            }

            double rem = Double.parseDouble(txtRem.getText().toString());
            double jornada = Double.parseDouble(txtJornada.getText().toString());
            double he1 = Double.parseDouble(txtHE12.getText().toString());
            double he2 = Double.parseDouble(txtHE3.getText().toString());

            // Valor hora normal
            double valorHora = rem / 30 / jornada;

            double totalHE12 = valorHora * 1.25 * he1; // Primeras 2 h 25%
            double totalHE3 = valorHora * 1.35 * he2;  // Desde 3ra hora 35%

            double total = totalHE12 + totalHE3;

            // Resultado final
            txtResultado.setText("S/ " + String.format("%.2f", total));

            // Procedimiento paso a paso
            String desglose =
                    "• Sueldo mensual: S/ " + String.format("%.2f", rem) + "\n" +
                            "• Horas por día: " + jornada + "\n" +
                            "• Valor por hora: S/ " + String.format("%.2f", valorHora) + "\n\n" +

                            "HORAS AL 25%\n" +
                            "• Valor hora × 1.25 = S/ " + String.format("%.2f", valorHora * 1.25) + "\n" +
                            "• Total 25% = S/ " + String.format("%.2f", totalHE12) + "\n\n" +

                            "HORAS AL 35%\n" +
                            "• Valor hora × 1.35 = S/ " + String.format("%.2f", valorHora * 1.35) + "\n" +
                            "• Total 35% = S/ " + String.format("%.2f", totalHE3);

            txtDesglose.setText(desglose);
            containerResultado.setVisibility(View.VISIBLE);
        });
    }
}
