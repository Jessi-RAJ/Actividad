package com.example.actividad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etpeso, etaltura;
    private TextView tvimc;
    private Button btncalcular;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etpeso=findViewById(R.id.et_peso);
        etaltura=findViewById(R.id.et_altura);
        tvimc=findViewById(R.id.tv_imc);
        btncalcular=findViewById(R.id.btn_calcular);


        btncalcular.setOnClickListener(v -> {
            String peso= etpeso.getText().toString();
            String altura=etaltura.getText().toString();

            double pesokg= Double.parseDouble(peso);
            double alturam= Double.parseDouble(altura);

            double imc= pesokg / (alturam*alturam);

            String clasificacion;
            if (imc<=18.49){
                clasificacion="Peso bajo";
            } else if (imc >= 18.50 && imc<=24.99){
                clasificacion="Peso normal";
            }else if (imc >= 25&& imc<=29.99){
                clasificacion="Sobrepeso";
            }else if (imc >= 30&& imc<=34.99){
                clasificacion="Obesidad leve";

            }else if (imc >= 35&& imc<=39.99){
                clasificacion="Obesidad media";
            }else {
                clasificacion="Obesidad morbida";
            }

            tvimc.setText(String.format(Locale.getDefault(), "Su IMC es de: %.2f kg/m². Usted se encuentra en la clasificación: %s",
                    imc, clasificacion));

        }
}