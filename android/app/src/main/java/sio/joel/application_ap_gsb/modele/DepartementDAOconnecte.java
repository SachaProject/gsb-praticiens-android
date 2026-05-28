package sio.joel.application_ap_gsb.modele;

import android.util.Log;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import sio.joel.application_ap_gsb.utilitaire.ApiClient;
import sio.joel.application_ap_gsb.utilitaire.EventAsync;
import sio.joel.application_ap_gsb.utilitaire.InterfaceDepartement;

public abstract class DepartementDAOconnecte implements EventAsync<Departement> {
    private InterfaceDepartement apiDepartement;


    public DepartementDAOconnecte() {

        apiDepartement = ApiClient.getClient().create(InterfaceDepartement.class);

    }

    public void getlesDepartement() {
        Call<ArrayList<Departement>> callDepartement;
        callDepartement = apiDepartement.getlesdepartements();
        callDepartement.enqueue(new Callback<ArrayList<Departement>>() {
            @Override
            public void onResponse(Call<ArrayList<Departement>> call, Response<ArrayList<Departement>> response) {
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
            public void onFailure(Call<ArrayList<Departement>> call, Throwable t) {
                onErreur("erreur : " + t.getMessage());
                Log.d("log", "erreur : " + t.getMessage());

            }

        });
    }
}
