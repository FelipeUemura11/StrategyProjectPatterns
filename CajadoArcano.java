public class CajadoArcano implements Arma {
    @Override
    public String getNome() {
        return "Cajado Arcano";
    }
    
    @Override
    public int getDanoBase() {
        return 8;
    }
    
    @Override
    public int getCustoMana() {
        return 25;
    }
    
    @Override
    public boolean podeUsar(int forca, int destreza, int inteligencia) {
        return inteligencia >= 12;
    }
    
    @Override
    public void usarEfeitoEspecial(Personagem atacante, Personagem alvo) {
        StatusEffect queimadura = new StatusEffect("Queimadura", 2, 10, "dano");
        alvo.adicionarStatusEffect(queimadura);
        System.out.println("Bola de Fogo! " + alvo.getNome() + " está queimando!");
    }
    
    @Override
    public String getDescricaoEfeito() {
        return "Bola de Fogo - Causa queimadura (10 dano por 2 turnos)";
    }
}
