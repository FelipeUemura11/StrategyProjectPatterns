import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Batalha {
    private List<Personagem> combatentes;
    private int turnoAtual;
    private Scanner scanner;
    
    public Batalha() {
        this.combatentes = new ArrayList<>();
        this.turnoAtual = 0;
        this.scanner = new Scanner(System.in);
    }
    
    public void adicionarCombatente(Personagem personagem) {
        combatentes.add(personagem);
    }
    
    public void iniciarBatalha() {
        System.out.println("=== INICIO DA BATALHA ===");
        mostrarStatusCombatentes();
        
        while (batalhaContinua()) {
            turnoAtual++;
            System.out.println("\n--- TURNO " + turnoAtual + " ---");
            
            for (Personagem combatente : combatentes) {
                if (combatente.estaVivo()) {
                    executarTurno(combatente);
                    
                    if (!batalhaContinua()) {
                        break;
                    }
                }
            }
            
            // Processar efeitos de status no final do turno
            processarEfeitosStatus();
        }
        
        declararVencedor();
    }
    
    private void executarTurno(Personagem combatente) {
        System.out.println("\nVez de " + combatente.getNome());
        System.out.println("1. Atacar");
        System.out.println("2. Trocar arma");
        System.out.println("3. Usar habilidade passiva");
        System.out.print("Escolha uma ação (1-3): ");
        
        int escolha = scanner.nextInt();
        
        switch (escolha) {
            case 1:
                atacarCombatente(combatente);
                break;
            case 2:
                trocarArma(combatente);
                break;
            case 3:
                combatente.usarHabilidadePassiva();
                break;
            default:
                System.out.println("Ação inválida! Pulando turno...");
        }
    }
    
    private void atacarCombatente(Personagem atacante) {
        List<Personagem> alvos = new ArrayList<>();
        for (Personagem combatente : combatentes) {
            if (combatente != atacante && combatente.estaVivo()) {
                alvos.add(combatente);
            }
        }
        
        if (alvos.isEmpty()) {
            System.out.println("Não há alvos disponíveis!");
            return;
        }
        
        System.out.println("Escolha um alvo:");
        for (int i = 0; i < alvos.size(); i++) {
            System.out.println((i + 1) + ". " + alvos.get(i).getNome());
        }
        
        int escolhaAlvo = scanner.nextInt() - 1;
        if (escolhaAlvo >= 0 && escolhaAlvo < alvos.size()) {
            Personagem alvo = alvos.get(escolhaAlvo);
            atacante.atacar(alvo);
            
            // Verificar se a Adaga Sombria deve causar dano triplo
            if (atacante.getArmaAtual() != null && 
                atacante.getArmaAtual().getNome().equals("Adaga Sombria") && 
                alvo.isDesprevenido()) {
                int danoExtra = atacante.getArmaAtual().getDanoBase() * 2;
                alvo.receberDano(danoExtra);
                System.out.println("Dano adicional do Ataque Furtivo: " + danoExtra);
            }
        } else {
            System.out.println("Alvo inválido!");
        }
    }
    
    private void trocarArma(Personagem personagem) {
        System.out.println("Armas disponíveis:");
        System.out.println("1. Espada Longa");
        System.out.println("2. Arco Élfico");
        System.out.println("3. Cajado Arcano");
        System.out.println("4. Machado de Guerra");
        System.out.println("5. Adaga Sombria");
        System.out.print("Escolha uma arma (1-5): ");
        
        int escolhaArma = scanner.nextInt();
        Arma novaArma = null;
        
        switch (escolhaArma) {
            case 1:
                novaArma = new EspadaLonga();
                break;
            case 2:
                novaArma = new ArcoElfico();
                break;
            case 3:
                novaArma = new CajadoArcano();
                break;
            case 4:
                novaArma = new MachadoGuerra();
                break;
            case 5:
                novaArma = new AdagaSombria();
                break;
            default:
                System.out.println("Arma inválida!");
                return;
        }
        
        personagem.equiparArma(novaArma);
    }
    
    private void processarEfeitosStatus() {
        System.out.println("\n--- Processando efeitos de status ---");
        for (Personagem combatente : combatentes) {
            if (combatente.estaVivo()) {
                combatente.processarStatusEffects();
            }
        }
    }
    
    private boolean batalhaContinua() {
        int combatentesVivos = 0;
        for (Personagem combatente : combatentes) {
            if (combatente.estaVivo()) {
                combatentesVivos++;
            }
        }
        return combatentesVivos > 1;
    }
    
    private void declararVencedor() {
        System.out.println("\n=== BATALHA ENCERRADA ===");
        for (Personagem combatente : combatentes) {
            if (combatente.estaVivo()) {
                System.out.println("VENCEDOR: " + combatente.getNome() + "");
                break;
            }
        }
        mostrarStatusCombatentes();
    }
    
    private void mostrarStatusCombatentes() {
        System.out.println("\n--- STATUS DOS COMBATENTES ---");
        for (Personagem combatente : combatentes) {
            System.out.println(combatente.toString());
        }
    }
    
    public void fechar() {
        scanner.close();
    }
}
