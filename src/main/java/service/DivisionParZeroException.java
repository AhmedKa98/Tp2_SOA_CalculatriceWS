package service;

import jakarta.xml.ws.WebFault;

/**
 * Exception renvoyee au client sous forme de SOAP Fault.
 */
@WebFault(name = "DivisionParZeroFault",
          targetNamespace = "http://service.calculatrice.fss.tn/")
public class DivisionParZeroException extends Exception {

    public DivisionParZeroException(String message) {
        super(message);
    }
}
