package com.example.trabalhobimestre;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;


/**
 * Activity principal que realiza a captura dos dados do usuario (Nome, Idade, Endereco).
 * Gerencia o ciclo de vida para manter os dados nos campos ao retornar.
 * * INTEGRANTES DO GRUPO:
 * Henrique Nunes Peixoto RA: 60300275
 * Rodrigo Valim Junior RA: 60000597
 * Maria Fernanda Bandeira Gobo RA: 60300664
 * * @author Henrique, Rodrigo e Maria Fernanda
 * @version 1.0
 */

public class MainActivity extends AppCompatActivity {

    EditText campoNome, campoIdade, campoEndereco;
    Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d("CicloVida", "MainActivity - onCreate");

        campoNome = findViewById(R.id.edit_nome);
        campoIdade = findViewById(R.id.edit_idade);
        campoEndereco = findViewById(R.id.edit_endereco);
        btnEnviar = findViewById(R.id.btn_salvar);

        if (getIntent().hasExtra("NOME")) {
            campoNome.setText(getIntent().getStringExtra("NOME"));
            campoIdade.setText(getIntent().getStringExtra("IDADE"));
            campoEndereco.setText(getIntent().getStringExtra("ENDERECO"));
        }

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(MainActivity.this, ConfirmacaoActivity.class);
                it.putExtra("NOME", campoNome.getText().toString());
                it.putExtra("IDADE", campoIdade.getText().toString());
                it.putExtra("ENDERECO", campoEndereco.getText().toString());
                startActivity(it);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_sobre) {
            Intent itSobre = new Intent(this, SobreActivity.class);
            startActivity(itSobre);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onStart() { super.onStart(); Log.i("CicloVida", "MainActivity - onStart"); }
    @Override
    protected void onResume() { super.onResume(); Log.i("CicloVida", "MainActivity - onResume"); }
    @Override
    protected void onPause() { super.onPause(); Log.w("CicloVida", "MainActivity - onPause"); }
    @Override
    protected void onStop() { super.onStop(); Log.w("CicloVida", "MainActivity - onStop"); }
    @Override
    protected void onDestroy() { super.onDestroy(); Log.e("CicloVida", "MainActivity - onDestroy"); }
}