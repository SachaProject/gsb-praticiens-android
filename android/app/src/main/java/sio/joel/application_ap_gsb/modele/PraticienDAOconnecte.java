package sio.joel.application_ap_gsb.modele;

import android.util.Log;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import sio.joel.application_ap_gsb.utilitaire.ApiClient;
import sio.joel.application_ap_gsb.utilitaire.EventAsync;
import sio.joel.application_ap_gsb.utilitaire.InterfacePraticien;

public abstract class PraticienDAOconnecte implements EventAsync<Praticien> {
    private InterfacePraticien apiPraticien;


    public PraticienDAOconnecte() {

        apiPraticien = ApiClient.getClient().create(InterfacePraticien.class);

    }

    public void getlesPraticiens() {
        Call<ArrayList<Praticien>> callPraticien;
        callPraticien = apiPraticien.getlesPraticiens();
        callPraticien.enqueue(new Callback<ArrayList<Praticien>>() {
            @Override
            public void onResponse(Call<ArrayList<Praticien>> call, Response<ArrayList<Praticien>> response) {
                //String displayResponse = "";
                if (response.isSuccessful()) {
                    onTacheTerminee(response.body());


                } else {
                    int responseString = response.code();
                    onErreur("erreur : " + responseString);
                    Log.d("log", "erreur : " + responseString);

                }

            }

            @Override
            public void onFailure(Call<ArrayList<Praticien>> call, Throwable t) {
                onErreur("erreur : " + t.getMessage());
                Log.d("log", "erreur : " + t.getMessage());

            }

        });
    }
}
