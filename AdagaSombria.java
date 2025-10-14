public class AdagaSombria implements Arma {
    @Override
    public String getNome() {
        return "Adaga Sombria";
    }
    
    @Override
    public int getDanoBase() {
        return 10;
    }
    
    @Override
    public int getCustoMana() {
        return 10;
    }
    
    @Override
    public boolean podeUsar(int forca, int destreza, int inteligencia) {
        return destreza >= 12;
    }
    
    @Override
    public void usarEfeitoEspecial(Personagem atacante, Personagem alvo) {
        if (alvo.isDesprevenido()) {
            System.out.println("Ataque Furtivo! Dano triplicado!");
            // O dano triplo será aplicado na classe Personagem
            // Aqui apenas indicamos que o efeito foi ativado
        }
    }
    
    @Override
    public String getDescricaoEfeito() {
        return "Ataque Furtivo - Dano triplo se o inimigo estiver desprevenido";
    }
}
