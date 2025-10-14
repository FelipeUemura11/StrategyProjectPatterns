public class Guerreiro extends Personagem {
    
    public Guerreiro(String nome) {
        super(nome, 120, 50, 15, 8, 5);
    }
    
    @Override
    protected int aplicarReducaoDano(int dano) {
        // Pele Dura - Reduz dano recebido em 20%
        int danoReduzido = (int) (dano * 0.8);
        return danoReduzido;
    }
    
    @Override
    public void usarHabilidadePassiva() {
        // Pele Dura é aplicada automaticamente em aplicarReducaoDano
        System.out.println(nome + " usa Pele Dura - dano reduzido em 20%");
    }
    
    public boolean podeUsarArma(Arma arma) {
        String nomeArma = arma.getNome();
        return nomeArma.equals("Espada Longa") || nomeArma.equals("Machado de Guerra");
    }
    
    @Override
    public void equiparArma(Arma arma) {
        if (podeUsarArma(arma)) {
            super.equiparArma(arma);
        } else {
            System.out.println(nome + " não pode usar " + arma.getNome() + " (classe Guerreiro)");
        }
    }
}
