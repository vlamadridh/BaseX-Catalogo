package videogames.model;

import java.util.List;

public class Videojoc {
    private String id;
    private String estat;
    private String titol;
    private String desenvolupador;
    private double preu;
    private int anyLlancament;
    private List<String> plataformes;

    public Videojoc(String id, String estat, String titol, String desenvolupador, double preu, int anyLlancament, List<String> plataformes) {
        this.id = id;
        this.estat = estat;
        this.titol = titol;
        this.desenvolupador = desenvolupador;
        this.preu = preu;
        this.anyLlancament = anyLlancament;
        this.plataformes = plataformes;
    }

    public String getId() { return id; }
    public String getEstat() { return estat; }
    public String getTitol() { return titol; }
    public String getDesenvolupador() { return desenvolupador; }
    public double getPreu() { return preu; }
    public int getAnyLlancament() { return anyLlancament; }
    public List<String> getPlataformes() { return plataformes; }

    @Override
    public String toString() {
        return "Videojoc [id=" + id + ", estat=" + estat + ", titol=" + titol 
                + ", desenvolupador=" + desenvolupador + ", preu=" + preu 
                + ", anyLlancament=" + anyLlancament + ", plataformes=" + plataformes + "]";
    }
}
