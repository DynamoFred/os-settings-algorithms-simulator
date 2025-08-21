package ajustesgrafico;

public class ElemTablaVirtual {

    int tiempo, numMarcos;
    String referencia, fallo;
    String[] marcos;

    ElemTablaVirtual(int numMarcos) {
        this.numMarcos = numMarcos;
        this.marcos = new String[numMarcos];
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getFallo() {
        return fallo;
    }

    public void setFallo(String fallo) {
        this.fallo = fallo;
    }

    public String[] getMarcos() {
        return marcos;
    }

    public void setMarcos(String[] marcos) {
        this.marcos = marcos;
    }

    public int getNumMarcos() {
        return numMarcos;
    }
    
}
