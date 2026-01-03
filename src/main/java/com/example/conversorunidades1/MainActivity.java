package com.example.conversorunidades1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // --- 1. Declaración de variables ---
    EditText etValorEntrada;
    RadioGroup rgOpciones;
    TextView tvResultado;
    Button btnCalcular, btnBorrar, btnGuardar, btnMostrar;

    // Constantes para SharedPreferences
    public static final String PREFS_NAME = "ConversorPrefs";
    public static final String KEY_CONVERSION = "ultimaConversion";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 2. Vinculación (Wiring) ---
        etValorEntrada = findViewById(R.id.etValorEntrada);
        rgOpciones = findViewById(R.id.rgOpciones);
        tvResultado = findViewById(R.id.tvResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnBorrar = findViewById(R.id.btnBorrar);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnMostrar = findViewById(R.id.btnMostrar);

        // --- 3. Lógica de los Botones ---

        // Lógica para el botón CALCULAR
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularConversion();
            }
        });

        // Lógica para el botón BORRAR
        btnBorrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                borrarCampos();
            }
        });

        // Lógica para el botón GUARDAR
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarConversion();
            }
        });

        // Lógica para el botón MOSTRAR
        btnMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarConversion();
            }
        });
    }

    // --- 4. Métodos de Acción ---

    private void calcularConversion() {
        // 1. Obtener el texto del EditText
        String valorStr = etValorEntrada.getText().toString();

        // 2. Manejo de error: campo vacío
        if (valorStr.isEmpty()) {
            etValorEntrada.setError("Este campo no puede estar vacío");
            return;
        }

        try {
            // 3. Convertir el texto a un número (double)
            double valor = Double.parseDouble(valorStr);
            double resultado = 0.0;
            String unidad = "";

            // 4. Obtener el ID del RadioButton seleccionado
            int idSeleccionado = rgOpciones.getCheckedRadioButtonId();

            // 5. Realizar el cálculo según la selección
            if (idSeleccionado == R.id.rbMetrosKm) {
                resultado = valor / 1000;
                unidad = "km";
            } else if (idSeleccionado == R.id.rbGramosKg) {
                resultado = valor / 1000;
                unidad = "kg";
            } else if (idSeleccionado == R.id.rbCelsiusFah) {
                resultado = (valor * 9.0 / 5.0) + 32;
                unidad = "°F";
            } else {
                Toast.makeText(this, "Por favor, selecciona una opción", Toast.LENGTH_SHORT).show();
                return;
            }

            // 6. Mostrar el resultado en el TextView

            tvResultado.setText(String.format("Resultado: %.2f %s", resultado, unidad));

        } catch (NumberFormatException e) {
            // 7. Manejo de error: entrada no válida
            etValorEntrada.setError("Introduce un número válido");
        }
    }

    private void borrarCampos() {
        etValorEntrada.setText("");
        tvResultado.setText("Resultado:");
        etValorEntrada.setError(null);
        rgOpciones.clearCheck();
    }

    private void guardarConversion() {
        String resultado = tvResultado.getText().toString();

        if (resultado.isEmpty() || resultado.equals("Resultado:")) {
            Toast.makeText(this, "No hay resultado que guardar", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_CONVERSION, resultado);
        editor.apply();

        Toast.makeText(this, "Conversión guardada", Toast.LENGTH_SHORT).show();
    }

    private void mostrarConversion() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String conversionGuardada = prefs.getString(KEY_CONVERSION, "No hay nada guardado");
        tvResultado.setText(conversionGuardada);
    }
}