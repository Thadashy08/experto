package com.restaurante.experto.model;

public class ClienteRequest {
    private String tipoComida;     // carne, pollo, pescado, vegetariana, asado...
    private String alergia;        // gluten, diabetes, etc.
    private boolean ocasionEspecial;
    private boolean primeraVez;
    private boolean pocoTiempo;
    private boolean platoDiaPorAgotarse;
    private boolean domicilio;
    private int temperatura;

    // Getters y setters
    public String getTipoComida() { return tipoComida; }
    public void setTipoComida(String tipoComida) { this.tipoComida = tipoComida; }
    public String getAlergia() { return alergia; }
    public void setAlergia(String alergia) { this.alergia = alergia; }
    public boolean isOcasionEspecial() { return ocasionEspecial; }
    public void setOcasionEspecial(boolean ocasionEspecial) { this.ocasionEspecial = ocasionEspecial; }
    public boolean isPrimeraVez() { return primeraVez; }
    public void setPrimeraVez(boolean primeraVez) { this.primeraVez = primeraVez; }
    public boolean isPocoTiempo() { return pocoTiempo; }
    public void setPocoTiempo(boolean pocoTiempo) { this.pocoTiempo = pocoTiempo; }
    public boolean isPlatoDiaPorAgotarse() { return platoDiaPorAgotarse; }
    public void setPlatoDiaPorAgotarse(boolean platoDiaPorAgotarse) { this.platoDiaPorAgotarse = platoDiaPorAgotarse; }
    public boolean isDomicilio() { return domicilio; }
    public void setDomicilio(boolean domicilio) { this.domicilio = domicilio; }
    public int getTemperatura() { return temperatura; }
    public void setTemperatura(int temperatura) { this.temperatura = temperatura; }
}
