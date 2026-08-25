package com.example.clau0023.simualgo.controller;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.clau0023.simualgo.R;
import com.example.clau0023.simualgo.model.KruskalView;

public class KruskalActivity extends Activity {

    ImageView sommet_1k;
    ImageView sommet_2k;
    ImageView sommet_3k;
    ImageView sommet_4k;
    ImageView sommet_5k;
    ImageView sommet_6k;
    ImageView sommet_7k;
    ImageView sommet_8k;
    ImageView sommet_9k;
    ImageView sommet_10k;
    ImageView sommet_11k;
    TextView descriptionk;
    Button suivantk;
    TextView text1k;
    TextView text2k;
    TextView text3k;
    TextView text4k;
    TextView text5k;
    TextView text6k;
    TextView text7k;
    TextView text8k;
    TextView text9k;
    TextView text10k;
    TextView text11k;
    TextView text12k;
    TextView text13k;
    TextView text14k;
    TextView text15k;
    TextView text16k;
    TextView text17k;
    TextView arete1k;
    TextView arete2k;
    TextView arete3k;
    TextView arete4k;
    TextView arete5k;
    TextView arete6k;
    TextView arete7k;
    TextView arete8k;
    TextView arete9k;
    TextView arete10k;
    TextView arete11k;
    TextView arete12k;
    TextView arete13k;
    TextView arete14k;
    TextView arete15k;
    TextView arete16k;
    TextView arete17k;
    Button fin_construction_arbre;
    final String TAG = "Cycle de vie";
    int cpt_are = 0;
    int cpt_suiv = 0;
    int cpt_err = 0;
    int anArete = 0;
    int tmp = 0;

    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kruskal);
        Log.i(TAG, "onCreate");

        final RelativeLayout kLayout = findViewById(R.id.dessink);
        final KruskalView myKruskalView = new KruskalView(this);
        kLayout.addView(myKruskalView);

        sommet_1k = findViewById(R.id.sommet_1k);
        sommet_2k = findViewById(R.id.sommet_2k);
        sommet_3k = findViewById(R.id.sommet_3k);
        sommet_4k = findViewById(R.id.sommet_4k);
        sommet_5k = findViewById(R.id.sommet_5k);
        sommet_6k = findViewById(R.id.sommet_6k);
        sommet_7k = findViewById(R.id.sommet_7k);
        sommet_8k = findViewById(R.id.sommet_8k);
        sommet_9k = findViewById(R.id.sommet_9k);
        sommet_10k = findViewById(R.id.sommet_10k);
        sommet_11k = findViewById(R.id.sommet_11k);
        descriptionk = findViewById(R.id.description_kruskal);
        suivantk = findViewById(R.id.suivant);
        text1k = findViewById(R.id.text1k);
        text2k = findViewById(R.id.text2k);
        text3k = findViewById(R.id.text3k);
        text4k = findViewById(R.id.text4k);
        text5k = findViewById(R.id.text5k);
        text6k = findViewById(R.id.text6k);
        text7k = findViewById(R.id.text7k);
        text8k = findViewById(R.id.text8k);
        text9k = findViewById(R.id.text9k);
        text10k = findViewById(R.id.text10k);
        text11k = findViewById(R.id.text11k);
        text12k = findViewById(R.id.text12k);
        text13k = findViewById(R.id.text13k);
        text14k = findViewById(R.id.text14k);
        text15k = findViewById(R.id.text15k);
        text16k = findViewById(R.id.text16k);
        text17k = findViewById(R.id.text17k);
        arete1k = findViewById(R.id.arete_1k);
        arete2k = findViewById(R.id.arete_2k);
        arete3k = findViewById(R.id.arete_3k);
        arete4k = findViewById(R.id.arete_4k);
        arete5k = findViewById(R.id.arete_5k);
        arete6k = findViewById(R.id.arete_6k);
        arete7k = findViewById(R.id.arete_7k);
        arete8k = findViewById(R.id.arete_8k);
        arete9k = findViewById(R.id.arete_9k);
        arete10k = findViewById(R.id.arete_10k);
        arete11k = findViewById(R.id.arete_11k);
        arete12k = findViewById(R.id.arete_12k);
        arete13k = findViewById(R.id.arete_13k);
        arete14k = findViewById(R.id.arete_14k);
        arete15k = findViewById(R.id.arete_15k);
        arete16k = findViewById(R.id.arete_16k);
        arete17k = findViewById(R.id.arete_17k);
        fin_construction_arbre = findViewById(R.id.fin_arbre);
        fin_construction_arbre.setVisibility(View.INVISIBLE);

        suivantk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch(cpt_suiv){
                    case 0:
                        descriptionk.setText(R.string.question_choix_1);
                        suivantk.setVisibility(View.INVISIBLE);
                        text1k.setText(R.string.q1_c1);
                        text1k.setClickable(true);
                        text2k.setText(R.string.q1_c2);
                        text2k.setClickable(true);
                        text3k.setText(R.string.q1_c3);
                        text3k.setClickable(true);
                        text4k.setText(R.string.q1_c4);
                        text4k.setClickable(true);
                        cpt_suiv++;
                        break;
                    case 1:
                        descriptionk.setText(R.string.explication_tri);
                        suivantk.setVisibility(View.INVISIBLE);
                        text1k.setText(R.string.vide);
                        text2k.setText(R.string.vide);
                        text3k.setText(R.string.vide);
                        text4k.setText(R.string.vide);
                        arete1k.setClickable(true);
                        arete2k.setClickable(true);
                        arete3k.setClickable(true);
                        arete4k.setClickable(true);
                        arete5k.setClickable(true);
                        arete6k.setClickable(true);
                        arete7k.setClickable(true);
                        arete8k.setClickable(true);
                        arete9k.setClickable(true);
                        arete10k.setClickable(true);
                        arete11k.setClickable(true);
                        arete12k.setClickable(true);
                        arete13k.setClickable(true);
                        arete14k.setClickable(true);
                        arete15k.setClickable(true);
                        arete16k.setClickable(true);
                        arete17k.setClickable(true);
                        cpt_are++;
                        cpt_suiv++;
                        break;
                    case 2:
                        descriptionk.setText(R.string.question_choix_2);
                        suivantk.setVisibility(View.INVISIBLE);
                        text1k.setText(R.string.q2_c1);
                        text1k.setClickable(true);
                        text2k.setText(R.string.q2_c2);
                        text2k.setClickable(true);
                        text3k.setText(R.string.q2_c3);
                        text3k.setClickable(true);
                        text4k.setText(R.string.q2_c4);
                        text4k.setClickable(true);
                        text5k.setText(R.string.vide);
                        text6k.setText(R.string.vide);
                        text7k.setText(R.string.vide);
                        text8k.setText(R.string.vide);
                        text9k.setText(R.string.vide);
                        text10k.setText(R.string.vide);
                        text11k.setText(R.string.vide);
                        text12k.setText(R.string.vide);
                        text13k.setText(R.string.vide);
                        text14k.setText(R.string.vide);
                        text15k.setText(R.string.vide);
                        text16k.setText(R.string.vide);
                        text17k.setText(R.string.vide);
                        myKruskalView.blackAll();
                        cpt_suiv++;
                        break;
                    case 3:
                        descriptionk.setText(R.string.question_choix_3);
                        suivantk.setVisibility(View.INVISIBLE);
                        text1k.setText(R.string.q3_c1);
                        text1k.setClickable(true);
                        text2k.setText(R.string.q3_c2);
                        text2k.setClickable(true);
                        text3k.setText(R.string.q3_c3);
                        text3k.setClickable(true);
                        text4k.setText(R.string.q3_c4);
                        text4k.setClickable(true);
                        cpt_suiv++;
                        break;
                    case 4:     //Premiere arete
                        suivantk.setVisibility(View.INVISIBLE);
                        text1k.setText(R.string.vide);
                        text2k.setText(R.string.vide);
                        text3k.setText(R.string.vide);
                        text4k.setText(R.string.vide);
                        myKruskalView.whiteAll();
                        arete1k.setClickable(true);
                        arete2k.setClickable(true);
                        arete3k.setClickable(true);
                        arete4k.setClickable(true);
                        arete5k.setClickable(true);
                        arete6k.setClickable(true);
                        arete7k.setClickable(true);
                        arete8k.setClickable(true);
                        arete9k.setClickable(true);
                        arete10k.setClickable(true);
                        arete11k.setClickable(true);
                        arete12k.setClickable(true);
                        arete13k.setClickable(true);
                        arete14k.setClickable(true);
                        arete15k.setClickable(true);
                        arete16k.setClickable(true);
                        arete17k.setClickable(true);
                        fin_construction_arbre.setVisibility(View.VISIBLE);
                        cpt_suiv++;
                        break;
                    case 5:
                        if(anArete == 8){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete1_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 6:     //Deuxieme arete
                        descriptionk.setText(R.string.arete2_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 7:
                        if(anArete == 1){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete2_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 8:     //Troisieme arete
                        descriptionk.setText(R.string.arete3_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 9:
                        if(anArete == 17){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete3_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 10:    //Quatrieme arete
                        descriptionk.setText(R.string.arete4_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 11:
                        if(anArete == 4){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete4_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 12:    //Cinquieme arete
                        descriptionk.setText(R.string.arete5_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 13:
                        if(anArete == 5){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete5_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 14:    //Sixieme arete
                        descriptionk.setText(R.string.arete6_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 15:
                        if(anArete == 15){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete6_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 16:    //Septieme arete
                        descriptionk.setText(R.string.arete7_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 17:
                        if(anArete == 13){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete7_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 18:    //Huitieme arete
                        descriptionk.setText(R.string.arete8_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 19:
                        if(anArete == 3){
                            if(myKruskalView.estRouge(anArete)) {
                                bonneReponse();
                                descriptionk.setText(R.string.arete8_v);
                            }
                            else {
                                erreurQCM();
                                descriptionk.setText(R.string.arete8_f);
                                myKruskalView.colorRed(anArete);
                                cpt_err++;
                            }
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 20:    //Neuvieme arete
                        descriptionk.setText(R.string.arete9_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 21:
                        if(anArete == 2){
                            if(myKruskalView.estRouge(anArete)) {
                                bonneReponse();
                                descriptionk.setText(R.string.arete9_v);
                            }
                            else {
                                erreurQCM();
                                descriptionk.setText(R.string.arete9_f);
                                myKruskalView.colorRed(anArete);
                                cpt_err++;
                            }
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 22:    //Dixieme arete
                        descriptionk.setText(R.string.arete10_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 23:
                        if(anArete == 12){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete10_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 24:    //Onzieme arete
                        descriptionk.setText(R.string.arete11_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 25:
                        if(anArete == 10){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                                cpt_err++;
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete11_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 26:    //Douzieme arete
                        descriptionk.setText(R.string.arete12_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 27:
                        if(anArete == 7){
                            if(myKruskalView.estRouge(anArete)) {
                                bonneReponse();
                                descriptionk.setText(R.string.arete12_v);
                            }
                            else {
                                erreurQCM();
                                descriptionk.setText(R.string.arete12_f);
                                myKruskalView.colorRed(anArete);
                                cpt_err++;
                            }
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 28:    //Treizieme arete
                        descriptionk.setText(R.string.arete13_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 29:
                        if(anArete == 6){
                            if(myKruskalView.estRouge(anArete)){
                                erreurQCM();
                                descriptionk.setText(R.string.arete_f);
                            } else{
                                bonneReponse();
                                descriptionk.setText(R.string.arete13_v);
                            }
                            myKruskalView.colorGreen(anArete);
                            anArete = 0;
                            cpt_suiv++;
                        } else{
                            erreurQCM();
                            descriptionk.setText(R.string.arete_fausse_route);
                            myKruskalView.colorRed(anArete);
                            suivantk.setVisibility(View.INVISIBLE);
                            cpt_err++;
                        }
                        break;
                    case 30:    //Boucle infini arbre complet
                        descriptionk.setText(R.string.arete14_ajout);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_suiv++;
                        break;
                    case 31:
                        erreurQCM();
                        descriptionk.setText(R.string.arete_f_final);
                        myKruskalView.colorRed(anArete);
                        suivantk.setVisibility(View.INVISIBLE);
                        cpt_err++;
                        break;
                    case 32:    //Fin Activité
                        descriptionk.setText(R.string.fin_activite_kruskal);
                        String msg_err = getResources().getString(R.string.nb_error);
                        String msg_err_format = String.format(msg_err, cpt_err, 0);
                        text1k.setTextColor(getResources().getColor(R.color.black));
                        text1k.setText(msg_err_format);
                        suivantk.setText(R.string.fin_activite);
                        cpt_suiv++;
                        break;
                    case 33:
                        KruskalActivity.this.finish();
                        break;
                }
            }
        });

        text1k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch(cpt_suiv){
                    case 1:
                        erreurQCM();
                        cpt_err++;
                        break;
                    case 3:
                        erreurQCM();
                        cpt_err++;
                        break;
                    case 4:
                        suivantk.setVisibility(View.VISIBLE);
                        descriptionk.setText(R.string.resultat_q3);
                        text2k.setClickable(false);
                        text3k.setClickable(false);
                        text4k.setClickable(false);
                        bonneReponse();
                        break;
                }
            }
        });

        text2k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch(cpt_suiv){
                    case 1:
                        erreurQCM();
                        cpt_err++;
                        break;
                    case 3:
                        suivantk.setVisibility(View.VISIBLE);
                        descriptionk.setText(R.string.resultat_q2);
                        text1k.setClickable(false);
                        text2k.setClickable(false);
                        text4k.setClickable(false);
                        bonneReponse();
                        break;
                    case 4:
                        erreurQCM();
                        cpt_err++;
                        break;
                }

            }
        });

        text3k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 1:
                        suivantk.setVisibility(View.VISIBLE);
                        descriptionk.setText(R.string.resultat_q1);
                        text1k.setClickable(false);
                        text2k.setClickable(false);
                        text4k.setClickable(false);
                        bonneReponse();
                        break;
                    case 3:
                        erreurQCM();
                        cpt_err++;
                        break;
                    case 4:
                        erreurQCM();
                        cpt_err++;
                        break;
                }
            }
        });

        text4k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 1:
                        erreurQCM();
                        cpt_err++;
                        break;
                    case 3:
                        erreurQCM();
                        cpt_err++;
                        break;
                    case 4:
                        erreurQCM();
                        cpt_err++;
                        break;
                }
            }
        });

        arete1k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch(cpt_suiv){
                    case 2:
                        if(cpt_are == 2){
                            myKruskalView.colorGreen(1);
                            text2k.setText(R.string.arete1);
                            arete1k.setClickable(false);
                            cpt_are++;
                        } else{
                            myKruskalView.colorRed(1);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(1);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(1);
                            tmp++;
                        }
                        anArete = 1;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(1);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(1);
                            tmp++;
                        }
                        anArete = 1;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete2k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch(cpt_suiv){
                    case 2:
                        if(cpt_are == 9){
                            myKruskalView.colorGreen(2);
                            text9k.setText(R.string.arete2);
                            arete2k.setClickable(false);
                            cpt_are++;
                        } else {
                            myKruskalView.colorRed(2);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(2);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(2);
                            tmp++;
                        }
                        anArete = 2;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete3k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 8){
                            myKruskalView.colorGreen(3);
                            text8k.setText(R.string.arete3);
                            arete3k.setClickable(false);
                            cpt_are++;
                        } else{
                            myKruskalView.colorRed(3);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(3);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(3);
                            tmp++;
                        }
                        anArete = 3;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete4k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 4){
                            myKruskalView.colorGreen(4);
                            text4k.setText(R.string.arete4);
                            arete4k.setClickable(false);
                            cpt_are++;
                        } else{
                            myKruskalView.colorRed(4);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(4);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(4);
                            tmp++;
                        }
                        anArete = 4;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(4);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(4);
                            tmp++;
                        }
                        anArete = 4;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(4);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(4);
                            tmp++;
                        }
                        anArete = 4;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(4);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(4);
                            tmp++;
                        }
                        anArete = 4;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete5k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 5){
                            myKruskalView.colorGreen(5);
                            text5k.setText(R.string.arete5);
                            arete5k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(5);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(5);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(5);
                            tmp++;
                        }
                        anArete = 5;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(5);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(5);
                            tmp++;
                        }
                        anArete = 5;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(5);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(5);
                            tmp++;
                        }
                        anArete = 5;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(5);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(5);
                            tmp++;
                        }
                        anArete = 5;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(5);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(5);
                            tmp++;
                        }
                        anArete = 5;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete6k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 13){
                            myKruskalView.colorGreen(6);
                            text13k.setText(R.string.arete6);
                            arete6k.setClickable(false);
                            cpt_are++;
                        } else if (cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(6);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 25:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 27:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 29:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(6);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(6);
                            tmp++;
                        }
                        anArete = 6;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete7k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 12){
                            myKruskalView.colorGreen(7);
                            text12k.setText(R.string.arete7);
                            arete7k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(7);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 25:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 27:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(7);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(7);
                            tmp++;
                        }
                        anArete = 7;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete8k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 1){
                            myKruskalView.colorGreen(8);
                            text1k.setText(R.string.arete8);
                            arete8k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(8);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(8);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(8);
                            tmp++;
                        }
                        anArete = 8;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete9k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 16){
                            myKruskalView.colorGreen(9);
                            text16k.setText(R.string.arete9);
                            arete9k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(9);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 25:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 27:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 29:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 31:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(9);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(9);
                            tmp++;
                        }
                        anArete = 9;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete10k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 11){
                            myKruskalView.colorGreen(10);
                            text11k.setText(R.string.arete10);
                            arete10k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(10);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 25:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(10);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(10);
                            tmp++;
                        }
                        anArete = 10;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete11k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 14){
                            myKruskalView.colorGreen(11);
                            text14k.setText(R.string.arete11);
                            arete11k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(11);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 25:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 27:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 29:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 31:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(11);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(11);
                            tmp++;
                        }
                        anArete = 11;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete12k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 10){
                            myKruskalView.colorGreen(12);
                            text10k.setText(R.string.arete12);
                            arete12k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(12);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(12);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(12);
                            tmp++;
                        }
                        anArete = 12;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete13k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 7){
                            myKruskalView.colorGreen(13);
                            text7k.setText(R.string.arete13);
                            arete13k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(13);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(13);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(13);
                            tmp++;
                        }
                        anArete = 13;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(13);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(13);
                            tmp++;
                        }
                        anArete = 13;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(13);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(13);
                            tmp++;
                        }
                        anArete = 13;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(13);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(13);
                            tmp++;
                        }
                        anArete = 13;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(13);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(13);
                            tmp++;
                        }
                        anArete = 13;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(13);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(13);
                            tmp++;
                        }
                        anArete = 13;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(13);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(13);
                            tmp++;
                        }
                        anArete = 13;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete14k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch(cpt_suiv){
                    case 2:
                        if(cpt_are == 17){
                            myKruskalView.colorGreen(14);
                            text17k.setText(R.string.arete14);
                            arete14k.setClickable(false);
                            cpt_are++;
                            suivantk.setVisibility(View.VISIBLE);
                        } else{
                            myKruskalView.colorRed(14);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 25:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 27:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 29:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 31:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(14);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(14);
                            tmp++;
                        }
                        anArete = 14;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete15k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch(cpt_suiv){
                    case 2:
                        if(cpt_are == 6){
                            myKruskalView.colorGreen(15);
                            text6k.setText(R.string.arete15);
                            arete15k.setClickable(false);
                            cpt_are++;
                        } else{
                            myKruskalView.colorRed(15);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(15);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(15);
                            tmp++;
                        }
                        anArete = 15;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(15);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(15);
                            tmp++;
                        }
                        anArete = 15;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(15);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(15);
                            tmp++;
                        }
                        anArete = 15;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(15);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(15);
                            tmp++;
                        }
                        anArete = 15;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(15);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(15);
                            tmp++;
                        }
                        anArete = 15;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(15);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(15);
                            tmp++;
                        }
                        anArete = 15;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete16k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 15){
                            myKruskalView.colorGreen(16);
                            text15k.setText(R.string.arete16);
                            arete16k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(16);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 11:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 13:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 15:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 17:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 19:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 21:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 23:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 25:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 27:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 29:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 31:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(16);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(16);
                            tmp++;
                        }
                        anArete = 16;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        arete17k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (cpt_suiv){
                    case 2:
                        if(cpt_are == 3){
                            myKruskalView.colorGreen(17);
                            text3k.setText(R.string.arete17);
                            arete17k.setClickable(false);
                            cpt_are++;
                        } else if(cpt_are >= 1 && cpt_are < 18){
                            myKruskalView.colorRed(17);
                            erreurAretes();
                            cpt_err++;
                        }
                        break;
                    case 5:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(17);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(17);
                            tmp++;
                        }
                        anArete = 17;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 7:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(17);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(17);
                            tmp++;
                        }
                        anArete = 17;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                    case 9:
                        if(anArete != 0){
                            myKruskalView.colorWhite(anArete);
                        }
                        if((tmp % 2) == 0){
                            myKruskalView.colorBlack(17);
                            tmp++;
                        } else{
                            myKruskalView.colorRed(17);
                            tmp++;
                        }
                        anArete = 17;
                        suivantk.setVisibility(View.VISIBLE);
                        break;
                }
            }
        });

        fin_construction_arbre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(cpt_suiv >= 30){
                    arbre_complet();
                    descriptionk.setText(R.string.resultat_final);
                    fin_construction_arbre.setVisibility(View.INVISIBLE);
                    suivantk.setVisibility(View.VISIBLE);
                    if(anArete != 0){
                        myKruskalView.colorWhite(anArete);
                    }
                    cpt_suiv++;
                } else{
                    erreurFinActivite();
                }
            }
        });
    }

    public void erreurAretes(){
        Toast toast =  Toast.makeText(KruskalActivity.this, "Erreur ! Mauvaix choix d\'arete ", Toast.LENGTH_SHORT);
        toast.show();
    }

    public void erreurQCM(){
        Toast toast =  Toast.makeText(KruskalActivity.this, "Erreur ! Mauvaise Reponse ", Toast.LENGTH_SHORT);
        toast.show();
    }

    public void erreurFinActivite(){
        Toast toast =  Toast.makeText(KruskalActivity.this, "Erreur ! Le reseau routier n\'est pas complet. ", Toast.LENGTH_SHORT);
        toast.show();
    }

    public void arbre_complet(){
        Toast toast =  Toast.makeText(KruskalActivity.this, "Felicitations ! L\'arbre est complet. ", Toast.LENGTH_SHORT);
        toast.show();
    }

    public void bonneReponse(){
        Toast toast =  Toast.makeText(KruskalActivity.this, "Bonne Reponse ! ", Toast.LENGTH_SHORT);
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
