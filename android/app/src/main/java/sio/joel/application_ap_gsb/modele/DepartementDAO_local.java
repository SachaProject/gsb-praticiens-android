package sio.joel.application_ap_gsb.modele;

import android.content.Context;
import android.database.Cursor;

import java.util.ArrayList;

import sio.joel.application_ap_gsb.utilitaire.BdSQLiteOpenHelper;

public class DepartementDAO_local {
    private static String base = "BDDepartement";
    private static int version = 1;
    private BdSQLiteOpenHelper accesBD;

    public DepartementDAO_local(Context ct) {
        accesBD = new BdSQLiteOpenHelper(ct, base, null, version);
    }
    public ArrayList<Departement> getDepartements () {
        Cursor curseur;
        String req = "select * from DEPARTEMENT";
        curseur = accesBD.getReadableDatabase().rawQuery(req, null);
        return cursorToDepartementArrayList(curseur);
    }

    private ArrayList<Departement> cursorToDepartementArrayList(Cursor curseur) {
        ArrayList<Departement> listeDepartement = new ArrayList<Departement>();
        Integer num;
        String libelle;

        curseur.moveToFirst();
        while (!curseur.isAfterLast()) {
            num = curseur.getInt(0);
            libelle = curseur.getString(1);
            listeDepartement.add(new Departement(num, libelle));
            curseur.moveToNext();
        }

        return listeDepartement;
    }
}
