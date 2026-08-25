package com.example.clau0023.simualgo.model;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.support.v7.graphics.drawable.DrawerArrowDrawable;
import android.view.View;

import com.example.clau0023.simualgo.R;

public class DijkstraView extends View {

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

    Paint pointe1 = new Paint();
    Paint pointe2 = new Paint();
    Paint pointe3 = new Paint();
    Paint pointe4 = new Paint();
    Paint pointe5 = new Paint();
    Paint pointe6 = new Paint();
    Paint pointe7 = new Paint();
    Paint pointe8 = new Paint();
    Paint pointe9 = new Paint();
    Paint pointe10 = new Paint();
    Paint pointe11 = new Paint();
    Paint pointe12 = new Paint();
    Paint pointe13 = new Paint();
    Paint pointe14 = new Paint();
    Paint pointe15 = new Paint();
    Paint pointe16 = new Paint();
    Paint pointe17 = new Paint();
    Path path1 = new Path();        //Pointe de flèche vers le haut
    Path path2 = new Path();        //Pointe de flèche vers le bas


    public DijkstraView(Context context){
        super(context);
        paint1.setColor(Color.BLACK);
        pointe1.setColor(Color.BLACK);
        paint2.setColor(Color.BLACK);
        pointe2.setColor(Color.BLACK);
        paint3.setColor(Color.BLACK);
        pointe3.setColor(Color.BLACK);
        paint4.setColor(Color.BLACK);
        pointe4.setColor(Color.BLACK);
        paint5.setColor(Color.BLACK);
        pointe5.setColor(Color.BLACK);
        paint6.setColor(Color.BLACK);
        pointe6.setColor(Color.BLACK);
        paint7.setColor(Color.BLACK);
        pointe7.setColor(Color.BLACK);
        paint8.setColor(Color.BLACK);
        pointe8.setColor(Color.BLACK);
        paint9.setColor(Color.BLACK);
        pointe9.setColor(Color.BLACK);
        paint10.setColor(Color.BLACK);
        pointe10.setColor(Color.BLACK);
        paint11.setColor(Color.BLACK);
        pointe11.setColor(Color.BLACK);
        paint12.setColor(Color.BLACK);
        pointe12.setColor(Color.BLACK);
        paint13.setColor(Color.BLACK);
        pointe13.setColor(Color.BLACK);
        paint14.setColor(Color.BLACK);
        pointe14.setColor(Color.BLACK);
        paint15.setColor(Color.BLACK);
        pointe15.setColor(Color.BLACK);
        paint16.setColor(Color.BLACK);
        pointe16.setColor(Color.BLACK);
        paint17.setColor(Color.BLACK);
        pointe17.setColor(Color.BLACK);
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
        pointe1.setStyle(Paint.Style.STROKE);
        pointe2.setStyle(Paint.Style.STROKE);
        pointe3.setStyle(Paint.Style.STROKE);
        pointe4.setStyle(Paint.Style.STROKE);
        pointe5.setStyle(Paint.Style.STROKE);
        pointe6.setStyle(Paint.Style.STROKE);
        pointe7.setStyle(Paint.Style.STROKE);
        pointe8.setStyle(Paint.Style.STROKE);
        pointe9.setStyle(Paint.Style.STROKE);
        pointe10.setStyle(Paint.Style.STROKE);
        pointe11.setStyle(Paint.Style.STROKE);
        pointe12.setStyle(Paint.Style.STROKE);
        pointe13.setStyle(Paint.Style.STROKE);
        pointe14.setStyle(Paint.Style.STROKE);
        pointe15.setStyle(Paint.Style.STROKE);
        pointe16.setStyle(Paint.Style.STROKE);
        pointe17.setStyle(Paint.Style.STROKE);
        pointe1.setStrokeWidth(8);
        pointe2.setStrokeWidth(8);
        pointe3.setStrokeWidth(8);
        pointe4.setStrokeWidth(8);
        pointe5.setStrokeWidth(8);
        pointe6.setStrokeWidth(8);
        pointe7.setStrokeWidth(8);
        pointe8.setStrokeWidth(8);
        pointe9.setStrokeWidth(8);
        pointe10.setStrokeWidth(8);
        pointe11.setStrokeWidth(8);
        pointe12.setStrokeWidth(8);
        pointe13.setStrokeWidth(8);
        pointe14.setStrokeWidth(8);
        pointe15.setStrokeWidth(8);
        pointe16.setStrokeWidth(8);
        pointe17.setStrokeWidth(8);

        path1.moveTo(0, -10);
        path1.lineTo(5, 0);
        path1.lineTo(-5, 0);
        path1.close();

        path2.moveTo(0, 10);
        path2.lineTo(5, 0);
        path2.lineTo(-5, 0);
        path2.close();

        canvas.drawLine(660, 150, 510, 320, paint1);     //Musée Reddition -- Gare Centre
        path1.offset(510, 320);
        canvas.drawPath(path1, pointe1);

        canvas.drawLine(720, 620, 750, 250, paint2);     //Place d'Erlon -- Musée Reddition
        path1.offset(240, -70);
        canvas.drawPath(path1, pointe2);

        canvas.drawLine(950, 470, 850, 180, paint3);     //Hôtel Ville -- Musée Reddition
        path1.offset(100, -70);
        canvas.drawPath(path1, pointe3);

        canvas.drawLine(860, 560, 770, 650, paint4);     //Hôtel Ville -- Place d'Erlon
        path1.offset(-80, 470);
        canvas.drawPath(path1, pointe4);

        canvas.drawLine(580, 400, 870, 500, paint5);     //Gare Centre -- Hôtel Ville
        path1.offset(100, -150);
        canvas.drawPath(path1, pointe5);

        canvas.drawLine(450, 460, 260, 1220, paint6);    //Gare Centre -- Planétarium A faire pivoter
        path2.offset(260, 1220);
        canvas.drawPath(path2, pointe6);

        canvas.drawLine(680, 750, 620, 930, paint7);     //Place d'Erlon -- Stade A faire pivoter
        path2.offset(360, -290);
        canvas.drawPath(path2, pointe7);

        canvas.drawLine(960, 610, 960, 760, paint8);     //Hôtel Ville -- Cathédrale A faire pivoter
        path2.offset(340, -170);
        canvas.drawPath(path2, pointe8);

        canvas.drawLine(1650, 1150, 1060, 570, paint9);  //UFR SEN -- Hôtel Ville A faire pivoter
        path2.offset(100, -190);
        canvas.drawPath(path2, pointe9);

        canvas.drawLine(980, 950, 1090, 1160, paint10);   //Cathédrale -- Basilique
        path1.offset(220, 660);
        canvas.drawPath(path1, pointe10);

        canvas.drawLine(1030, 870, 1560, 1210, paint11);  //Cathédrale -- UFR SEN
        path1.offset(470, 50);
        canvas.drawPath(path1, pointe11);

        canvas.drawLine(1040, 1250, 700, 990, paint12);  //Basilique -- Stade A faire pivoter
        path2.offset(-360, 420);
        canvas.drawPath(path2, pointe12);

        canvas.drawLine(350, 1300, 530, 1550, paint13);   //Planétarium -- Hôpital
        path1.offset(-1030, 340);
        canvas.drawPath(path1, pointe13);

        canvas.drawLine(900, 900, 670, 1510, paint14);    //Cathédrale -- Hôpital A faire pivoter
        path2.offset(-30, 520);
        canvas.drawPath(path2, pointe14);

        canvas.drawLine(1180, 1220, 1220, 1380, paint15); //Basilique -- Parc A faire pivoter
        path2.offset(550, -130);
        canvas.drawPath(path2, pointe15);

        canvas.drawLine(740, 1570, 1150, 1450, paint16);  //Hôpital -- Parc A faire pivoter
        path2.offset(-70, 70);
        canvas.drawPath(path2, pointe16);

        canvas.drawLine(1400, 1440, 1640, 1290, paint17); //Parc -- UFR SEN A faire pivoter
        path2.offset(485, -160);
        canvas.drawPath(path2, pointe17);
    }

