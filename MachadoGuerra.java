public class MachadoGuerra implements Arma {
    @Override
    public String getNome() {
        return "Machado de Guerra";
    }
    
    @Override
    public int getDanoBase() {
        return 18;
    }
    
    @Override
    public int getCustoMana() {
        return 5;
    }
    
    @Override
    public boolean podeUsar(int forca, int destreza, int inteligencia) {
        return forca >= 15;
    }
    
    @Override
    public void usarEfeitoEspecial(Personagem atacante, Personagem alvo) {
        if (atacante.getRandom().nextDouble() < 0.25) { // 25% de chance
            StatusEffect atordoado = new StatusEffect("Atordoado", 1, 0, "controle");
            alvo.adicionarStatusEffect(atordoado);
            System.out.println("Golpe Esmagador! " + alvo.getNome() + " está atordoado!");
        }
    }
    
    @Override
    public String getDescricaoEfeito() {
        return "Golpe Esmagador - 25% chance de atordoar o inimigo (perde 1 turno)";
    }
}
