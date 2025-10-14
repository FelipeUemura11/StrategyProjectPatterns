public class Arqueiro extends Personagem {
    
    public Arqueiro(String nome) {
        super(nome, 90, 80, 8, 15, 7);
    }
    
    @Override
    protected int aplicarReducaoDano(int dano) {
        // Esquiva - 25% de chance de evitar um ataque
        if (random.nextDouble() < 0.25) {
            System.out.println(nome + " esquivou do ataque!");
            return 0;
        }
        return dano;
    }
    
    @Override
    public void usarHabilidadePassiva() {
        System.out.println(nome + " usa Esquiva - 25% de chance de evitar ataques");
    }
    
    public boolean podeUsarArma(Arma arma) {
        String nomeArma = arma.getNome();
        return nomeArma.equals("Arco Élfico") || nomeArma.equals("Adaga Sombria");
    }
    
    @Override
    public void equiparArma(Arma arma) {
        if (podeUsarArma(arma)) {
            super.equiparArma(arma);
        } else {
            System.out.println(nome + " não pode usar " + arma.getNome() + " (classe Arqueiro)");
        }
    }
}
