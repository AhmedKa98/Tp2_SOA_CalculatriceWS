package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

/**
 * Publie le service web avec Endpoint.publish.
 * WSDL : http://localhost:8085/calculatrice?wsdl
 * XSD  : http://localhost:8085/calculatrice?xsd=1
 */
public class ServeurJWS {

    public static void main(String[] args) {
        String url = "http://localhost:8085/calculatrice";
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Service web publie sur : " + url);
        System.out.println("WSDL : " + url + "?wsdl");
    }
}
