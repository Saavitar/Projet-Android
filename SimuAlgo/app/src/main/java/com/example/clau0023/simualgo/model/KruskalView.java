package com.example.clau0023.simualgo.model;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class KruskalView extends View {

    Paint paint1 = new Paint();
    Paint paint2 = new Paint();
    Paint paint3 = new Paint();
    Paint paint4 = new Paint();
    Paint paint5 = new Paint();
    Paint paint6 = new Paint();
    Paint paint7 = new Paint();
    Paint paint8 = new Paint();
    Paint paint9 = new Paint();
    Paint paint10 = new Paint();
    Paint paint11 = new Paint();
    Paint paint12 = new Paint();
    Paint paint13 = new Paint();
    Paint paint14 = new Paint();
    Paint paint15 = new Paint();
    Paint paint16 = new Paint();
    Paint paint17 = new Paint();

    public KruskalView(Context context){
        super(context);
        paint1.setColor(Color.BLACK);
        paint2.setColor(Color.BLACK);
        paint3.setColor(Color.BLACK);
        paint4.setColor(Color.BLACK);
        paint5.setColor(Color.BLACK);
        paint6.setColor(Color.BLACK);
        paint7.setColor(Color.BLACK);
        paint8.setColor(Color.BLACK);
        paint9.setColor(Color.BLACK);
        paint10.setColor(Color.BLACK);
        paint11.setColor(Color.BLACK);
        paint12.setColor(Color.BLACK);
        paint13.setColor(Color.BLACK);
        paint14.setColor(Color.BLACK);
        paint15.setColor(Color.BLACK);
        paint16.setColor(Color.BLACK);
        paint17.setColor(Color.BLACK);
    }

    @Override
    public void onDraw(Canvas canvas){
        paint1.setStrokeWidth(8);
        paint2.setStrokeWidth(8);
        paint3.setStrokeWidth(8);
        paint4.setStrokeWidth(8);
        paint5.setStrokeWidth(8);
        paint6.setStrokeWidth(8);
        paint7.setStrokeWidth(8);
        paint8.setStrokeWidth(8);
        paint9.setStrokeWidth(8);
        paint10.setStrokeWidth(8);
        paint11.setStrokeWidth(8);
        paint12.setStrokeWidth(8);
        paint13.setStrokeWidth(8);
        paint14.setStrokeWidth(8);
        paint15.setStrokeWidth(8);
        paint16.setStrokeWidth(8);
        paint17.setStrokeWidth(8);
        canvas.drawLine(500, 260, 680, 150, paint1);     //Gare Centre -- Musée Reddition
        canvas.drawLine(700, 600, 750, 200, paint2);     //Place d'Erlon -- Musée Reddition
        canvas.drawLine(850, 180, 930, 440, paint3);     //Musée Reddition -- Hôtel Ville
        canvas.drawLine(850, 520, 770, 640, paint4);     //Hôtel Ville -- Place d'Erlon
        canvas.drawLine(580, 310, 850, 480, paint5);     //Gare Centre -- Hôtel Ville
        canvas.drawLine(470, 420, 250, 1120, paint6);    //Gare Centre -- Planétarium
        canvas.drawLine(680, 740, 610, 910, paint7);     //Place d'Erlon -- Stade
        canvas.drawLine(960, 580, 960, 720, paint8);     //Hôtel Ville -- Cathédrale
        canvas.drawLine(1030, 570, 1670, 1070, paint9);  //Hôtel Ville -- UFR SEN
        canvas.drawLine(970, 920, 1100, 1030, paint10);   //Cathédrale -- Basilique
        canvas.drawLine(1030, 870, 1570, 1110, paint11);  //Cathédrale -- UFR SEN
        canvas.drawLine(700, 1000, 1040, 1100, paint12);  //Stade -- Basilique
        canvas.drawLine(270, 1270, 450, 1420, paint13);   //Planétarium -- Hôpital
        canvas.drawLine(890, 870, 500, 1420, paint14);    //Cathédrale -- Hôpital
        canvas.drawLine(1150, 1210, 1250, 1300, paint15); //Basilique -- Parc
        canvas.drawLine(580, 1500, 1100, 1390, paint16);  //Hôpital -- Parc
        canvas.drawLine(1660, 1220, 1360, 1380, paint17); //UFR SEN -- Parc
    }

    public void colorRed(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.RED);
                break;
            case 2:
                paint2.setColor(Color.RED);
                break;
            case 3:
                paint3.setColor(Color.RED);
                break;
            case 4:
                paint4.setColor(Color.RED);
                break;
            case 5:
                paint5.setColor(Color.RED);
                break;
            case 6:
                paint6.setColor(Color.RED);
                break;
            case 7:
                paint7.setColor(Color.RED);
                break;
            case 8:
                paint8.setColor(Color.RED);
                break;
            case 9:
                paint9.setColor(Color.RED);
                break;
            case 10:
                paint10.setColor(Color.RED);
                break;
            case 11:
                paint11.setColor(Color.RED);
                break;
            case 12:
                paint12.setColor(Color.RED);
                break;
            case 13:
                paint13.setColor(Color.RED);
                break;
            case 14:
                paint14.setColor(Color.RED);
                break;
            case 15:
                paint15.setColor(Color.RED);
                break;
            case 16:
                paint16.setColor(Color.RED);
                break;
            case 17:
                paint17.setColor(Color.RED);
                break;
        }
        invalidate();
    }

    public void colorGreen(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.GREEN);
                break;
            case 2:
                paint2.setColor(Color.GREEN);
                break;
            case 3:
                paint3.setColor(Color.GREEN);
                break;
            case 4:
                paint4.setColor(Color.GREEN);
                break;
            case 5:
                paint5.setColor(Color.GREEN);
                break;
            case 6:
                paint6.setColor(Color.GREEN);
                break;
            case 7:
                paint7.setColor(Color.GREEN);
                break;
            case 8:
                paint8.setColor(Color.GREEN);
                break;
            case 9:
                paint9.setColor(Color.GREEN);
                break;
            case 10:
                paint10.setColor(Color.GREEN);
                break;
            case 11:
                paint11.setColor(Color.GREEN);
                break;
            case 12:
                paint12.setColor(Color.GREEN);
                break;
            case 13:
                paint13.setColor(Color.GREEN);
                break;
            case 14:
                paint14.setColor(Color.GREEN);
                break;
            case 15:
                paint15.setColor(Color.GREEN);
                break;
            case 16:
                paint16.setColor(Color.GREEN);
                break;
            case 17:
                paint17.setColor(Color.GREEN);
                break;
        }
        invalidate();
    }

    public void colorBlack(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.BLACK);
                break;
            case 2:
                paint2.setColor(Color.BLACK);
                break;
            case 3:
                paint3.setColor(Color.BLACK);
                break;
            case 4:
                paint4.setColor(Color.BLACK);
                break;
            case 5:
                paint5.setColor(Color.BLACK);
                break;
            case 6:
                paint6.setColor(Color.BLACK);
                break;
            case 7:
                paint7.setColor(Color.BLACK);
                break;
            case 8:
                paint8.setColor(Color.BLACK);
                break;
            case 9:
                paint9.setColor(Color.BLACK);
                break;
            case 10:
                paint10.setColor(Color.BLACK);
                break;
            case 11:
                paint11.setColor(Color.BLACK);
                break;
            case 12:
                paint12.setColor(Color.BLACK);
                break;
            case 13:
                paint13.setColor(Color.BLACK);
                break;
            case 14:
                paint14.setColor(Color.BLACK);
                break;
            case 15:
                paint15.setColor(Color.BLACK);
                break;
            case 16:
                paint16.setColor(Color.BLACK);
                break;
            case 17:
                paint17.setColor(Color.BLACK);
                break;
        }
        invalidate();
    }

    public void colorWhite(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.WHITE);
                break;
            case 2:
                paint2.setColor(Color.WHITE);
                break;
            case 3:
                paint3.setColor(Color.WHITE);
                break;
            case 4:
                paint4.setColor(Color.WHITE);
                break;
            case 5:
                paint5.setColor(Color.WHITE);
                break;
            case 6:
                paint6.setColor(Color.WHITE);
                break;
            case 7:
                paint7.setColor(Color.WHITE);
                break;
            case 8:
                paint8.setColor(Color.WHITE);
                break;
            case 9:
                paint9.setColor(Color.WHITE);
                break;
            case 10:
                paint10.setColor(Color.WHITE);
                break;
            case 11:
                paint11.setColor(Color.WHITE);
                break;
            case 12:
                paint12.setColor(Color.WHITE);
                break;
            case 13:
                paint13.setColor(Color.WHITE);
                break;
            case 14:
                paint14.setColor(Color.WHITE);
                break;
            case 15:
                paint15.setColor(Color.WHITE);
                break;
            case 16:
                paint16.setColor(Color.WHITE);
                break;
            case 17:
                paint17.setColor(Color.WHITE);
                break;
        }
        invalidate();
    }

    public void blackAll(){
        paint1.setColor(Color.BLACK);
        paint2.setColor(Color.BLACK);
        paint3.setColor(Color.BLACK);
        paint4.setColor(Color.BLACK);
        paint5.setColor(Color.BLACK);
        paint6.setColor(Color.BLACK);
        paint7.setColor(Color.BLACK);
        paint8.setColor(Color.BLACK);
        paint9.setColor(Color.BLACK);
        paint10.setColor(Color.BLACK);
        paint11.setColor(Color.BLACK);
        paint12.setColor(Color.BLACK);
        paint13.setColor(Color.BLACK);
        paint14.setColor(Color.BLACK);
        paint15.setColor(Color.BLACK);
        paint16.setColor(Color.BLACK);
        paint17.setColor(Color.BLACK);
        invalidate();
    }

    public void whiteAll(){
        paint1.setColor(Color.WHITE);
        paint2.setColor(Color.WHITE);
        paint3.setColor(Color.WHITE);
        paint4.setColor(Color.WHITE);
        paint5.setColor(Color.WHITE);
        paint6.setColor(Color.WHITE);
        paint7.setColor(Color.WHITE);
        paint8.setColor(Color.WHITE);
        paint9.setColor(Color.WHITE);
        paint10.setColor(Color.WHITE);
        paint11.setColor(Color.WHITE);
        paint12.setColor(Color.WHITE);
        paint13.setColor(Color.WHITE);
        paint14.setColor(Color.WHITE);
        paint15.setColor(Color.WHITE);
        paint16.setColor(Color.WHITE);
        paint17.setColor(Color.WHITE);
        invalidate();
    }

    public boolean estRouge(int id_arete){
        switch(id_arete){
            case 1:
                return paint1.getColor() == Color.RED;
            case 2:
                return paint2.getColor() == Color.RED;
            case 3:
                return paint3.getColor() == Color.RED;
            case 4:
                return paint4.getColor() == Color.RED;
            case 5:
                return paint5.getColor() == Color.RED;
            case 6:
                return paint6.getColor() == Color.RED;
            case 7:
                return paint7.getColor() == Color.RED;
            case 8:
                return paint8.getColor() == Color.RED;
            case 9:
                return paint9.getColor() == Color.RED;
            case 10:
                return paint10.getColor() == Color.RED;
            case 11:
                return paint11.getColor() == Color.RED;
            case 12:
                return paint12.getColor() == Color.RED;
            case 13:
                return paint13.getColor() == Color.RED;
            case 14:
                return paint14.getColor() == Color.RED;
            case 15:
                return paint15.getColor() == Color.RED;
            case 16:
                return paint16.getColor() == Color.RED;
            case 17:
                return paint17.getColor() == Color.RED;
            default:
                return false;
        }
    }
}