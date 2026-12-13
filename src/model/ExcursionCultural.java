package model;

public class ExcursionCultural extends Registro {

    private String lugarHistorico;

    public ExcursionCultural() {
    }

    public ExcursionCultural(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    //Sobreescritura del Metodo mostrarResumen
    @Override
    public String mostrarResumen() {
        return "\nLugar Historico: " +lugarHistorico+ "\n";
    }
}