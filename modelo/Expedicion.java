package tp.modelo;
public class Expedicion {
    private final int id,exploradorId,tesorosRecuperados,celdasVisitadas,puntaje;
    private final long tiempoNanos;
    public Expedicion(int id,int exploradorId,int tesorosRecuperados,int celdasVisitadas,int puntaje,long tiempoNanos){
        this.id=id;
        this.exploradorId=exploradorId;
        this.tesorosRecuperados=tesorosRecuperados;
        this.celdasVisitadas=celdasVisitadas;
        this.puntaje=puntaje;
        this.tiempoNanos=tiempoNanos;
    }
    public int getId(){
    //TO DO
        return this.id;
    }
    public int getExploradorId(){
        //TO DO
        return this.exploradorId;
    }
    public int getTesorosRecuperados(){
        //TO DO
        return this.tesorosRecuperados;
    }
    public int getCeldasVisitadas(){
        //TO DO
        return this.celdasVisitadas;
    }
    public int getPuntaje(){
        //TO DO
        return puntaje;
    }
    public long getTiempoNanos(){
        //TO DO
        return tiempoNanos;
    }
    public String toString(){
        String toSrting = "[ ID: " + this.getId() + ", Puntaje: " + this.getPuntaje() + ", Tesoros Recuperados : " + this.getTesorosRecuperados() +", Celdas Visitadas: " + this.getCeldasVisitadas() + ", Tiempo : " + this.getTiempoNanos() + "]. ";
        return toSrting;
    }
}
