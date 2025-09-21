public abstract class CorpoCeleste {
    private String nome;
    private String localizacao;
    private boolean produzLuz;
    private float massa;
    private float diametro;
    private String[] composicao;
    private String orbita;

    public CorpoCeleste(String nome, String localizacao, boolean produzLuz, float massa,
                        float diametro, String[] composicao, String orbita) {
        this.nome = nome;
        this.localizacao = localizacao;
        this.produzLuz = produzLuz;
        this.massa = massa;
        this.diametro = diametro;
        this.composicao = composicao;
        this.orbita = orbita;
    }

    public void imprimirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Localização: " + localizacao);
        System.out.println("Produz luz: " + (produzLuz ? "Sim" : "Não"));
        System.out.println("Massa: " + massa + " kg");
        System.out.println("Diâmetro: " + diametro + " km");
        System.out.print("Composição: ");
        for (String c : composicao) {
            System.out.print(c + " ");
        }
        System.out.println("\nÓrbita: " + orbita);
    }

    public String getNome() {
      return this.nome;
    }
    public void setNome(String value) {
      this.nome = value;
    }

    public String getLocalizacao() {
      return this.localizacao;
    }
    public void setLocalizacao(String value) {
      this.localizacao = value;
    }

    public boolean getProduzLuz() {
      return this.produzLuz;
    }
    public void setProduzLuz(boolean value) {
      this.produzLuz = value;
    }

    public float getMassa() {
      return this.massa;
    }
    public void setMassa(float value) {
      this.massa = value;
    }

    public float getDiametro() {
      return this.diametro;
    }
    public void setDiametro(float value) {
      this.diametro = value;
    }

    public String[] getComposicao() {
      return this.composicao;
    }
    public void setComposicao(String[] value) {
      this.composicao = value;
    }

    public String getOrbita() {
      return this.orbita;
    }
    public void setOrbita(String value) {
      this.orbita = value;
    }
}