package sio.joel.application_ap_gsb.utilitaire;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.http.POST;
import sio.joel.application_ap_gsb.modele.Departement;
import sio.joel.application_ap_gsb.modele.Praticien;

public interface InterfaceDepartement {
    @POST("/api/php/lesdepartements.php")
    Call<ArrayList<Departement>> getlesdepartements();
    /*
    @FormUrlEncoded
    @POST("/api/php/lesmedecins_par_nom_POST.php")
    Call<ArrayList<Praticien>> getlesPraticiensparNom(@Field("nomp") String nomp);
     */
}
