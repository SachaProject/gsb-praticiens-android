package sio.joel.application_ap_gsb.controleur;

import androidx.appcompat.app.AppCompatActivity;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import java.util.ArrayList;

import sio.joel.application_ap_gsb.modele.Departement;
import sio.joel.application_ap_gsb.modele.DepartementDAOconnecte;
import sio.joel.application_ap_gsb.utilitaire.BdSQLiteOpenHelper;
import sio.joel.application_ap_gsb.R;
import sio.joel.application_ap_gsb.modele.Praticien;
import sio.joel.application_ap_gsb.modele.PraticienDAOconnecte;

public class CreationImportationActivity extends AppCompatActivity {

    //@Override
    //protected void onCreate(Bundle savedInstanceState) {
    //super.onCreate(savedInstanceState);
    //setContentView(R.layout.activity_creation_importation);
    //}
    BdSQLiteOpenHelper accesBD = new BdSQLiteOpenHelper(this, "BD", null, 1);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_creation_importation);
        final PraticienDAOconnecte PraticienAcces = new PraticienDAOconnecte() {
            @Override
            public void onTacheTerminee(final Praticien resultat) {
                // TODO Auto-generated method stub
            }
            @Override
            public void onTacheTerminee(String resultat) {
                // TODO Auto-generated method stub
            }
            @Override
            public void onTacheTerminee(ArrayList<Praticien> resultat) {
                Toast.makeText(getApplicationContext(),"réusite de la recuperation", Toast.LENGTH_SHORT).show();
                Log.d("log", "praticien ok= "+resultat);
                SQLiteDatabase bd = accesBD.getWritableDatabase();
                accesBD.initialisationPraticien(resultat,bd);
            }
            @Override
            public void onErreur(String message) {
                Toast.makeText(getApplicationContext(),"Erreur = echec de l'enregsitrement", Toast.LENGTH_SHORT).show();

                Log.d("log", "praticien erreur = "+message);
            }
        };
        PraticienAcces.getlesPraticiens();


        final DepartementDAOconnecte DepartementAcces = new DepartementDAOconnecte() {
            @Override
            public void onTacheTerminee(final Departement resultat) {
                // TODO Auto-generated method stub
            }
            @Override
            public void onTacheTerminee(String resultat) {
                // TODO Auto-generated method stub
            }
            @Override
            public void onTacheTerminee(ArrayList<Departement> resultat) {
                Toast.makeText(getApplicationContext(),"réusite de la recuperation", Toast.LENGTH_SHORT).show();
                Log.d("log", "departement ok= "+resultat);
                SQLiteDatabase bd = accesBD.getWritableDatabase();
                accesBD.initialisationDepartement(resultat,bd);
            }
            @Override
            public void onErreur(String message) {
                Toast.makeText(getApplicationContext(),"Erreur = echec de l'enregsitrement", Toast.LENGTH_SHORT).show();

                Log.d("log", "praticien erreur = "+message);
            }
        };
        DepartementAcces.getlesDepartement();


    }
}