public class Asteroide extends CorpoCeleste {
    private String tipoOrbital;
    private String grupoOrbital;
    private boolean perigoso;

    public Asteroide(String nome, String localizacao, float massa, float diametro, String[] composicao,
                     String orbita, String tipoOrbital, String grupoOrbital, boolean perigoso) {
        super(nome, localizacao, false, massa, diametro, composicao, orbita);
        this.tipoOrbital = tipoOrbital;
        this.grupoOrbital = grupoOrbital;
        this.perigoso = perigoso;
    }

    public void verificarPerigo() {
        if (perigoso) {
            System.out.println("⚠️ Este asteroide é perigoso para a Terra!");
        } else {
            System.out.println("✅ Este asteroide não representa perigo.");
        }
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Tipo orbital: " + tipoOrbital);
        System.out.println("Grupo orbital: " + grupoOrbital);
        verificarPerigo();
        System.out.println("-------------------------------------------------");
    }

    public String getTipoOrbital() {
      return this.tipoOrbital;
    }
    public void setTipoOrbital(String value) {
      this.tipoOrbital = value;
    }

    public String getGrupoOrbital() {
      return this.grupoOrbital;
    }
    public void setGrupoOrbital(String value) {
      this.grupoOrbital = value;
    }

    public boolean getPerigoso() {
      return this.perigoso;
    }
    public void setPerigoso(boolean value) {
      this.perigoso = value;
    }
}