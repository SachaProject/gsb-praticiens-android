package sio.joel.application_ap_gsb.controleur;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import sio.joel.application_ap_gsb.R;

public class SelectionPraticien extends AppCompatActivity {

    ListView listviewEntete, listviewPraticien;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection_praticien);
        initialisations();
        listviewPraticien.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //HashMap<String, String> lePraticien = (HashMap<String, String>) parent.getItemAtPosition(position);
                //long idChoisie = (long) Integer.parseInt(lePraticien.get("id"));
                Intent intent = new Intent(getBaseContext(), MiseAJour.class);
                intent.putExtra("id_praticien", id);
                startActivity(intent);

            }
        });
    }

    private void initialisations(){
        listviewEntete = (ListView) findViewById(R.id.listviewEntete);
        listviewPraticien = (ListView) findViewById(R.id.listviewPraticien);
        remplirListViewEntete();
        remplirListViewPraticien();
    }
    private void remplirListViewEntete() {
        HashMap<String, String> map_entete;

        map_entete = new HashMap<String, String>();
        map_entete.put("id", "Identifant");
        map_entete.put("nom", "Nom");


        ArrayList<HashMap<String, String>> maliste_entete;

        maliste_entete = new ArrayList<HashMap<String, String>>();
        maliste_entete.add(map_entete);

        ListAdapter adapter_entete;
        try {

            adapter_entete = new SimpleAdapter(this, maliste_entete, R.layout.colonnes, new String[] { "id", "nom"}, new int[] {
                    R.id.id, R.id.nom });
            listviewEntete.setAdapter(adapter_entete);
        } catch (Exception e) {
        }
    }
    private void remplirListViewPraticien() {
        ArrayList<ArrayList<Object>> praticiens = new ArrayList<>();

        praticiens.add(new ArrayList<>(Arrays.asList(1, "Durant")));
        praticiens.add(new ArrayList<>(Arrays.asList(2, "Moreau")));
        praticiens.add(new ArrayList<>(Arrays.asList(3, "Lefèvre")));
        praticiens.add(new ArrayList<>(Arrays.asList(4, "Bernard")));

        ArrayList<HashMap<String, String>> maliste_praticien;

        maliste_praticien = new ArrayList<HashMap<String, String>>();

        for (ArrayList<Object> praticien : praticiens) {

            HashMap<String, String> map_praticien = new HashMap<>();

            map_praticien.put("id", praticien.get(0).toString());
            map_praticien.put("nom", praticien.get(1).toString());

            maliste_praticien.add(map_praticien);
        }



        ListAdapter adapter_concurrent;
        try {

            adapter_concurrent = new SimpleAdapter(this, maliste_praticien, R.layout.colonnes, new String[] { "id", "nom" }, new int[] {
                    R.id.id, R.id.nom });
            listviewPraticien.setAdapter(adapter_concurrent);
        } catch (Exception e) {
        }
    }

}