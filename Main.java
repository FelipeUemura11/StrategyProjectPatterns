public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE COMBATE - PADRAO STRATEGY ===");
        System.out.println("Este sistema demonstra o uso do padrao Strategy para diferentes armas e efeitos especiais.\n");
        
        // Criar personagens
        Guerreiro guerreiro = new Guerreiro("Thorin");
        Arqueiro arqueiro = new Arqueiro("Legolas");
        Mago mago = new Mago("Gandalf");
        
        // Criar armas
        EspadaLonga espadaLonga = new EspadaLonga();
        ArcoElfico arcoElfico = new ArcoElfico();
        CajadoArcano cajadoArcano = new CajadoArcano();
        MachadoGuerra machadoGuerra = new MachadoGuerra();
        AdagaSombria adagaSombria = new AdagaSombria();
        
        System.out.println("=== PERSONAGENS CRIADOS ===");
        System.out.println(guerreiro);
        System.out.println(arqueiro);
        System.out.println(mago);
        
        System.out.println("\n=== ARMAS DISPONIVEIS ===");
        mostrarArma(espadaLonga);
        mostrarArma(arcoElfico);
        mostrarArma(cajadoArcano);
        mostrarArma(machadoGuerra);
        mostrarArma(adagaSombria);
        
        System.out.println("\n=== EQUIPANDO ARMAS ===");
        guerreiro.equiparArma(espadaLonga);
        arqueiro.equiparArma(arcoElfico);
        mago.equiparArma(cajadoArcano);
        
        System.out.println("\n=== TESTANDO TROCA DE ARMAS ===");
        guerreiro.equiparArma(machadoGuerra);
        arqueiro.equiparArma(adagaSombria);
        mago.equiparArma(adagaSombria);
        
        System.out.println("\n=== DEMONSTRAÇÃO DE COMBATE ===");
        demonstrarCombate(guerreiro, arqueiro);
        
        System.out.println("\n=== DEMONSTRAÇÃO COMPLETA DE BATALHA ===");
        Batalha batalha = new Batalha();
        batalha.adicionarCombatente(guerreiro);
        batalha.adicionarCombatente(arqueiro);
        batalha.adicionarCombatente(mago);
        
        // Iniciar batalha interativa
        batalha.iniciarBatalha();
        batalha.fechar();
    }
    
    private static void mostrarArma(Arma arma) {
        System.out.println(arma.getNome() + " - Dano: " + arma.getDanoBase() + 
                          ", Mana: " + arma.getCustoMana() + 
                          ", Efeito: " + arma.getDescricaoEfeito());
    }
    
    private static void demonstrarCombate(Personagem atacante, Personagem alvo) {
        System.out.println("Demonstração de combate entre " + atacante.getNome() + " e " + alvo.getNome());
        
        // Colocar alvo como desprevenido para testar Adaga Sombria
        alvo.setDesprevenido(true);
        
        int turnos = 3;
        while (turnos > 0 && atacante.estaVivo() && alvo.estaVivo()) {
            System.out.println("\n--- Turno " + (4 - turnos) + " ---");
            
            atacante.atacar(alvo);
            alvo.processarStatusEffects();
            
            if (alvo.estaVivo()) {
                alvo.atacar(atacante);
                atacante.processarStatusEffects();
            }
            
            turnos--;
        }
        
        System.out.println("\nStatus final:");
        System.out.println(atacante);
        System.out.println(alvo);
    }
}