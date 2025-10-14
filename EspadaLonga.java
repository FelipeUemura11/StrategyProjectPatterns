public class EspadaLonga implements Arma {
    @Override
    public String getNome() {
        return "Espada Longa";
    }
    
    @Override
    public int getDanoBase() {
        return 15;
    }
    
    @Override
    public int getCustoMana() {
        return 0;
    }
    
    @Override
    public boolean podeUsar(int forca, int destreza, int inteligencia) {
        return forca >= 10;
    }
    
    @Override
    public void usarEfeitoEspecial(Personagem atacante, Personagem alvo) {
        if (atacante.getRandom().nextDouble() < 0.30) { // 30% de chance
            StatusEffect sangramento = new StatusEffect("Sangramento", 3, 5, "dano");
            alvo.adicionarStatusEffect(sangramento);
            System.out.println("Corte Profundo! " + alvo.getNome() + " está sangrando!");
        }
    }
    
    @Override
    public String getDescricaoEfeito() {
        return "Corte Profundo - 30% chance de causar sangramento (5 dano por 3 turnos)";
    }
}
