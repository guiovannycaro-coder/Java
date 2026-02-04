/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.prueba.tecnica.aplicacion;

import com.google.gson.Gson;
import com.prueba.tecnica.pojo.Datos;
import com.prueba.tecnica.pojo.Results;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONObject;

/**
 *
 * @author Lenovo
 */
public class ConsumirApi {
    
    public List<Datos> ListadoDatos(){
      ArrayList<Datos> datos = new ArrayList<>();
        Results s = new Results("3","uno"); 
        Results s1 =new Results("2","dos"); 
        Results s2 = new Results("2","tres"); 
        
            datos.add(new Datos("1", "Marfil","uno", (List<Results>) s));
            datos.add(new Datos("2", "Grillo","dos", (List<Results>) s1));
            datos.add(new Datos("3", "Lago","tres", (List<Results>) s2));
            
        //TODO write your implementation code here:
        return datos;
    
    }
    
   	public List<Datos> ConsumirApi() throws IOException {
		ArrayList<Datos> datos = new ArrayList<>();
		try {
			URL url = new URL("https://pokeapi.co/api/v2/pokemon");
			HttpURLConnection cx = (HttpURLConnection) url.openConnection();
			cx.setRequestMethod("GET");
			cx.connect();

			int responseCode = cx.getResponseCode();
			if (responseCode != 200) {
				throw new RuntimeException("Se ha generado un error " + responseCode);

			} else {
				StringBuilder infoString = new StringBuilder();
				Scanner s = new Scanner(url.openStream());
				while (s.hasNext()) {
					infoString.append(s.nextLine());
				}
				s.close();

				String json = infoString.toString();
				datos.add(convertirObjeto(json));

			}

		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return datos;
	}

	public Datos convertirObjeto(String json1) {

		System.out.println(json1);

		// Obtain Array
		JSONObject jsonObject = new JSONObject(json1);
		System.out.println("OBJECT : " + jsonObject.toString());

		Gson gson = new Gson();
		Datos order = gson.fromJson(json1, Datos.class);
		System.out.println("se imprime next " + order.getCount());
		System.out.println("se imprime next " + order.getNext());
		System.out.println("se imprime next " + order.getPrevious());
		System.out.println("se imprime liustado " + order.results.toString());

		return order;

	}
        
        public static void main(String[] args) {
        ConsumirApi cons = new ConsumirApi();
        
        try {
            cons.ConsumirApi();
        } catch (IOException ex) {
            Logger.getLogger(ConsumirApi.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
        
}
