package com.example.clau0023.simualgo.controller;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.clau0023.simualgo.R;
import com.example.clau0023.simualgo.model.DijkstraView;

public class DijkstraActivity extends Activity {

    ImageView sommet_1d;
    ImageView sommet_2d;
    ImageView sommet_3d;
    ImageView sommet_4d;
    ImageView sommet_5d;
    ImageView sommet_6d;
    ImageView sommet_7d;
    ImageView sommet_8d;
    ImageView sommet_9d;
    ImageView sommet_10d;
    ImageView sommet_11d;
    TextView descriptiond;
    Button suivantd;
    TextView text1d;
    TextView text2d;
    TextView text3d;
    TextView text4d;
    TextView text5d;
    TextView text6d;
    TextView text7d;
    TextView arete1d;
    TextView arete2d;
    TextView arete3d;
    TextView arete4d;
    TextView arete5d;
    TextView arete6d;
    TextView arete7d;
    TextView arete8d;
    TextView arete9d;
    TextView arete10d;
    TextView arete11d;
    TextView arete12d;
    TextView arete13d;
    TextView arete14d;
    TextView arete15d;
    TextView arete16d;
    TextView arete17d;
    EditText d_sommet1;
    EditText d_sommet2;
    EditText d_sommet3;
    EditText d_sommet4;
    EditText d_sommet5;
    EditText d_sommet6;
    EditText d_sommet7;
    EditText d_sommet8;
    EditText d_sommet9;
    EditText d_sommet10;
    EditText d_sommet11;
    final String TAG = "Cycle de vie";
    int cpt_sui = 0;
    int cpt_er = 0;
    int som_dep = 0;
    int som_arr = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dijkstra);
        Log.i(TAG, "onCreate");

        final RelativeLayout dLayout = findViewById(R.id.dessind);
        final DijkstraView myDijkstraView = new DijkstraView(this);
        dLayout.addView(myDijkstraView);

        sommet_1d = findViewById(R.id.sommet_1d);
        sommet_2d = findViewById(R.id.sommet_2d);
        sommet_3d = findViewById(R.id.sommet_3d);
        sommet_4d = findViewById(R.id.sommet_4d);
        sommet_5d = findViewById(R.id.sommet_5d);
        sommet_6d = findViewById(R.id.sommet_6d);
        sommet_7d = findViewById(R.id.sommet_7d);
        sommet_8d = findViewById(R.id.sommet_8d);
        sommet_9d = findViewById(R.id.sommet_9d);
        sommet_10d = findViewById(R.id.sommet_10d);
        sommet_11d = findViewById(R.id.sommet_11d);
        descriptiond = findViewById(R.id.description_dijkstra);
        suivantd = findViewById(R.id.suivantd);
        text1d = findViewById(R.id.text1d);
        text2d = findViewById(R.id.text2d);
        text3d = findViewById(R.id.text3d);
        text4d = findViewById(R.id.text4d);
        text5d = findViewById(R.id.text5d);
        text6d = findViewById(R.id.text6d);
        text7d = findViewById(R.id.text7d);
        arete1d = findViewById(R.id.arete_1d);
        arete2d = findViewById(R.id.arete_2d);
        arete3d = findViewById(R.id.arete_3d);
        arete4d = findViewById(R.id.arete_4d);
        arete5d = findViewById(R.id.arete_5d);
        arete6d = findViewById(R.id.arete_6d);
        arete7d = findViewById(R.id.arete_7d);
        arete8d = findViewById(R.id.arete_8d);
        arete9d = findViewById(R.id.arete_9d);
        arete10d = findViewById(R.id.arete_10d);
        arete11d = findViewById(R.id.arete_11d);
        arete12d = findViewById(R.id.arete_12d);
        arete13d = findViewById(R.id.arete_13d);
        arete14d = findViewById(R.id.arete_14d);
        arete15d = findViewById(R.id.arete_15d);
        arete16d = findViewById(R.id.arete_16d);
        arete17d = findViewById(R.id.arete_17d);
        d_sommet1 = findViewById(R.id.d_sommet1);
        d_sommet1.setFocusable(false);
        d_sommet1.setClickable(false);
        d_sommet1.setCursorVisible(false);
        d_sommet2 = findViewById(R.id.d_sommet2);
        d_sommet2.setFocusable(false);
        d_sommet2.setClickable(false);
        d_sommet2.setCursorVisible(false);
        d_sommet3 = findViewById(R.id.d_sommet3);
        d_sommet3.setFocusable(false);
        d_sommet3.setClickable(false);
        d_sommet3.setCursorVisible(false);
        d_sommet4 = findViewById(R.id.d_sommet4);
        d_sommet4.setFocusable(false);
        d_sommet4.setClickable(false);
        d_sommet4.setCursorVisible(false);
        d_sommet5 = findViewById(R.id.d_sommet5);
        d_sommet5.setFocusable(false);
        d_sommet5.setClickable(false);
        d_sommet5.setCursorVisible(false);
        d_sommet6 = findViewById(R.id.d_sommet6);
        d_sommet6.setFocusable(false);
        d_sommet6.setClickable(false);
        d_sommet6.setCursorVisible(false);
        d_sommet7 = findViewById(R.id.d_sommet7);
        d_sommet7.setFocusable(false);
        d_sommet7.setClickable(false);
        d_sommet7.setCursorVisible(false);
        d_sommet8 = findViewById(R.id.d_sommet8);
        d_sommet8.setFocusable(false);
        d_sommet8.setClickable(false);
        d_sommet8.setCursorVisible(false);
        d_sommet9 = findViewById(R.id.d_sommet9);
        d_sommet9.setFocusable(false);
        d_sommet9.setClickable(false);
        d_sommet9.setCursorVisible(false);
        d_sommet10 = findViewById(R.id.d_sommet10);
        d_sommet10.setFocusable(false);
        d_sommet10.setClickable(false);
        d_sommet10.setCursorVisible(false);
        d_sommet11 = findViewById(R.id.d_sommet11);
        d_sommet11.setFocusable(false);
        d_sommet11.setClickable(false);
        d_sommet11.setCursorVisible(false);

        suivantd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_sui){
                    case 0:
                        descriptiond.setText(R.string.choix_points);
                        cpt_sui++;
                        break;
                    case 1:
                        descriptiond.setText(R.string.choix_depart);
                        sommet_1d.setClickable(true);
                        sommet_2d.setClickable(true);
                        sommet_3d.setClickable(true);
                        sommet_4d.setClickable(true);
                        sommet_5d.setClickable(true);
                        sommet_6d.setClickable(true);
                        sommet_7d.setClickable(true);
                        sommet_8d.setClickable(true);
                        sommet_9d.setClickable(true);
                        sommet_10d.setClickable(true);
                        sommet_11d.setClickable(true);
                        suivantd.setVisibility(View.INVISIBLE);
                        cpt_sui++;
                        break;
                    case 2:
                        descriptiond.setText(R.string.choix_arrivee);
                        suivantd.setVisibility(View.INVISIBLE);
                        cpt_sui++;
                        break;
                    case 3:
                        if(som_dep == som_arr){
                            descriptiond.setText(R.string.erreur_choix_points);
                            text1d.setText(R.string.vide);
                            text2d.setText(R.string.vide);
                            cpt_sui = 0;
                        } else{
                            descriptiond.setText(R.string.question_choix_4);
                            suivantd.setVisibility(View.INVISIBLE);
                            text1d.setText(R.string.q4_c1);
                            text1d.setClickable(true);
                            text2d.setText(R.string.q4_c2);
                            text2d.setClickable(true);
                            text3d.setText(R.string.q4_c3);
                            text3d.setClickable(true);
                            text4d.setText(R.string.q4_c4);
                            text4d.setClickable(true);
                            cpt_sui++;
                        }
                        break;
                    case 4:
                        descriptiond.setText(R.string.explication_distance_sommet);
                        suivantd.setVisibility(View.INVISIBLE);
                        text1d.setText(R.string.q5_c1);
                        text1d.setClickable(true);
                        text2d.setText(R.string.q5_c2);
                        text2d.setClickable(true);
                        text3d.setText(R.string.q5_c3);
                        text3d.setClickable(true);
                        text4d.setText(R.string.q5_c4);
                        text4d.setClickable(true);
                        cpt_sui++;
                        break;
                    case 5:
                        descriptiond.setText(R.string.explication_choix_point_cle);
                        suivantd.setVisibility(View.INVISIBLE);
                        text1d.setText(R.string.q6_c1);
                        text1d.setClickable(true);
                        text2d.setText(R.string.q6_c2);
                        text2d.setClickable(true);
                        text3d.setText(R.string.q6_c3);
                        text3d.setClickable(true);
                        text4d.setText(R.string.q6_c4);
                        text4d.setClickable(true);
                        cpt_sui++;
                        break;
                    case 6:
                        descriptiond.setText(R.string.extrait_sommet_1);
                        text1d.setText(R.string.s1_a1);
                        text2d.setText(R.string.s1_a2);
                        text3d.setText(R.string.vide);
                        text4d.setText(R.string.vide);
                        cpt_sui++;
                        break;
                    case 7:
                        descriptiond.setText(R.string.question_choix_7);
                        suivantd.setVisibility(View.INVISIBLE);
                        text4d.setText(R.string.q7_c1);
                        text4d.setClickable(true);
                        text5d.setText(R.string.q7_c2);
                        text5d.setClickable(true);
                        text6d.setText(R.string.q7_c3);
                        text6d.setClickable(true);
                        text7d.setText(R.string.q7_c4);
                        text7d.setClickable(true);
                        cpt_sui++;
                        break;
                }
            }
        });

        text1d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch(cpt_sui){
                    case 4:
                        erreurQCM();
                        cpt_er++;
                        break;
                    case 5:
                        bonneReponse();
                        descriptiond.setText(R.string.resultat_q5);
                        suivantd.setVisibility(View.VISIBLE);
                        text1d.setClickable(false);
                        text2d.setClickable(false);
                        text3d.setClickable(false);
                        text4d.setClickable(false);
                        break;
                    case 6:
                        erreurQCM();
                        cpt_er++;
                        break;
                }
            }
        });

        text2d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_sui){
                    case 4:
                        bonneReponse();
                        descriptiond.setText(R.string.resultat_q4);
                        suivantd.setVisibility(View.VISIBLE);
                        text1d.setClickable(false);
                        text2d.setClickable(false);
                        text3d.setClickable(false);
                        text4d.setClickable(false);
                        break;
                    case 5:
                        erreurQCM();
                        cpt_er++;
                        break;
                    case 6:
                        bonneReponse();
                        suivantd.setVisibility(View.VISIBLE);
                        text1d.setClickable(false);
                        text2d.setClickable(false);
                        text3d.setClickable(false);
                        text4d.setClickable(false);
                        break;
                }
            }
        });

        text3d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_sui){
                    case 4:
                        erreurQCM();
                        cpt_er++;
                        break;
                    case 5:
                        erreurQCM();
                        cpt_er++;
                        break;
                    case 6:
                        erreurQCM();
                        cpt_er++;
                        break;
                }
            }
        });

        text4d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_sui){
                    case 4:
                        erreurQCM();
                        cpt_er++;
                        break;
                    case 5:
                        erreurQCM();
                        cpt_er++;
                        break;
                    case 6:
                        erreurQCM();
                        cpt_er++;
                        break;
                }
            }
        });

        sommet_1d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Basilique Saint-Rémi");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 1;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Basilique Saint-Rémi");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 1;
                        break;
                }
            }
        });

        sommet_2d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Cathédrale Notre-Dame");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 2;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Cathédrale Notre-Dame");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 2;
                        break;
                }
            }
        });

        sommet_3d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Gare Centre");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 3;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Gare Centre");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 3;
                        break;
                }
            }
        });

        sommet_4d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Hôpital Robert Debré");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 4;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Hôpital Robert Debré");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 4;
                        break;
                }
            }
        });

        sommet_5d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Hôtel de Ville");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 5;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Hôtel de Ville");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 5;
                        break;
                }
            }
        });

        sommet_6d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Musée de la Reddition");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 6;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Musée de la Reddition");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 6;
                        break;
                }
            }
        });

        sommet_7d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Parc de Champagne");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 7;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Parc de Champagne");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 7;
                        break;
                }
            }
        });

        sommet_8d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Place d\'Erlon");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 8;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Place d\'Erlon");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 8;
                        break;
                }
            }
        });

        sommet_9d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Planétarium");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 9;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Planétarium");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 9;
                        break;
                }
            }
        });

        sommet_10d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "Stade Auguste Delaune");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 10;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "Stade Auguste Delaune");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 10;
                        break;
                }
            }
        });

        sommet_11d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (cpt_sui){
                    case 2:
                        String pt_depart = getResources().getString(R.string.point_depart);
                        String pt_depart_format = String.format(pt_depart, "UFR SEN");
                        text1d.setText(pt_depart_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_dep = 11;
                        break;
                    case 3:
                        String pt_arrivee = getResources().getString(R.string.point_arrivee);
                        String pt_arrivee_format = String.format(pt_arrivee, "UFR SEN");
                        text2d.setText(pt_arrivee_format);
                        suivantd.setVisibility(View.VISIBLE);
                        som_arr = 11;
                        break;
                }
            }
        });
    }

    public void erreurQCM(){
        Toast toast =  Toast.makeText(DijkstraActivity.this, "Erreur ! Mauvaise Reponse ", Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.START | Gravity.TOP, 20, 30);
        toast.show();
    }

    public void bonneReponse(){
        Toast toast =  Toast.makeText(DijkstraActivity.this, "Bonne Reponse ! ", Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.START | Gravity.TOP, 20, 30);
        toast.show();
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
