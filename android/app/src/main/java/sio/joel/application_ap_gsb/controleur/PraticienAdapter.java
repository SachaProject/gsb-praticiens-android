package sio.joel.application_ap_gsb.controleur;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

import sio.joel.application_ap_gsb.R;
import sio.joel.application_ap_gsb.modele.Praticien;

public class PraticienAdapter extends ArrayAdapter<Praticien> {

    private Context context;
    private List<Praticien> praticiens;

    public PraticienAdapter(Context context, List<Praticien> praticiens) {
        super(context, R.layout.list_item_praticien, praticiens);
        this.context = context;
        this.praticiens = praticiens;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.list_item_praticien, parent, false);
        }

        TextView textNomPrenom = convertView.findViewById(R.id.textNomPrenom);

        Praticien praticien = praticiens.get(position);

        textNomPrenom.setText(praticien.getNom() + " " + praticien.getPrenom());

        return convertView;
    }
}