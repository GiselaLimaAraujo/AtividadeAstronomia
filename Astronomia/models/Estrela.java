public class Estrela extends CorpoCeleste {
    private String tipoEspectral;
    private float luminosidade;
    private String estagioEvolutivo;
    private String tipo;
    private float temperatura;

    public Estrela(String nome, String localizacao, float massa, float diametro, String[] composicao,
                   String orbita, String tipoEspectral, float luminosidade, String estagioEvolutivo,
                   String tipo, float temperatura) {
        super(nome, localizacao, true, massa, diametro, composicao, orbita);
        this.tipoEspectral = tipoEspectral;
        this.luminosidade = luminosidade;
        this.estagioEvolutivo = estagioEvolutivo;
        this.tipo = tipo;
        this.temperatura = temperatura;
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Tipo espectral: " + tipoEspectral);
        System.out.println("Luminosidade: " + luminosidade + " L☉");
        System.out.println("Estágio evolutivo: " + estagioEvolutivo);
        System.out.println("Tipo: " + tipo);
        System.out.println("Temperatura: " + temperatura + " K");
        System.out.println("-------------------------------------------------");
    }

    public String getTipoEspectral() {
      return this.tipoEspectral;
    }
    public void setTipoEspectral(String value) {
      this.tipoEspectral = value;
    }

    public float getLuminosidade() {
      return this.luminosidade;
    }
    public void setLuminosidade(float value) {
      this.luminosidade = value;
    }

    public String getEstagioEvolutivo() {
      return this.estagioEvolutivo;
    }
    public void setEstagioEvolutivo(String value) {
      this.estagioEvolutivo = value;
    }

    public String getTipo() {
      return this.tipo;
    }
    public void setTipo(String value) {
      this.tipo = value;
    }

    public float getTemperatura() {
      return this.temperatura;
    }
    public void setTemperatura(float value) {
      this.temperatura = value;
    }
}