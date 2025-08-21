package com.example.ejemplohilos;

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

    private TextView tvMostrar;
    private Button btnEnviar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Conectar las vistas de xml con el codigo de java
        tvMostrar = findViewById(R.id.tvMostrar);
        btnEnviar = findViewById(R.id.btnEnviar);

        btnEnviar.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                // Crear un nuevo hilo
                 Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        // Simular una tarea larga
                        try {
                            Thread.sleep(6000); // Simula una tarea que toma 2 segundos
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        // Actualizar la UI en el hilo principal
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tvMostrar.setText(R.string.hilo_ejecutado);
                            }
                        });
                    }
                });
                 thread.start();
            }
        });
    }
}