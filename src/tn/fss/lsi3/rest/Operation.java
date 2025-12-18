package tn.fss.lsi3.rest;

public class Operation {

    private double a;
    private double b;
    private double resultat;
    private String operation;

    public Operation() {}

    public Operation(double a, double b, double resultat, String operation) {
        this.a = a;
        this.b = b;
        this.resultat = resultat;
        this.operation = operation;
    }

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }

    public double getB() { return b; }
    public void setB(double b) { this.b = b; }

    public double getResultat() { return resultat; }
    public void setResultat(double resultat) { this.resultat = resultat; }

    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }
}
