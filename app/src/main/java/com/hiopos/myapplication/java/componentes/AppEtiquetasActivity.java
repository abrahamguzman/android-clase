package com.hiopos.myapplication.java.componentes;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

public class AppEtiquetasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app_etiquetas);

        /*
        TextView etiqueta = findViewById(R.id.etiqueta1);
        String texto = etiqueta.getText().toString();
        texto += "123";

        etiqueta.setText(texto);
        etiqueta.setBackgroundColor(Color.BLUE);
        */

        EditText editText = findViewById(R.id.editText);
        editText.setOnKeyListener((v, keyCode, event) -> {

            if ((event.getAction() == android.view.KeyEvent.ACTION_DOWN) && (keyCode == android.view.KeyEvent.KEYCODE_ENTER)) {
                String textoIngresado = editText.getText().toString();
                TextView text = findViewById(R.id.etiqueta1);
                text.setText(textoIngresado);
            }

            return false;
        });
    }
}