package sio.joel.application_ap_gsb.controleur;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import sio.joel.application_ap_gsb.R;

public class MiseAJour extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mise_ajour);
        long idPraticien = getIntent().getLongExtra("id_praticien", -1);
    }
}