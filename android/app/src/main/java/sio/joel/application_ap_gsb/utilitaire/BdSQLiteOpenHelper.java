package sio.joel.application_ap_gsb.utilitaire;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;

import sio.joel.application_ap_gsb.modele.Departement;
import sio.joel.application_ap_gsb.modele.Praticien;

public class BdSQLiteOpenHelper extends SQLiteOpenHelper{
    private String requeteP="CREATE TABLE `PRATICIEN` (\n" +
            "  `PRA_NUM` int(11) NOT NULL," +
            "  `PRA_NOM` varchar(255) NOT NULL," +
            "  `PRA_PRENOM` varchar(255) NOT NULL," +
            "  `PRA_ADRESSE` varchar(255) NOT NULL," +
            "  `PRA_CP` mediumint(9) NOT NULL," +
            "  `PRA_VILLE` varchar(255) NOT NULL," +
            "  `PRA_COEFNOTORIETE` decimal(5,2) DEFAULT NULL," +
            "  `TYP_CODE` varchar(255) NOT NULL," +
            "  `DEP_NUM` int(11) NOT NULL" +
            ");";

    private String requeteD="CREATE TABLE `DEPARTEMENT` (\n" +
            "  `DEP_NUM` int(11) NOT NULL," +
            "  `DEP_LIBELLE` varchar(50) NOT NULL" +
            ");";




    public BdSQLiteOpenHelper(Context context, String name, CursorFactory factory, int version) {
        super(context, name, factory, version);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // TODO Auto-generated method stub
        db.execSQL(requeteP);
        db.execSQL(requeteD);


        /*
        db.execSQL("\n" +
                "INSERT INTO `PRATICIEN` (`PRA_NUM`, `PRA_NOM`, `PRA_PRENOM`, `PRA_ADRESSE`, `PRA_CP`, `PRA_VILLE`, `PRA_COEFNOTORIETE`, `TYP_CODE`, `DEP_NUM`) VALUES\n" +
                "(1, 'Notini', 'Alain', '114 r Authie', 85000, 'LA ROCHE SUR YON', '290.03', 'MH', 85),\n" +
                "(2, 'Gosselin', 'Albert', '13 r Devon', 41000, 'BLOIS', '307.49', 'MV', 41),\n" +
                "(3, 'Delahaye', 'André', '36 av 6 Juin', 25000, 'BESANCON', '185.79', 'PS', 25),\n" +
                "(4, 'Leroux', 'André', '47 av Robert Schuman', 60000, 'BEAUVAIS', '172.04', 'PH', 60),\n" +
                "(5, 'Desmoulins', 'Anne', '31 r St Jean', 30000, 'NIMES', '94.75', 'PO', 30),\n" +
                "(6, 'Mouel', 'Anne', '27 r Auvergne', 80000, 'AMIENS', '45.20', 'MH', 80),\n" +
                "(7, 'Desgranges-Lentz', 'Antoine', '1 r Albert de Mun', 29000, 'MORLAIX', '20.07', 'MV', 29),\n" +
                "(8, 'Marcouiller', 'Arnaud', '31 r St Jean', 68000, 'MULHOUSE', '396.52', 'PS', 68),\n" +
                "(9, 'Dupuy', 'Benoit', '9 r Demolombe', 34000, 'MONTPELLIER', '395.66', 'PH', 34),\n" +
                "(10, 'Lerat', 'Bernard', '31 r St Jean', 59000, 'LILLE', '257.79', 'PO', 59),\n" +
                "(11, 'Marçais-Lefebvre', 'Bertrand', '86Bis r Basse', 67000, 'STRASBOURG', '450.96', 'MH', 67),\n" +
                "(12, 'Boscher', 'Bruno', '94 r Falaise', 10000, 'TROYES', '356.14', 'MV', 10),\n" +
                "(13, 'Morel', 'Catherine', '21 r Chateaubriand', 75000, 'PARIS', '379.57', 'PS', 75),\n" +
                "(14, 'Guivarch', 'Chantal', '4 av Gén Laperrine', 45000, 'ORLEANS', '114.56', 'PH', 45),\n" +
                "(15, 'Bessin-Grosdoit', 'Christophe', '92 r Falaise', 6000, 'NICE', '222.06', 'PO', 6),\n" +
                "(16, 'Rossa', 'Claire', '14 av Thiès', 6000, 'NICE', '529.78', 'MH', 6)");

         */
    }

    public void  initialisationPraticien(ArrayList<Praticien>  lesPraticien, SQLiteDatabase db){
        String insertPraticient = "";
        int nbprat=0;
        for (Praticien unpraticient:
                lesPraticien) {
            nbprat+=1;
            insertPraticient += "(";
            insertPraticient += Integer.toString(unpraticient.getNumeroPraticien())+",";
            insertPraticient += unpraticient.getNom()+",";
            insertPraticient += unpraticient.getPrenom()+",";
            insertPraticient += unpraticient.getAdresse()+",";
            insertPraticient += Integer.toString(unpraticient.getCodePostal())+",";
            insertPraticient += unpraticient.getVille()+",";
            insertPraticient += unpraticient.getCoefficientNotoriete()+",";
            insertPraticient += unpraticient.getTypeCode()+",";
            insertPraticient += Integer.toString(unpraticient.getNumeroDepartement())+",";
            if (lesPraticien.size()>nbprat){
                insertPraticient += ",/n";
            }else{
                insertPraticient += ")";
            }

        }
        db.execSQL("\n" +
                "INSERT INTO `PRATICIEN` (`PRA_NUM`, `PRA_NOM`, `PRA_PRENOM`, `PRA_ADRESSE`, `PRA_CP`, `PRA_VILLE`, `PRA_COEFNOTORIETE`, `TYP_CODE`, `DEP_NUM`) VALUES\n" +
                insertPraticient);
        Log.d("log", "praticien insert= "+insertPraticient);
    }

    public void  initialisationDepartement(ArrayList<Departement>  lesDepartement, SQLiteDatabase db){
        String insertDepartement = "";
        int nbdep=0;
        for (Departement unDepartement:
                lesDepartement) {
            nbdep+=1;
            insertDepartement += "(";
            insertDepartement += Integer.toString(unDepartement.getNumeroDepartement())+",";
            insertDepartement += unDepartement.getLibelleDepartement()+",";
            if (lesDepartement.size()>nbdep){
                insertDepartement += ",/n";
            }else{
                insertDepartement += ")";
            }

        }
        db.execSQL("\n" +
                "INSERT INTO `DEPARTEMENT` (`DEP_NUM`, `DEP_LIBELLE`) VALUES\n" +
                insertDepartement);
        Log.d("log", "Departement insert= "+insertDepartement);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // TODO Auto-generated method stub

    }
}
