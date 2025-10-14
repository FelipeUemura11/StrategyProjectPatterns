import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int vidaMaxima;
    protected int mana;
    protected int manaMaxima;
    protected int forca;
    protected int destreza;
    protected int inteligencia;
    protected Arma armaAtual;
    protected List<StatusEffect> statusEffects;
    protected Random random;
    protected boolean desprevenido;
    
    public Personagem(String nome, int vida, int mana, int forca, int destreza, int inteligencia) {
        this.nome = nome;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.mana = mana;
        this.manaMaxima = mana;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
        this.statusEffects = new ArrayList<>();
        this.random = new Random();
        this.desprevenido = false;
    }
    
    public void equiparArma(Arma arma) {
        if (arma.podeUsar(forca, destreza, inteligencia)) {
            this.armaAtual = arma;
            System.out.println(nome + " equipou " + arma.getNome());
        } else {
            System.out.println(nome + " não atende aos requisitos para usar " + arma.getNome());
        }
    }
    
    public void atacar(Personagem alvo) {
        if (armaAtual == null) {
            System.out.println(nome + " não tem arma equipada!");
            return;
        }
        
        if (mana < armaAtual.getCustoMana()) {
            System.out.println(nome + " não tem mana suficiente para atacar!");
            return;
        }
        
        mana -= armaAtual.getCustoMana();
        
        int dano = armaAtual.getDanoBase();
        
        // Aplicar efeitos especiais
        armaAtual.usarEfeitoEspecial(this, alvo);
        
        System.out.println(nome + " atacou " + alvo.getNome() + " com " + armaAtual.getNome() + 
                          " causando " + dano + " de dano!");
        
        alvo.receberDano(dano);
    }
    
    public void receberDano(int dano) {
        int danoFinal = aplicarReducaoDano(dano);
        vida -= danoFinal;
        if (vida < 0) vida = 0;
        
        System.out.println(nome + " recebeu " + danoFinal + " de dano! Vida restante: " + vida);
    }
    
    public void processarStatusEffects() {
        List<StatusEffect> effectsParaRemover = new ArrayList<>();
        
        for (StatusEffect effect : statusEffects) {
            if (effect.estaAtivo()) {
                if (effect.getDanoPorTurno() > 0) {
                    receberDano(effect.getDanoPorTurno());
                    System.out.println(nome + " sofreu " + effect.getDanoPorTurno() + 
                                      " de dano por " + effect.getNome());
                }
                effect.reduzirDuracao();
                
                if (!effect.estaAtivo()) {
                    effectsParaRemover.add(effect);
                }
            }
        }
        
        statusEffects.removeAll(effectsParaRemover);
    }
    
    public void adicionarStatusEffect(StatusEffect effect) {
        statusEffects.add(effect);
        System.out.println(nome + " foi afetado por " + effect.getNome() + 
                          " por " + effect.getDuracao() + " turnos!");
    }
    
    public boolean estaVivo() {
        return vida > 0;
    }
    
    public void usarHabilidadePassiva() {
        // Implementado nas subclasses
    }
    
    protected abstract int aplicarReducaoDano(int dano);
    
    // Getters
    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getMana() { return mana; }
    public int getForca() { return forca; }
    public int getDestreza() { return destreza; }
    public int getInteligencia() { return inteligencia; }
    public Arma getArmaAtual() { return armaAtual; }
    public boolean isDesprevenido() { return desprevenido; }
    public void setDesprevenido(boolean desprevenido) { this.desprevenido = desprevenido; }
    public Random getRandom() { return random; }
    
    @Override
    public String toString() {
        return nome + " (Vida: " + vida + "/" + vidaMaxima + ", Mana: " + mana + "/" + manaMaxima + 
               ", Arma: " + (armaAtual != null ? armaAtual.getNome() : "Nenhuma") + ")";
    }
}
