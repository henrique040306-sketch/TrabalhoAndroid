package com.example.trabalhobimestre;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;


/**
 * Activity que exibe as informacoes sobre os desenvolvedores do projeto.
 * * INTEGRANTES DO GRUPO:
 * Henrique Nunes Peixoto RA: 60300275
 * Rodrigo Valim Junior RA: 60000597
 * Maria Fernanda Bandeira Gobo RA: 60300664
 * * @author Henrique, Rodrigo e Maria Fernanda
 * @version 1.0
 */


public class SobreActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sobre);
        Log.d("CicloVida", "SobreActivity - onCreate");
    }
}