package com.example.clau0023.simualgo.controller;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.clau0023.simualgo.R;

public class SecondaryActivity extends Activity {

    final String TAG = "Cycle de vie";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secondary);
        TextView choix = findViewById(R.id.choixtheme);
        Button theme1 = findViewById(R.id.theme1);

        theme1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent AlgorithmiqueActivityIntent = new Intent(SecondaryActivity.this, AlgorithmiqueActivity.class);
                startActivity(AlgorithmiqueActivityIntent);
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