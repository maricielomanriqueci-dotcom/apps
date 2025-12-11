package com.proyecto.proyecto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CTSActivity extends AppCompatActivity {

    EditText txtRem, txtMeses, txtDias;
    TextView txtResultado, txtDesglose;
    Button btnCalcular;
    LinearLayout containerResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cts);

        txtRem = findViewById(R.id.txtRem);
        txtMeses = findViewById(R.id.txtMeses);
        txtDias = findViewById(R.id.txtDias);

        txtResultado = findViewById(R.id.txtResultado);
        txtDesglose = findViewById(R.id.txtDesglose);

        btnCalcular = findViewById(R.id.btnCalcular);
        containerResultado = findViewById(R.id.containerResultado);

        btnCalcular.setOnClickListener(v -> {

            // Validación
            if (txtRem.getText().toString().isEmpty() ||
                    txtMeses.getText().toString().isEmpty() ||
                    txtDias.getText().toString().isEmpty()) {

                txtResultado.setText("Completa todos los campos.");
                txtDesglose.setText("");
                containerResultado.setVisibility(View.VISIBLE);
                return;
            }

            try {
                double rem = Double.parseDouble(txtRem.getText().toString());
                int meses = Integer.parseInt(txtMeses.getText().toString());
                int dias = Integer.parseInt(txtDias.getText().toString());


                double montoMeses = (rem / 12) * meses;
                double montoDias = (rem / 360) * dias;
                double cts = montoMeses + montoDias;

                // Mostrar resultado final
                txtResultado.setText("S/ " + String.format("%.2f", cts));

                // DESGLOSE correcto para defenderlo en clase
                String desglose =
                        "• Sueldo mensual: S/ " + String.format("%.2f", rem) + "\n" +
                                "• Cálculo por MES: (Rem/12) = S/ " + String.format("%.2f", (rem / 12)) +
                                " × " + meses + " meses\n" +
                                "• Cálculo por DÍA: (Rem/360) = S/ " + String.format("%.2f", (rem / 360)) +
                                " × " + dias + " días\n" +
                                "• Total meses: S/ " + String.format("%.2f", montoMeses) + "\n" +
                                "• Total días: S/ " + String.format("%.2f", montoDias);

                txtDesglose.setText(desglose);
                containerResultado.setVisibility(View.VISIBLE);

            } catch (NumberFormatException e) {
                txtResultado.setText("Error: ingresa números válidos.");
                txtDesglose.setText("");
                containerResultado.setVisibility(View.VISIBLE);
            }
        });
    }
}
