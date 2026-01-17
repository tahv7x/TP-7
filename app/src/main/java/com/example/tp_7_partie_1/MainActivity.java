package com.example.tp_7_partie_1;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView tvState;
    Button btnBackground, btnClose;

    // Méthode pour afficher l’état et écrire dans Logcat
    private void updateState(String state) {
        tvState.setText("État actuel : " + state);
        Log.d("LIFECYCLE", state);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_app);

        tvState = findViewById(R.id.tvState);
        btnBackground = findViewById(R.id.btnBackground);
        btnClose = findViewById(R.id.btnClose);

        updateState("onCreate()");

        // Mettre l’application en arrière-plan
        btnBackground.setOnClickListener(v -> moveTaskToBack(true));

        // Fermer l’application
        btnClose.setOnClickListener(v -> finish());
    }

    @Override
    protected void onStart() {
        super.onStart();
        updateState("onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateState("onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        updateState("onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        updateState("onStop()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        updateState("onRestart()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        updateState("onDestroy()");
    }
}
