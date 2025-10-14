public class Mago extends Personagem {
    
    public Mago(String nome) {
        super(nome, 70, 150, 5, 7, 18);
    }
    
    @Override
    protected int aplicarReducaoDano(int dano) {
        return dano; // Mago não tem redução de dano
    }
    
    @Override
    public void usarHabilidadePassiva() {
        // Regeneração de Mana +10 mana por turno
        if (mana < manaMaxima) {
            mana = Math.min(manaMaxima, mana + 10);
            System.out.println(nome + " regenerou 10 de mana! Mana atual: " + mana);
        }
    }
    
    public boolean podeUsarArma(Arma arma) {
        String nomeArma = arma.getNome();
        return nomeArma.equals("Cajado Arcano") || nomeArma.equals("Adaga Sombria");
    }
    
    @Override
    public void equiparArma(Arma arma) {
        if (podeUsarArma(arma)) {
            super.equiparArma(arma);
        } else {
            System.out.println(nome + " não pode usar " + arma.getNome() + " (classe Mago)");
        }
    }
}