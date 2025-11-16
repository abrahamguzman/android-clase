package com.hiopos.myapplication.java.intents;

import static android.widget.Toast.LENGTH_LONG;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

public class AppIntentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app_intent);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void onPulsame(View view) {
        Toast.makeText(this, "Abriendo segunda actividad", LENGTH_LONG).show();

        // to sms
        Intent intent = new Intent(this, SegundoActivity.class);
        startActivity(intent);
    }

    public void onSmsPulsame(View view) {
        Toast.makeText(this, "Abriendo segunda actividad", LENGTH_LONG).show();

       /*
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://google.com"));
        startActivity(intent);
        */

        // Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:924831576"));
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:924831576"));
        startActivity(intent);
    }
}