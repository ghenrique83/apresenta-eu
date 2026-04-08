package com.example.meuapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    private Button btnMostrar, btnOcultar;
    private TextView tvMensagem;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Referências dos componentes
        btnMostrar = findViewById(R.id.btnMostrar);
        btnOcultar = findViewById(R.id.btnOcultar);
        tvMensagem = findViewById(R.id.tvMensagem);

        // Botão Mostrar
        btnMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvMensagem.setVisibility(View.VISIBLE);
            }
        });

        // Botão ocultar
        btnOcultar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvMensagem.setVisibility(View.GONE); // GONE = ocupa espaço zero
                // ou use View.INVISIBLE se quiser que continue ocupando espaço
            }
        })
    ;}
}