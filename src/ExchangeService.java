

import com.google.gson.Gson;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ExchangeService {

    private static final String API_KEY = System.getenv("EXCHANGE_API_KEY");
    public double obtenerTasa(String origen, String destino) throws Exception {

        String urlStr = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + origen;
        URL url = new URL(urlStr);

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder respuesta = new StringBuilder();
        String inputLine;

        while ((inputLine = in.readLine()) != null) {
            respuesta.append(inputLine);
        }
        in.close();

        Gson gson = new Gson();
        ExchangeResponse data = gson.fromJson(respuesta.toString(), ExchangeResponse.class);

        return data.conversion_rates.get(destino);
    }
}
