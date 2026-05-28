
package sio.joel.application_ap_gsb.modele;

import com.google.gson.annotations.SerializedName;

public class Praticien {

    @SerializedName("PRA_NUM")
    private int numeroPraticien;

    @SerializedName("PRA_NOM")
    private String nom;

    @SerializedName("PRA_PRENOM")
    private String prenom;

    @SerializedName("PRA_ADRESSE")
    private String adresse;

    @SerializedName("PRA_VILLE")
    private String ville;

    @SerializedName("PRA_CP")
    private int codePostal;

    @SerializedName("TYP_CODE")
    private String typeCode;

    @SerializedName("DEP_NUM")
    private int numeroDepartement;

    @SerializedName("PRA_COEFNOTORIETE")
    private double coefficientNotoriete;

    // Constructeur
    public Praticien(int numeroPraticien,
                     String nom,
                     String prenom,
                     String adresse,
                     String ville,
                     int codePostal,
                     String typeCode,
                     int numeroDepartement,
                     double coefficientNotoriete)
    {
        this.numeroPraticien = numeroPraticien;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.ville = ville;
        this.codePostal = codePostal;
        this.typeCode = typeCode;
        this.numeroDepartement = numeroDepartement;
        this.coefficientNotoriete = coefficientNotoriete;
    }
    // Getters
    public int getNumeroPraticien() { return numeroPraticien;}
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public String getAdresse() {
        return adresse;
    }
    public String getVille() {
        return ville;
    }
    public int getCodePostal() {
        return codePostal;
    }
    public String getTypeCode() {
        return typeCode;
    }
    public int getNumeroDepartement() {
        return numeroDepartement;
    }
    public double getCoefficientNotoriete() {
        return coefficientNotoriete;
    }
    @Override
    public String toString() {
        return nom + " " + prenom;
    }


    //setters
    public void setNumeroPraticien(int numeroPraticien) {
        this.numeroPraticien = numeroPraticien;
    }
}