    public void colorRed(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.RED);
                pointe1.setColor(Color.RED);
                break;
            case 2:
                paint2.setColor(Color.RED);
                pointe2.setColor(Color.RED);
                break;
            case 3:
                paint3.setColor(Color.RED);
                pointe3.setColor(Color.RED);
                break;
            case 4:
                paint4.setColor(Color.RED);
                pointe4.setColor(Color.RED);
                break;
            case 5:
                paint5.setColor(Color.RED);
                pointe5.setColor(Color.RED);
                break;
            case 6:
                paint6.setColor(Color.RED);
                pointe6.setColor(Color.RED);
                break;
            case 7:
                paint7.setColor(Color.RED);
                pointe7.setColor(Color.RED);
                break;
            case 8:
                paint8.setColor(Color.RED);
                pointe8.setColor(Color.RED);
                break;
            case 9:
                paint9.setColor(Color.RED);
                pointe9.setColor(Color.RED);
                break;
            case 10:
                paint10.setColor(Color.RED);
                pointe10.setColor(Color.RED);
                break;
            case 11:
                paint11.setColor(Color.RED);
                pointe11.setColor(Color.RED);
                break;
            case 12:
                paint12.setColor(Color.RED);
                pointe12.setColor(Color.RED);
                break;
            case 13:
                paint13.setColor(Color.RED);
                pointe13.setColor(Color.RED);
                break;
            case 14:
                paint14.setColor(Color.RED);
                pointe14.setColor(Color.RED);
                break;
            case 15:
                paint15.setColor(Color.RED);
                pointe15.setColor(Color.RED);
                break;
            case 16:
                paint16.setColor(Color.RED);
                pointe16.setColor(Color.RED);
                break;
            case 17:
                paint17.setColor(Color.RED);
                pointe17.setColor(Color.RED);
                break;
        }
        invalidate();
    }

    public void colorGreen(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.GREEN);
                pointe1.setColor(Color.GREEN);
                break;
            case 2:
                paint2.setColor(Color.GREEN);
                pointe2.setColor(Color.GREEN);
                break;
            case 3:
                paint3.setColor(Color.GREEN);
                pointe3.setColor(Color.GREEN);
                break;
            case 4:
                paint4.setColor(Color.GREEN);
                pointe4.setColor(Color.GREEN);
                break;
            case 5:
                paint5.setColor(Color.GREEN);
                pointe5.setColor(Color.GREEN);
                break;
            case 6:
                paint6.setColor(Color.GREEN);
                pointe6.setColor(Color.GREEN);
                break;
            case 7:
                paint7.setColor(Color.GREEN);
                pointe7.setColor(Color.GREEN);
                break;
            case 8:
                paint8.setColor(Color.GREEN);
                pointe8.setColor(Color.GREEN);
                break;
            case 9:
                paint9.setColor(Color.GREEN);
                pointe9.setColor(Color.GREEN);
                break;
            case 10:
                paint10.setColor(Color.GREEN);
                pointe10.setColor(Color.GREEN);
                break;
            case 11:
                paint11.setColor(Color.GREEN);
                pointe11.setColor(Color.GREEN);
                break;
            case 12:
                paint12.setColor(Color.GREEN);
                pointe12.setColor(Color.GREEN);
                break;
            case 13:
                paint13.setColor(Color.GREEN);
                pointe13.setColor(Color.GREEN);
                break;
            case 14:
                paint14.setColor(Color.GREEN);
                pointe14.setColor(Color.GREEN);
                break;
            case 15:
                paint15.setColor(Color.GREEN);
                pointe15.setColor(Color.GREEN);
                break;
            case 16:
                paint16.setColor(Color.GREEN);
                pointe16.setColor(Color.GREEN);
                break;
            case 17:
                paint17.setColor(Color.GREEN);
                pointe17.setColor(Color.GREEN);
                break;
        }
        invalidate();
    }

    public void colorBlack(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.BLACK);
                pointe1.setColor(Color.BLACK);
                break;
            case 2:
                paint2.setColor(Color.BLACK);
                pointe2.setColor(Color.BLACK);
                break;
            case 3:
                paint3.setColor(Color.BLACK);
                pointe3.setColor(Color.BLACK);
                break;
            case 4:
                paint4.setColor(Color.BLACK);
                pointe4.setColor(Color.BLACK);
                break;
            case 5:
                paint5.setColor(Color.BLACK);
                pointe5.setColor(Color.BLACK);
                break;
            case 6:
                paint6.setColor(Color.BLACK);
                pointe6.setColor(Color.BLACK);
                break;
            case 7:
                paint7.setColor(Color.BLACK);
                pointe7.setColor(Color.BLACK);
                break;
            case 8:
                paint8.setColor(Color.BLACK);
                pointe8.setColor(Color.BLACK);
                break;
            case 9:
                paint9.setColor(Color.BLACK);
                pointe9.setColor(Color.BLACK);
                break;
            case 10:
                paint10.setColor(Color.BLACK);
                pointe10.setColor(Color.BLACK);
                break;
            case 11:
                paint11.setColor(Color.BLACK);
                pointe11.setColor(Color.BLACK);
                break;
            case 12:
                paint12.setColor(Color.BLACK);
                pointe12.setColor(Color.BLACK);
                break;
            case 13:
                paint13.setColor(Color.BLACK);
                pointe13.setColor(Color.BLACK);
                break;
            case 14:
                paint14.setColor(Color.BLACK);
                pointe14.setColor(Color.BLACK);
                break;
            case 15:
                paint15.setColor(Color.BLACK);
                pointe15.setColor(Color.BLACK);
                break;
            case 16:
                paint16.setColor(Color.BLACK);
                pointe16.setColor(Color.BLACK);
                break;
            case 17:
                paint17.setColor(Color.BLACK);
                pointe17.setColor(Color.BLACK);
                break;
        }
        invalidate();
    }

    public void colorWhite(int id_arete){
        switch(id_arete){
            case 1:
                paint1.setColor(Color.WHITE);
                pointe1.setColor(Color.WHITE);
                break;
            case 2:
                paint2.setColor(Color.WHITE);
                pointe2.setColor(Color.WHITE);
                break;
            case 3:
                paint3.setColor(Color.WHITE);
                pointe3.setColor(Color.WHITE);
                break;
            case 4:
                paint4.setColor(Color.WHITE);
                pointe4.setColor(Color.WHITE);
                break;
            case 5:
                paint5.setColor(Color.WHITE);
                pointe5.setColor(Color.WHITE);
                break;
            case 6:
                paint6.setColor(Color.WHITE);
                pointe6.setColor(Color.WHITE);
                break;
            case 7:
                paint7.setColor(Color.WHITE);
                pointe7.setColor(Color.WHITE);
                break;
            case 8:
                paint8.setColor(Color.WHITE);
                pointe8.setColor(Color.WHITE);
                break;
            case 9:
                paint9.setColor(Color.WHITE);
                pointe9.setColor(Color.WHITE);
                break;
            case 10:
                paint10.setColor(Color.WHITE);
                pointe10.setColor(Color.WHITE);
                break;
            case 11:
                paint11.setColor(Color.WHITE);
                pointe11.setColor(Color.WHITE);
                break;
            case 12:
                paint12.setColor(Color.WHITE);
                pointe12.setColor(Color.WHITE);
                break;
            case 13:
                paint13.setColor(Color.WHITE);
                pointe13.setColor(Color.WHITE);
                break;
            case 14:
                paint14.setColor(Color.WHITE);
                pointe14.setColor(Color.WHITE);
                break;
            case 15:
                paint15.setColor(Color.WHITE);
                pointe15.setColor(Color.WHITE);
                break;
            case 16:
                paint16.setColor(Color.WHITE);
                pointe16.setColor(Color.WHITE);
                break;
            case 17:
                paint17.setColor(Color.WHITE);
                pointe17.setColor(Color.WHITE);
                break;
        }
        invalidate();
    }

    public void blackAll(){
        paint1.setColor(Color.BLACK);
        pointe1.setColor(Color.BLACK);
        paint2.setColor(Color.BLACK);
        pointe2.setColor(Color.BLACK);
        paint3.setColor(Color.BLACK);
        pointe3.setColor(Color.BLACK);
        paint4.setColor(Color.BLACK);
        pointe4.setColor(Color.BLACK);
        paint5.setColor(Color.BLACK);
        pointe5.setColor(Color.BLACK);
        paint6.setColor(Color.BLACK);
        pointe6.setColor(Color.BLACK);
        paint7.setColor(Color.BLACK);
        pointe7.setColor(Color.BLACK);
        paint8.setColor(Color.BLACK);
        pointe8.setColor(Color.BLACK);
        paint9.setColor(Color.BLACK);
        pointe9.setColor(Color.BLACK);
        paint10.setColor(Color.BLACK);
        pointe10.setColor(Color.BLACK);
        paint11.setColor(Color.BLACK);
        pointe11.setColor(Color.BLACK);
        paint12.setColor(Color.BLACK);
        pointe12.setColor(Color.BLACK);
        paint13.setColor(Color.BLACK);
        pointe13.setColor(Color.BLACK);
        paint14.setColor(Color.BLACK);
        pointe14.setColor(Color.BLACK);
        paint15.setColor(Color.BLACK);
        pointe15.setColor(Color.BLACK);
        paint16.setColor(Color.BLACK);
        pointe16.setColor(Color.BLACK);
        paint17.setColor(Color.BLACK);
        pointe17.setColor(Color.BLACK);
        invalidate();
    }

    public void whiteAll(){
        paint1.setColor(Color.WHITE);
        pointe1.setColor(Color.WHITE);
        paint2.setColor(Color.WHITE);
        pointe2.setColor(Color.WHITE);
        paint3.setColor(Color.WHITE);
        pointe3.setColor(Color.WHITE);
        paint4.setColor(Color.WHITE);
        pointe4.setColor(Color.WHITE);
        paint5.setColor(Color.WHITE);
        pointe5.setColor(Color.WHITE);
        paint6.setColor(Color.WHITE);
        pointe6.setColor(Color.WHITE);
        paint7.setColor(Color.WHITE);
        pointe7.setColor(Color.WHITE);
        paint8.setColor(Color.WHITE);
        pointe8.setColor(Color.WHITE);
        paint9.setColor(Color.WHITE);
        pointe9.setColor(Color.WHITE);
        paint10.setColor(Color.WHITE);
        pointe10.setColor(Color.WHITE);
        paint11.setColor(Color.WHITE);
        pointe11.setColor(Color.WHITE);
        paint12.setColor(Color.WHITE);
        pointe12.setColor(Color.WHITE);
        paint13.setColor(Color.WHITE);
        pointe13.setColor(Color.WHITE);
        paint14.setColor(Color.WHITE);
        pointe14.setColor(Color.WHITE);
        paint15.setColor(Color.WHITE);
        pointe15.setColor(Color.WHITE);
        paint16.setColor(Color.WHITE);
        pointe16.setColor(Color.WHITE);
        paint17.setColor(Color.WHITE);
        pointe17.setColor(Color.WHITE);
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