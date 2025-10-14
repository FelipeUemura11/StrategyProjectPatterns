public interface Arma {
    String getNome();
    int getDanoBase();
    int getCustoMana();
    boolean podeUsar(int forca, int destreza, int inteligencia);
    void usarEfeitoEspecial(Personagem atacante, Personagem alvo);
    String getDescricaoEfeito();
}
