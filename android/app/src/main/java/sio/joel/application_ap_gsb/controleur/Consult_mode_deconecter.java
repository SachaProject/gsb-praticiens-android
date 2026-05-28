package sio.joel.application_ap_gsb.controleur;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import sio.joel.application_ap_gsb.R;
import sio.joel.application_ap_gsb.modele.Praticien;
import sio.joel.application_ap_gsb.modele.PraticienDAOconnecte;

public class Consult_mode_deconecter extends AppCompatActivity {

    private Spinner spinner;
    private ListView listViewPraticiens;
    private List<Praticien> listeTousPraticiens;
    private PraticienAdapter praticienAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consult_mode_deconecter);

        spinner = findViewById(R.id.spinner);
        listViewPraticiens = findViewById(R.id.listViewPraticiens);

        // Appel au DAO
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
                Toast.makeText(Consult_mode_deconecter.this, "Réussite de la récupération", Toast.LENGTH_SHORT).show();
                Log.d("log", "praticien ok Consult_mode_deco= " + resultat);

                listeTousPraticiens = resultat;

                //spinner departements
                List<String> departements = getDepartementsUniques(resultat);
                departements.add(0, "Tous les départements");

                ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                        Consult_mode_deconecter.this,
                        android.R.layout.simple_spinner_item,
                        departements
                );
                spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(spinnerAdapter);

                praticienAdapter = new PraticienAdapter(Consult_mode_deconecter.this, resultat);
                listViewPraticiens.setAdapter(praticienAdapter);

                spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        String selectedDept = departements.get(position);
                        filtrerParDepartement(selectedDept);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

                listViewPraticiens.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        Praticien praticienSelectionne = (Praticien) praticienAdapter.getItem(position);
                        afficherDetailsPraticien(praticienSelectionne);
                    }
                });
            }

            @Override
            public void onErreur(String message) {
                Toast.makeText(Consult_mode_deconecter.this, "Erreur : " + message, Toast.LENGTH_SHORT).show();
                Log.d("log", "praticien erreur = " + message);
            }
        };

        PraticienAcces.getlesPraticiens();
    }


    private List<String> getDepartementsUniques(List<Praticien> praticiens) {
        List<String> departements = new ArrayList<>();
        for (Praticien p : praticiens) {
            String numDep = String.valueOf(p.getNumeroDepartement());
            if (!departements.contains(numDep)) {
                departements.add(numDep);
            }
        }
        Collections.sort(departements);
        return departements;
    }

    private void filtrerParDepartement(String departement) {
        if (listeTousPraticiens == null) return;

        if (departement.equals("Tous les départements")) {
            praticienAdapter = new PraticienAdapter(this, listeTousPraticiens);
        } else {
            List<Praticien> praticiensFiltres = new ArrayList<>();
            for (Praticien p : listeTousPraticiens) {
                if (String.valueOf(p.getNumeroDepartement()).equals(departement)) {
                    praticiensFiltres.add(p);
                }
            }
            praticienAdapter = new PraticienAdapter(this, praticiensFiltres);
        }
        listViewPraticiens.setAdapter(praticienAdapter);
    }

    private void afficherDetailsPraticien(Praticien unPraticien) {
        Intent intent = new Intent(this, DetailPraticienActivity.class);
        intent.putExtra("numeroPraticien", unPraticien.getNumeroPraticien());
        intent.putExtra("nom", unPraticien.getNom());
        intent.putExtra("prenom", unPraticien.getPrenom());
        intent.putExtra("adresse", unPraticien.getAdresse());
        intent.putExtra("ville", unPraticien.getVille());
        intent.putExtra("codePostal", unPraticien.getCodePostal());
        intent.putExtra("typeCode", unPraticien.getTypeCode());
        intent.putExtra("numeroDepartement", unPraticien.getNumeroDepartement());
        intent.putExtra("coefPrq", unPraticien.getCoefficientNotoriete());
        startActivity(intent);
    }
}