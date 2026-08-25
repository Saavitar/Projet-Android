package com.example.clau0023.simualgo.controller;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.clau0023.simualgo.R;

public class MainActivity extends Activity {

    final String TAG = "Cycle de vie";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.i(TAG, "onCreate");

        TextView accueil = findViewById(R.id.accueil);
        TextView username = findViewById(R.id.username);
        EditText name = findViewById(R.id.name);
        TextView mdp = findViewById(R.id.mdp);
        EditText password = findViewById(R.id.password);
        Button logAdmin = findViewById(R.id.logAdmin);

        Button logSpec = findViewById(R.id.logSpec);
        logSpec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mainActivity2Intent = new Intent(MainActivity.this, SecondaryActivity.class);
                startActivity(mainActivity2Intent);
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