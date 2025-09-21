public class Planeta extends CorpoCeleste {
    private int quantidadeLuas;
    private boolean temAneis;
    private boolean temVida;
    private String sistema;

    public Planeta(String nome, String localizacao, float massa, float diametro, String[] composicao,
                   String orbita, int quantidadeLuas, boolean temAneis, boolean temVida, String sistema) {
        super(nome, localizacao, false, massa, diametro, composicao, orbita);
        this.quantidadeLuas = quantidadeLuas;
        this.temAneis = temAneis;
        this.temVida = temVida;
        this.sistema = sistema;
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Quantidade de luas: " + quantidadeLuas);
        System.out.println("Tem anéis: " + (temAneis ? "Sim" : "Não"));
        System.out.println("Tem vida: " + (temVida ? "Sim" : "Não"));
        System.out.println("Sistema: " + sistema);
        System.out.println("-------------------------------------------------");
    }

    public int getQuantidadeLuas() {
      return this.quantidadeLuas;
    }
    public void setQuantidadeLuas(int value) {
      this.quantidadeLuas = value;
    }

    public boolean getTemAneis() {
      return this.temAneis;
    }
    public void setTemAneis(boolean value) {
      this.temAneis = value;
    }

    public boolean getTemVida() {
      return this.temVida;
    }
    public void setTemVida(boolean value) {
      this.temVida = value;
    }

    public String getSistema() {
      return this.sistema;
    }
    public void setSistema(String value) {
      this.sistema = value;
    }
}