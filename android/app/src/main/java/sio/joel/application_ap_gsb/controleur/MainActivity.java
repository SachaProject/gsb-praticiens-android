package sio.joel.application_ap_gsb.controleur;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;


import sio.joel.application_ap_gsb.R;

public class MainActivity extends AppCompatActivity {

    private Button creation_import_button;
    private Button Consultation_button;
    private Button consultationConnecte_button;

    private Button Mise_A_Jour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Consultation_button = (Button) findViewById(R.id.Consultation_button);
        creation_import_button = (Button) findViewById(R.id.creation_import_button);
        consultationConnecte_button = (Button) findViewById(R.id.consultationConnecte_button);

        Mise_A_Jour = (Button) findViewById(R.id.Mise_A_Jour);
        gestion_evènements();
    }

    private void gestion_evènements () {

        Consultation_button.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "clic !", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(getBaseContext(), Consult_mode_deconecter.class);
                startActivity(intent);
            }

        });

        creation_import_button.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "clic !", Toast.LENGTH_LONG).show();

                Intent intent = new Intent(getBaseContext(), CreationImportationActivity.class);

                startActivity(intent);
            }

        });

        consultationConnecte_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "clic !", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(getBaseContext(), consultationMedecin.class);
                startActivity(intent);
            }

        });

        Mise_A_Jour.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getBaseContext(), SelectionPraticien.class);
                startActivity(intent);


            }

        });
    }

}


