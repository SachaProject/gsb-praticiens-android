package sio.joel.application_ap_gsb.utilitaire;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
public class ApiClient {



    private static Retrofit retrofit = null;

    public static Retrofit getClient() {

        retrofit = new Retrofit.Builder()
                // .baseUrl("https://jsonplaceholder.typicode.com/")
                .baseUrl("http://api.example.com/")
                //.baseUrl("http://10.0.2.2/")

                //.baseUrl("http://82.127.40.104:8024/")

                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit;
    }

}