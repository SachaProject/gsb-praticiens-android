package sio.joel.application_ap_gsb.utilitaire;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import sio.joel.application_ap_gsb.modele.Praticien;

public interface InterfacePraticien {
    @POST("/api/php/getlesmedecins.php")
    Call<ArrayList<Praticien>> getlesPraticiens();

    @GET("/api/php/lesmedecins_par_depart.php")
    Call<ArrayList<Praticien>> getlesPraticiensParDepartement(@Query("libelledepartement") String libelleDepartement);

    /*
    @FormUrlEncoded
    @POST("/api/php/lesmedecins_par_nom_POST.php")
    Call<ArrayList<Praticien>> getlesPraticiensparNom(@Field("nomp") String nomp);
     */
}
