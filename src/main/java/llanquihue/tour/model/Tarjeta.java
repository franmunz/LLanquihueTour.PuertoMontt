package llanquihue.tour.model;

public class Tarjeta {

    private String numero;
    private String banco;
    private String tipo;

    public Tarjeta(String numero, String banco, String tipo) {
        this.numero = numero;
        this.banco = banco;
        this.tipo = tipo;
    }

    public String getNumero() {
            return numero;
    }

    public void setNumero(String numero) {
            this.numero = numero;
    }

    public String getBanco() {
            return banco;
    }

    public void setBanco(String banco) {
            this.banco = banco;
    }

    public String getTipo() {
            return tipo;
    }

    public void setTipo(String tipo) {
            this.tipo = tipo;
    }

    @Override
    public String toString() {
        return tipo + " - " + banco + " - " + numero;
    }
}


