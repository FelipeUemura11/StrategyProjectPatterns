public class ArcoElfico implements Arma {
    @Override
    public String getNome() {
        return "Arco Élfico";
    }
    
    @Override
    public int getDanoBase() {
        return 12;
    }
    
    @Override
    public int getCustoMana() {
        return 15;
    }
    
    @Override
    public boolean podeUsar(int forca, int destreza, int inteligencia) {
        return destreza >= 8;
    }
    
    @Override
    public void usarEfeitoEspecial(Personagem atacante, Personagem alvo) {
        // Para simplificar, vamos assumir que há apenas um alvo
        // Em um sistema mais complexo, isso atingiria todos os inimigos
        System.out.println("Chuva de Flechas! O ataque atinge com precisão!");
        // Efeito de área seria implementado na classe Batalha
    }
    
    @Override
    public String getDescricaoEfeito() {
        return "Chuva de Flechas - Ataque em área, atinge todos os inimigos";
    }
}
