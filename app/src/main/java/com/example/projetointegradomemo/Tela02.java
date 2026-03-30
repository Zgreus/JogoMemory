package com.example.projetointegradomemo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Tela02 extends AppCompatActivity implements View.OnClickListener {

    private Button btn;
    private EditText caixaNome;
    private EditText caixaIdade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela02);

        // Ligando os componentes
        caixaNome = findViewById(R.id.editTextText);
        caixaIdade = findViewById(R.id.editTextText2);
        btn = findViewById(R.id.button2);

        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        String nome = caixaNome.getText().toString().trim();
        String idade = caixaIdade.getText().toString().trim();

        // Validação dos campos
        if (nome.isEmpty() || idade.isEmpty()) {
            Toast.makeText(this, "Preencha nome e idade!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Enviando dados para Tela03
        Intent i = new Intent(this, Tela03.class);
        i.putExtra("nome", nome);
        i.putExtra("idade", idade);

        startActivity(i);
    }
}