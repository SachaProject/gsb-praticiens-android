package sio.joel.application_ap_gsb.controleur;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import sio.joel.application_ap_gsb.R;

public class DetailPraticienActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_praticien);

        // Récupérer les données
        String nom = getIntent().getStringExtra("nom");
        String prenom = getIntent().getStringExtra("prenom");
        int numeroPraticien = getIntent().getIntExtra("numeroPraticien",0);
        String adresse = getIntent().getStringExtra("adresse");
        String ville = getIntent().getStringExtra("ville");
        int codePostal = getIntent().getIntExtra("codePostal",0);
        String typeCode = getIntent().getStringExtra("typeCode");
        int numeroDepartement = getIntent().getIntExtra("numeroDepartement",0);
        double coefPrq = getIntent().getDoubleExtra("coefPrq",0.0);

        // Afficher les informations
        TextView afficherInfoPra = findViewById(R.id.afficherInfo);

        if (nom == null) nom = "";
        if (prenom == null) prenom = "";

        String info = "Information sur le Praticien " + nom + " " + prenom + "\n\n" +
                "Numéro Praticien: " + numeroPraticien + "\n" +
                "Adresse: " + adresse + "\n" +
                "Ville: " + ville + "\n" +
                "Code postal: " + codePostal + "\n" +
                "Type code: " + typeCode + "\n" +
                "Numéro Département: " + numeroDepartement + "\n" +
                "Coefficient notoriété : " + coefPrq;

        afficherInfoPra.setText(info);
    }
}