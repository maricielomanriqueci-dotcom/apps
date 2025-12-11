package com.proyecto.proyecto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class VacacionesActivity extends AppCompatActivity {

    EditText txtRem, txtMeses, txtDias;
    CheckBox chkLiquidacion;
    TextView txtResultado, txtDesglose;
    LinearLayout containerResultado;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacaciones);

        txtRem = findViewById(R.id.txtRem);
        txtMeses = findViewById(R.id.txtMeses);
        txtDias = findViewById(R.id.txtDias);
        chkLiquidacion = findViewById(R.id.chkLiquidacion);

        txtResultado = findViewById(R.id.txtResultado);
        txtDesglose = findViewById(R.id.txtDesglose);
        containerResultado = findViewById(R.id.containerResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(v -> {

            if (txtRem.getText().toString().isEmpty() ||
                    txtMeses.getText().toString().isEmpty() ||
                    txtDias.getText().toString().isEmpty()) {

                txtResultado.setText("Completa todos los campos.");
                txtDesglose.setText("");
                containerResultado.setVisibility(View.VISIBLE);
                return;
            }

            double rem = Double.parseDouble(txtRem.getText().toString());
            int meses = Integer.parseInt(txtMeses.getText().toString());
            int dias = Integer.parseInt(txtDias.getText().toString());

            double montoMeses = (rem / 12) * meses;
            double montoDias = (rem / 360) * dias;

            double total = montoMeses + montoDias;
            double totalLiquidacion = total;

            if (chkLiquidacion.isChecked()) {
                totalLiquidacion += rem; // sueldo completo
            }

            txtResultado.setText("S/ " + String.format("%.2f", totalLiquidacion));

            String desglose =
                    "• Sueldo mensual: S/ " + String.format("%.2f", rem) + "\n" +
                            "• Rem/12 = S/ " + String.format("%.2f", rem / 12) +
                            " × " + meses + " meses\n" +
                            "• Rem/360 = S/ " + String.format("%.2f", rem / 360) +
                            " × " + dias + " días\n" +
                            "• Subtotal: S/ " + String.format("%.2f", total) + "\n\n" +
                            (chkLiquidacion.isChecked()
                                    ? "• + 1 sueldo por liquidación = S/ " + String.format("%.2f", rem)
                                    : "") +
                            "\n• Total final: S/ " + String.format("%.2f", totalLiquidacion);

            txtDesglose.setText(desglose);
            containerResultado.setVisibility(View.VISIBLE);
        });
    }
}
