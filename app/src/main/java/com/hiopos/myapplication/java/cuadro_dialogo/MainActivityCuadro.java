package com.hiopos.myapplication.java.cuadro_dialogo;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

public class MainActivityCuadro extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_cuadro);
    }

    public void mostrarDialogo(View view) {
        Dialogo dialogo = new Dialogo();
        dialogo.show(getSupportFragmentManager(), "Dialogo");
    }

    public void mostrarMensaje(Context contexto) {
        Toast.makeText(contexto, R.string.toast_message, Toast.LENGTH_LONG).show();
    }
}

