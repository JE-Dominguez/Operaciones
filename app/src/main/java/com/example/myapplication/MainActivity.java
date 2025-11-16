package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText n1, n2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        n1 = findViewById(R.id.Num1);
        n2 = findViewById(R.id.Num2);

        Button btnsuma = findViewById(R.id.suma);
        Button btnresta = findViewById(R.id.resta);
        Button btnmultiplicacion = findViewById(R.id.multiplicacion);
        Button btndivision = findViewById(R.id.division);

        btnsuma.setOnClickListener(v -> Calcular.ejecutarOperacion("suma", n1, n2, this));
        btnresta.setOnClickListener(v -> Calcular.ejecutarOperacion("resta", n1, n2, this));
        btnmultiplicacion.setOnClickListener(v -> Calcular.ejecutarOperacion("multiplicacion", n1, n2, this));
        btndivision.setOnClickListener(v -> Calcular.ejecutarOperacion("division", n1, n2, this));

    }
}