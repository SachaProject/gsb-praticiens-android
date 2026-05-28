package sio.joel.application_ap_gsb.modele;

import android.content.Context;
import android.database.Cursor;

import java.util.ArrayList;

import sio.joel.application_ap_gsb.utilitaire.BdSQLiteOpenHelper;

public class PraticienDAO_local {
    private static String base = "BDPraticien";
    private static int version = 1;
    private BdSQLiteOpenHelper accesBD;

    public PraticienDAO_local(Context ct) {
        accesBD = new BdSQLiteOpenHelper(ct, base, null, version);
    }

    public ArrayList<Praticien> getPraticiens () {
        Cursor curseur;
        String req = "select * from praticien";
        curseur = accesBD.getReadableDatabase().rawQuery(req, null);
        return cursorToViticulteurArrayList(curseur);
    }

    public Praticien getViticulteur(long idV) {
        Praticien leViticulteur = null;
        Cursor curseur;
        curseur = accesBD.getReadableDatabase().rawQuery("select * from viticulteur where idV=" + idV + ";", null);
        if (curseur.getCount() > 0) {
            curseur.moveToFirst();
            //leViticulteur = new Praticien(idV, curseur.getString(1), curseur.getInt(2));
        }
        return leViticulteur;
    }

    private ArrayList<Praticien> cursorToViticulteurArrayList(Cursor curseur) {
        ArrayList<Praticien> listeViticulteur = new ArrayList<Praticien>();
        Integer num;
        String nom;
        String prenom;
        String adresse;
        Integer cp;
        String ville;
        Float coefnotoriete;
        String type_code;
        Integer dep_num;

        curseur.moveToFirst();
        while (!curseur.isAfterLast()) {
            num = curseur.getInt(0);
            nom = curseur.getString(1);
            prenom = curseur.getString(2);
            adresse = curseur.getString(3);
            cp = curseur.getInt(4);
            ville = curseur.getString(5);
            coefnotoriete = curseur.getFloat(6);
            type_code = curseur.getString(7);
            dep_num = curseur.getInt(8);
            listeViticulteur.add(new Praticien(num, nom, prenom, adresse, ville, cp, type_code, dep_num, coefnotoriete));
            curseur.moveToNext();
        }

        return listeViticulteur;
    }

}