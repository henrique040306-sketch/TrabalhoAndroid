package com.example.trabalhobimestre;


import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


/**
 * Activity de confirmacao que exibe os dados recebidos da MainActivity.
 * Permite ao usuario confirmar o salvamento ou retornar para edicao.
 * * INTEGRANTES DO GRUPO:
 * Henrique Nunes Peixoto RA: 60300275
 * Rodrigo Valim Junior RA: 60000597
 * Maria Fernanda Bandeira Gobo RA: 60300664
 * * @author Henrique, Rodrigo e Maria Fernanda
 * @version 1.0
 */


public class ConfirmacaoActivity extends AppCompatActivity {

    TextView tvDados;
    Button bSim, bNao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacao);
        Log.d("CicloVida", "ConfirmacaoActivity - onCreate");

        tvDados = findViewById(R.id.txt_resultado);
        bSim = findViewById(R.id.btn_sim);
        bNao = findViewById(R.id.btn_nao);

        Bundle dados = getIntent().getExtras();
        String n = dados.getString("NOME");
        String i = dados.getString("IDADE");
        String e = dados.getString("ENDERECO");

        tvDados.setText("Nome: " + n + "\nIdade: " + i + "\nEndereço: " + e);

        bSim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ConfirmacaoActivity.this, R.string.msg_sucesso, Toast.LENGTH_SHORT).show();
                Intent voltarInicio = new Intent(ConfirmacaoActivity.this, MainActivity.class);
                voltarInicio.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(voltarInicio);
            }
        });

        bNao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent voltarCorrigir = new Intent(ConfirmacaoActivity.this, MainActivity.class);
                voltarCorrigir.putExtra("NOME", n);
                voltarCorrigir.putExtra("IDADE", i);
                voltarCorrigir.putExtra("ENDERECO", e);
                startActivity(voltarCorrigir);
            }
        });
    }
}