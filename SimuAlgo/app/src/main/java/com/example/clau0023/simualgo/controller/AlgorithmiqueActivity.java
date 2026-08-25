package com.example.clau0023.simualgo.controller;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import android.util.Log;

import com.example.clau0023.simualgo.R;

public class AlgorithmiqueActivity extends Activity {

    final String TAG = "Cycle de vie";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_algorithmique);
        TextView choix = findViewById(R.id.choixactivite);
        Button activite1 = findViewById(R.id.activite1);
        Button activite2 = findViewById(R.id.activite2);

        activite1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent KruskalActivityIntent = new Intent(AlgorithmiqueActivity.this, KruskalActivity.class);
                startActivity(KruskalActivityIntent);
            }
        });

        activite2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent DijkstraActivityIntent = new Intent(AlgorithmiqueActivity.this, DijkstraActivity.class);
                startActivity(DijkstraActivityIntent);
            }
        });
    }

    @Override
    protected void onStart(){
        super.onStart();
        Log.i(TAG, "onStart");
    }

    @Override
    protected void onRestart(){
        super.onRestart();
        Log.i(TAG, "onRestart");
    }

    @Override
    protected void onResume(){
        super.onResume();
        Log.i(TAG, "onResume");
    }

    @Override
    protected void onPause(){
        super.onPause();
        Log.i(TAG, "onPause");
    }

    @Override
    protected void onStop(){
        super.onStop();
        Log.i(TAG, "onStop");
    }

    @Override
    protected void onDestroy(){
        super.onDestroy();
        Log.i(TAG, "onDestroy");
    }
}