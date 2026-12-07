package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

/**
 * Interface du service (Service Endpoint Interface).
 * Elle definit le contrat qui sera traduit en WSDL.
 */
@WebService(name = "CalculatricePortType",
            targetNamespace = "http://service.calculatrice.fss.tn/")
public interface ICalculatrice {

    @WebMethod(operationName = "somme")
    double somme(@WebParam(name = "a") double a,
                 @WebParam(name = "b") double b);

    @WebMethod(operationName = "soustraction")
    double soustraction(@WebParam(name = "a") double a,
                        @WebParam(name = "b") double b);

    @WebMethod(operationName = "multiplication")
    double multiplication(@WebParam(name = "a") double a,
                          @WebParam(name = "b") double b);

    @WebMethod(operationName = "division")
    double division(@WebParam(name = "a") double a,
                    @WebParam(name = "b") double b) throws DivisionParZeroException;
}
