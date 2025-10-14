public class StatusEffect {
    private String nome;
    private int duracao;
    private int danoPorTurno;
    private String tipo; // "dano", "controle", "buff"
    
    public StatusEffect(String nome, int duracao, int danoPorTurno, String tipo) {
        this.nome = nome;
        this.duracao = duracao;
        this.danoPorTurno = danoPorTurno;
        this.tipo = tipo;
    }
    
    public String getNome() { return nome; }
    public int getDuracao() { return duracao; }
    public int getDanoPorTurno() { return danoPorTurno; }
    public String getTipo() { return tipo; }
    
    public void reduzirDuracao() {
        if (duracao > 0) duracao--;
    }
    
    public boolean estaAtivo() {
        return duracao > 0;
    }
}
