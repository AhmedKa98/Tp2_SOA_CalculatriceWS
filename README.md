# TP2 – Mise en œuvre de Jakarta XML Web Services : CalculatriceWS

**Matière :** Architecture SOA et services web — **Filière :** LSI3-GLSI
**Étudiant :** Omar Abdelkefi — Faculté des Sciences de Sfax

Application Java **CalculatriceWS** qui expose un service web SOAP offrant quatre opérations :
`somme`, `soustraction`, `multiplication` et `division`.

Outils : IntelliJ IDEA, Maven, JDK, Jakarta XML Web Services (JAX-WS RI 4.0.3), SoapUI 5.10.1.

---

## Structure du projet

```
CalculatriceWS
├── pom.xml                              dépendances Jakarta XML WS
├── soapui/                              requêtes SOAP d'exemple
├── captures/                            captures d'écran du README
└── src/main/java
    ├── service
    │   ├── ICalculatrice.java           interface annotée (@WebService, @WebMethod, @WebParam)
    │   ├── Calculatrice.java            classe métier (@WebService(endpointInterface = ...))
    │   └── DivisionParZeroException.java  SOAP Fault quand b = 0
    └── serveur
        └── ServeurJWS.java              publication avec Endpoint.publish
```

---

## Activité 1 : Configuration du projet Maven

Les trois dépendances demandées sont ajoutées dans le fichier `pom.xml` :

| Dépendance | Rôle |
|---|---|
| `jakarta.xml.ws:jakarta.xml.ws-api:4.0.2` | API : `Endpoint`, `Service`, … |
| `com.sun.xml.ws:jaxws-rt:4.0.3` | Implémentation (runtime) qui publie et exécute le service |
| `jakarta.jws:jakarta.jws-api:3.0.0` | Annotations `@WebService`, `@WebMethod`, `@WebParam` |

Les deux packages **`service`** et **`serveur`** sont créés dans `src/main/java`.

![pom.xml et packages](captures/01_pom_packages.jpg)

> **Remarque :** l'énoncé cite `jaxws-rt` 2.3.1, mais cette version utilise encore les packages `javax.*`.
> Le projet utilise les packages `jakarta.*`, donc il faut `jaxws-rt` 4.x.

---

## Activité 2 : Classe métier (étape 1 : une seule méthode)

Comme le demande la consigne, on commence par **une seule méthode : `somme`**.
La classe `Calculatrice` implémente l'interface `ICalculatrice`.

---

## Activité 3 : Annotations Jakarta XML Web Services

- `@WebService` sur l'interface, avec `name` (nom du portType) et `targetNamespace`.
- `@WebService` sur la classe, avec `endpointInterface` (lien vers le contrat), `serviceName`, `portName` et `targetNamespace`.
- `@WebMethod(operationName = ...)` sur chaque méthode.
- `@WebParam(name = ...)` sur chaque paramètre, pour avoir `a` et `b` dans le WSDL au lieu de `arg0` et `arg1`.

**Interface `ICalculatrice` (étape 1) :**

![Interface ICalculatrice avec somme](captures/02_interface_ICalculatrice_somme.jpg)

**Classe `Calculatrice` (étape 1) :**

![Classe Calculatrice avec somme](captures/03_classe_Calculatrice_somme.jpg)

---

## Activité 4 : Publication du service web

La classe `ServeurJWS` du package `serveur` publie le service avec `Endpoint.publish` à l'URL
`http://localhost:8085/calculatrice`.

![ServeurJWS lancé](captures/04_serveur_publie_run.jpg)

### Le WSDL : http://localhost:8085/calculatrice?wsdl

Correspondance entre la classe métier et le contrat :
- `@WebService(name = "CalculatricePortType")` → `<portType name="CalculatricePortType">`
- `@WebMethod(operationName = "somme")` → `<operation name="somme">`, avec les messages `somme` et `sommeResponse`
- `serviceName = "CalculatriceWS"` et `portName = "CalculatricePort"` → `<service>` et `<port>`
- L'URL de `Endpoint.publish` → `<soap:address location="http://localhost:8085/calculatrice"/>`

![WSDL étape 1](captures/05_wsdl_somme.jpg)

### Le XSD généré : http://localhost:8085/calculatrice?xsd=1

Les paramètres `@WebParam` deviennent des éléments `a` et `b` de type `xs:double`.
La valeur de retour devient l'élément `return`.

![XSD étape 1](captures/06_xsd_somme.jpg)

---

## Activité 5 : Test avec SoapUI

1. **Création du projet :** *SOAP* → nom `CalculatriceWS`, *Initial WSDL* = `http://localhost:8085/calculatrice?wsdl`.

![Nouveau projet SoapUI](captures/07_soapui_nouveau_projet.jpg)

2. **Test de l'opération `somme`** avec `a = 12` et `b = 4` : on obtient `<return>16.0</return>`.

![Test somme](captures/08_soapui_test_somme.jpg)

---

## Étape 2 : implémentation des autres méthodes

La deuxième consigne demande d'ajouter `soustraction`, `multiplication` et `division`.
Pour la division par zéro, le service lève `DivisionParZeroException`, annotée `@WebFault`.
Le client reçoit alors une **SOAP Fault**.

**Interface complète :**

![Interface complète](captures/09_interface_ICalculatrice_complete.jpg)

**Classe complète :**

![Classe complète](captures/10_classe_Calculatrice_complete.jpg)

Après avoir relancé `ServeurJWS`, le WSDL et le XSD contiennent les quatre opérations,
ainsi que le message de faute `DivisionParZeroException`.

![WSDL complet](captures/11_wsdl_complet.jpg)

![XSD complet](captures/12_xsd_complet.jpg)

Dans SoapUI : clic droit sur `CalculatricePortBinding` → **Update Definition**. Les nouvelles opérations apparaissent.

**Soustraction : 12 − 4 = 8.0**

![Test soustraction](captures/13_soapui_test_soustraction.jpg)

**Multiplication : 12 × 4 = 48.0**

![Test multiplication](captures/14_soapui_test_multiplication.jpg)

**Division : 12 / 4 = 3.0**

![Test division](captures/15_soapui_test_division.jpg)

**Division par zéro : 12 / 0 → SOAP Fault « Division par zero impossible »**

![Division par zéro](captures/16_soapui_division_par_zero_fault.jpg)

---

## Exécution

1. Ouvrir le dossier `CalculatriceWS` dans IntelliJ (*File > Open*). Le `pom.xml` est détecté.
2. Lancer `serveur.ServeurJWS`.
3. Ouvrir `http://localhost:8085/calculatrice?wsdl`, puis tester avec SoapUI. Les requêtes prêtes à coller sont dans `soapui/`.
