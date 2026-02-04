/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.config.pojoaux;

import https.pagosinteligentes.PaymentInfo;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;


/**
 *
 * @author guiovanny
 */
public class pruebapagos {

    private static String generateToken() {
        https.pagosinteligentes.PaymentInfo paymentInfo = null;
        https.pagosinteligentes.MainWebServicesV2 service = new https.pagosinteligentes.MainWebServicesV2();
        https.pagosinteligentes.MainWebServicesV2Soap port = service.getMainWebServicesV2Soap();
        PaymentInfo pay = new PaymentInfo();
        pay.setAcID(26);
        pay.setReference1("79848026");
        pay.setReference2("333");
        pay.setReference3("231");
        pay.setAmount(50000);
        pay.setDescription("rueba RECAUDO INPEC");
        pay.setTax(0);
        pay.setBDev(0);
        pay.setMerchantOption1("1001");
        pay.setMerchantOption2("3157371236");
        pay.setMerchantOption3("http://dev.pagosinteligentes.com/Response/ConfirmTransaccion.aspx");

        pay.setFirstName("juan");
        pay.setLastName("paramo");
        pay.setMobile("3124567890");
        pay.setPhone("32254567890");
        pay.setEmail("g@g.com");
        pay.setRegion("colombia");
        pay.setCity("bogotá");
        pay.setAddress("cr 12 No 33 - 321");
        pay.setCountry("co");
        pay.setReturnURL("http://dev.pagosinteligentes.com/Response/ConfirmTransaccion.aspx");
        pay.setIdNumber("79848026");
        pay.setIdType("cc");
        pay.setEnableCard(true);
        pay.setEnableCash(true);
        pay.setEnablePSE(false);
        pay.setSourceId("1");
        pay.setCurrency("cop");
        pay.setAccountPassword("1234");
        pay.setLanguage("es");
         System.out.println("rta pagos " + port.generateToken(pay));
        return port.generateToken(pay);
    }


   private String getConnectionStatus () {
        String conStatus = null;
        try {
            URL u = new URL("https://ecommerce.pagosinteligentes.com/webservices/mainwebservicesV2.asmx");
            HttpsURLConnection huc = (HttpsURLConnection) u.openConnection();
            huc.connect();
            conStatus = "Online";
        } catch (Exception e) {
            conStatus = "Offline";
        }       
        System.out.println("conexion " + conStatus );
        return conStatus;
    }

          

    public static void main(String[] args) {
        
   pruebapagos a = new pruebapagos();
   
  // a.generateToken();
   a. getConnectionStatus();

   
       }

//    private static String generateToken() {
//        https.pagosinteligentes.PaymentInfo paymentInfo;
//        https.pagosinteligentes.MainWebServicesV2 service = new https.pagosinteligentes.MainWebServicesV2();
//        https.pagosinteligentes.MainWebServicesV2Soap port = service.getMainWebServicesV2Soap();
//        
//          PaymentInfo pay = new PaymentInfo();
//        pay.setAcID(26);
//        pay.setReference1("79848026");
//        pay.setReference2("333");
//        pay.setReference3("231");
//        pay.setAmount(50000);
//        pay.setDescription("rueba RECAUDO INPEC");
//        pay.setTax(0);
//        pay.setBDev(0);
//        pay.setMerchantOption1("1001");
//        pay.setMerchantOption2("3157371236");
//        pay.setMerchantOption3("http://dev.pagosinteligentes.com/Response/ConfirmTransaccion.aspx");
//
//        pay.setFirstName("juan");
//        pay.setLastName("paramo");
//        pay.setMobile("3124567890");
//        pay.setPhone("32254567890");
//        pay.setEmail("g@g.com");
//        pay.setRegion("colombia");
//        pay.setCity("bogotá");
//        pay.setAddress("cr 12 No 33 - 321");
//        pay.setCountry("co");
//        pay.setReturnURL("http://dev.pagosinteligentes.com/Response/ConfirmTransaccion.aspx");
//        pay.setIdNumber("79848026");
//        pay.setIdType("cc");
//        pay.setEnableCard(true);
//        pay.setEnableCash(true);
//        pay.setEnablePSE(false);
//        pay.setSourceId("1");
//        pay.setCurrency("cop");
//        pay.setAccountPassword("1234");
//        pay.setLanguage("es");
//        
//        
//           System.out.println("rta pagos " + port.generateToken(pay));
//        return port.generateToken(pay);
//        
//    }



    
      
}
