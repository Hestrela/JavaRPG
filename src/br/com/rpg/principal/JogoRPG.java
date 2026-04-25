package br.com.rpg.principal;

import br.com.rpg.modelo.*;
import br.com.rpg.sistema.Arena;
import java.util.ArrayList;

public class JogoRPG {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║             LEGENDS OF JAVA               ║");
        System.out.println("║          Sistema de RPG em Java           ║");
        System.out.println("╚══════════════════════════════════════════╝");

        System.out.println("\n══════════════════════════════════════════");
        System.out.println("   PARTE 1: Criação de Personagens");
        System.out.println("══════════════════════════════════════════");

        Personagem guerreiro = new Guerreiro("Thorin");
        Personagem mago      = new Mago("Gandalf");
        Personagem arqueiro  = new Arqueiro("Legolas");

        System.out.println("\n══════════════════════════════════════════");
        System.out.println("   PARTE 2: Polimorfismo - Status dos Personagens");
        System.out.println("══════════════════════════════════════════");

        ArrayList<Personagem> equipe = new ArrayList<>();
        equipe.add(guerreiro);
        equipe.add(mago);
        equipe.add(arqueiro);

        for (Personagem p : equipe) {
            p.exibirStatus();
            System.out.println();
        }

        System.out.println("\n══════════════════════════════════════════");
        System.out.println("    PARTE 3: Teste de Habilidades Especiais");
        System.out.println("══════════════════════════════════════════");

        Personagem alvoDeTreino1 = new Guerreiro("Goblin");
        Personagem alvoDeTreino2 = new Mago("Bruxa");
        Personagem alvoDeTreino3 = new Arqueiro("Bandido");

        System.out.println("\n  ️  Guerreiro usa habilidade especial:");
        guerreiro.usarHabilidadeEspecial(alvoDeTreino1);

        System.out.println("\n    Mago usa habilidade especial:");
        mago.usarHabilidadeEspecial(alvoDeTreino2);

        System.out.println("\n    Arqueiro usa habilidade especial:");
        arqueiro.usarHabilidadeEspecial(alvoDeTreino3);

        System.out.println("\n  ─── Métodos exclusivos ───");

        System.out.println("\n    Mago regenera mana:");
        Mago magoConcreto = (Mago) mago;
        magoConcreto.regenerarMana(50);

        System.out.println("\n    Arqueiro recarrega flechas:");
        Arqueiro arqueiroConcreto = (Arqueiro) arqueiro;
        arqueiroConcreto.recarregarFlechas(10);

        System.out.println("\n══════════════════════════════════════════");
        System.out.println("    PARTE 4: Sistema de Experiência e Level Up");
        System.out.println("══════════════════════════════════════════");

        System.out.println("\n  Personagens ganham experiência:");
        guerreiro.ganharExperiencia(60);
        guerreiro.ganharExperiencia(50);

        mago.ganharExperiencia(100);

        arqueiro.ganharExperiencia(45);
        arqueiro.ganharExperiencia(70);

        System.out.println("\n    Status após ganho de experiência:");
        for (Personagem p : equipe) {
            System.out.printf("  %s %s → Nível %d%n",
                    p.getTipo(), p.getNome(), p.getNivel());
        }

        System.out.println("\n══════════════════════════════════════════");
        System.out.println("   ️  PARTE 5: Batalha Individual");
        System.out.println("══════════════════════════════════════════");

        Personagem b1 = new Guerreiro("Aragorn");
        Personagem b2 = new Mago("Sauron");

        Arena arena = new Arena();
        arena.batalhar(b1, b2);

        System.out.println("\n══════════════════════════════════════════");
        System.out.println("    PARTE 6: Torneio Final");
        System.out.println("══════════════════════════════════════════");

        ArrayList<Personagem> participantes = new ArrayList<>();
        participantes.add(new Guerreiro("Kratos"));
        participantes.add(new Mago("Merlin"));
        participantes.add(new Arqueiro("Robin"));
        participantes.add(new Guerreiro("Achilles"));

        arena.torneio(participantes);

        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Obrigado por jogar Legends of Java!    ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
