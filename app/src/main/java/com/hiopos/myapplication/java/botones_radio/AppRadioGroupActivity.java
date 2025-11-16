package com.hiopos.myapplication.java.botones_radio;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

public class AppRadioGroupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app_radio_group);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Setea el listener para el RadioGroup -> Cuando hay un cambio en el radio group
        /*RadioGroup radioGroup = findViewById(R.id.radioGroup);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                TextView texto = findViewById(R.id.textOculto);

                if (checkedId == R.id.radioButton1) {
                    texto.setText(R.string.res_android);
                } else if (checkedId == R.id.radioButton2) {
                    texto.setText(R.string.res_ios);
                } else if (checkedId == R.id.radioButton3) {
                    texto.setText(R.string.res_windows);
                } else if (checkedId == R.id.radioButton4) {
                    texto.setText(R.string.res_simbian);
                } else if (checkedId == R.id.radioButton5) {
                    texto.setText(R.string.res_otros);
                } else {
                    texto.setText(R.string.res_default);
                }
            }
        });*/
    }

    @SuppressLint("NonConstantResourceId")
    public void botonAceptar(View view) {

        RadioGroup botones = findViewById(R.id.radioGroup);
        TextView texto = findViewById(R.id.textOculto);

        if (botones.getCheckedRadioButtonId() == R.id.radioButton1) {
            texto.setText(R.string.res_android);
        } else if (botones.getCheckedRadioButtonId() == R.id.radioButton2) {
            texto.setText(R.string.res_ios);
        } else if (botones.getCheckedRadioButtonId() == R.id.radioButton3) {
            texto.setText(R.string.res_windows);
        } else if (botones.getCheckedRadioButtonId() == R.id.radioButton4) {
            texto.setText(R.string.res_simbian);
        } else if (botones.getCheckedRadioButtonId() == R.id.radioButton5) {
            texto.setText(R.string.res_otros);
        } else {
            texto.setText(R.string.res_default);
        }

        CheckBox checkCamara = findViewById(R.id.checkBoxCamara);
        CheckBox checkBluetooth = findViewById(R.id.checkBoxBluetooth);
        CheckBox checkSonidoDolby = findViewById(R.id.checkBoxSonidoDolby);

        if (checkCamara.isChecked()) {
            texto.append("\n" + getString(R.string.res_camara));
        }
        if (checkBluetooth.isChecked()) {
            texto.append("\n" + getString(R.string.res_bluetooth));
        }
        if (checkSonidoDolby.isChecked()) {
            texto.append("\n" + getString(R.string.res_sonido_dolby));
        }

        /*switch (botones.getCheckedRadioButtonId()) {
            case R.id.radioButton1:
                texto.setText(R.string.res_android);
                break;
            case R.id.radioButton2:
                texto.setText(R.string.res_ios);
                break;
            case R.id.radioButton3:
                texto.setText(R.string.res_windows);
                break;
            case R.id.radioButton4:
                texto.setText(R.string.res_simbian);
                break;
            case R.id.radioButton5:
                texto.setText(R.string.res_otros);
                break;
            default:
                texto.setText(R.string.res_default);
                break;
        }*/

        texto.setVisibility(View.VISIBLE);
    }
}