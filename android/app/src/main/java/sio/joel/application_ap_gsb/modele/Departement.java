package sio.joel.application_ap_gsb.modele;

import com.google.gson.annotations.SerializedName;

public class Departement {

    @SerializedName("DEP_NUM")
    private int numeroDepartement;

    @SerializedName("DEP_LIBELLE")
    private String libelleDepartement;

    public Departement(int num, String libelle)
    {
        this.libelleDepartement=libelle;
        this.numeroDepartement=num;
    }

    public String getLibelleDepartement() {
        return libelleDepartement;
    }

    public int getNumeroDepartement() {
        return numeroDepartement;
    }
    public void setNumeroDepartement(int numeroDepartement) {
        this.numeroDepartement = numeroDepartement;
    }

    public void setLibelleDepartement(String libelleDepartement) {
        this.libelleDepartement = libelleDepartement;
    }
}