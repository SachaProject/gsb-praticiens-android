package sio.joel.application_ap_gsb.controleur;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import sio.joel.application_ap_gsb.R;
import sio.joel.application_ap_gsb.modele.Departement;
import sio.joel.application_ap_gsb.modele.DepartementDAOconnecte;
import sio.joel.application_ap_gsb.modele.Praticien;
import sio.joel.application_ap_gsb.utilitaire.InterfacePraticien;

public class consultationMedecin extends AppCompatActivity {

    private Departement departementSelectionne;
    private ListView listViewMedecins;
    private TextView txtMessageVide;

    private ArrayList<Praticien> lesMedecinsGlobal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultation_medecin);

        listViewMedecins = findViewById(R.id.listViewMedecins);
        txtMessageVide = findViewById(R.id.txtMessageVide);

        remplirSpinDepartements();
    }

    public void remplirSpinDepartements() {
        Log.d("log", "methode remplirSpinDepartements()");

        DepartementDAOconnecte departementAcces = new DepartementDAOconnecte() {
            @Override
            public void onTacheTerminee(ArrayList<Departement> resultat) {
                Log.d("log", "getlesDepartement : " + resultat.toString());

                final ArrayList<Departement> lesDepartements = resultat;

                Spinner spinDepartements = findViewById(R.id.spinDepartements);
                ArrayAdapter<String> spinDepartementsAdapter = new ArrayAdapter<>(
                        consultationMedecin.this, android.R.layout.simple_spinner_item
                );
                spinDepartementsAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                for (int i = 0; i < lesDepartements.size(); i++) {
                    spinDepartementsAdapter.add(lesDepartements.get(i).getNumeroDepartement() + " - " + lesDepartements.get(i).getLibelleDepartement());
                }
                spinDepartements.setAdapter(spinDepartementsAdapter);

                spinDepartements.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View vue, int position, long id) {
                        Log.d("log", position + " " + lesDepartements.get(position));
                        departementSelectionne = lesDepartements.get(position);
                        chargerMedecinsParDepartement(departementSelectionne.getLibelleDepartement());
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });
            }

            @Override
            public void onTacheTerminee(String resultat) {
            }

            @Override
            public void onTacheTerminee(Departement resultat) {
            }

            @Override
            public void onErreur(String message) {
                Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
            }
        };

        departementAcces.getlesDepartement();
    }

    private void chargerMedecinsParDepartement(String libelleDepartement) {
        Log.d("log", "Chargement des médecins pour : " + libelleDepartement);

        txtMessageVide.setVisibility(View.GONE);
        listViewMedecins.setVisibility(View.GONE);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://api.example.com")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        InterfacePraticien interfacePraticien = retrofit.create(InterfacePraticien.class);
        Call<ArrayList<Praticien>> appel = interfacePraticien.getlesPraticiensParDepartement(libelleDepartement);

        appel.enqueue(new Callback<ArrayList<Praticien>>() {
            @Override
            public void onResponse(Call<ArrayList<Praticien>> call, Response<ArrayList<Praticien>> response) {

                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    lesMedecinsGlobal = response.body();
                    Log.d("log", "Médecins reçus : " + lesMedecinsGlobal.size());

                    ArrayList<String> listeMedecinsAffichage = new ArrayList<>();
                    for (Praticien p : lesMedecinsGlobal) {
                        String ligne = p.getNom() + " " + p.getPrenom() + " - " + p.getVille();
                        listeMedecinsAffichage.add(ligne);
                    }

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(consultationMedecin.this, android.R.layout.simple_list_item_1, listeMedecinsAffichage);
                    listViewMedecins.setAdapter(adapter);

                    // Listener pour le clic sur un médecin
                    listViewMedecins.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View vue, int position, long id) {
                            Praticien medecinChoisi = lesMedecinsGlobal.get(position);

                            Intent intent = new Intent(consultationMedecin.this, DetailPraticienActivity.class);
                            intent.putExtra("nom", medecinChoisi.getNom());
                            intent.putExtra("prenom", medecinChoisi.getPrenom());
                            intent.putExtra("numeroPraticien", medecinChoisi.getNumeroPraticien());
                            intent.putExtra("adresse", medecinChoisi.getAdresse());
                            intent.putExtra("ville", medecinChoisi.getVille());
                            intent.putExtra("codePostal", medecinChoisi.getCodePostal());
                            intent.putExtra("typeCode", medecinChoisi.getTypeCode());
                            intent.putExtra("numeroDepartement", medecinChoisi.getNumeroDepartement());
                            intent.putExtra("coefPrq", medecinChoisi.getCoefficientNotoriete());
                            startActivity(intent);
                        }
                    });

                    listViewMedecins.setVisibility(View.VISIBLE);
                    txtMessageVide.setVisibility(View.GONE);

                } else {
                    Log.d("log", "Aucun médecin trouvé pour ce département");
                    listViewMedecins.setVisibility(View.GONE);
                    txtMessageVide.setText("Aucun praticien dans ce département");
                    txtMessageVide.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<ArrayList<Praticien>> call, Throwable erreur) {
                Log.e("log", "Erreur : " + erreur.getMessage());

                listViewMedecins.setVisibility(View.GONE);
                txtMessageVide.setText("Erreur de connexion");
                txtMessageVide.setVisibility(View.VISIBLE);

                Toast.makeText(consultationMedecin.this, "Erreur : " + erreur.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}