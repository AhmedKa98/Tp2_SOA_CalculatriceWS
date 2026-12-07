package service;

import jakarta.jws.WebService;

/**
 * Classe metier qui implemente le service.
 * endpointInterface relie l'implementation a son contrat (ICalculatrice).
 */
@WebService(endpointInterface = "service.ICalculatrice",
            serviceName = "CalculatriceWS",
            portName = "CalculatricePort",
            targetNamespace = "http://service.calculatrice.fss.tn/")
public class Calculatrice implements ICalculatrice {

    @Override
    public double somme(double a, double b) {
        return a + b;
    }

    @Override
    public double soustraction(double a, double b) {
        return a - b;
    }

    @Override
    public double multiplication(double a, double b) {
        return a * b;
    }

    @Override
    public double division(double a, double b) throws DivisionParZeroException {
        if (b == 0) {
            throw new DivisionParZeroException("Division par zero impossible");
        }
        return a / b;
    }
}
