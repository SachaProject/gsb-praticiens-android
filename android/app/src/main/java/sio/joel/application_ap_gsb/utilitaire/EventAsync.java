package sio.joel.application_ap_gsb.utilitaire;

import java.util.ArrayList;

public interface EventAsync<T> {
    public void onTacheTerminee(String resultat);
    public void onTacheTerminee(ArrayList<T> resultat);
    public void onTacheTerminee(T resultat);
    public void onErreur(String message);

}
