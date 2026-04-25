package br.com.rpg.sistema;

import br.com.rpg.modelo.Personagem;
import java.util.ArrayList;

public class Arena {

    public Personagem batalhar(Personagem p1, Personagem p2) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.printf( "║      BATALHA: %-12s VS %-12s║%n",
                p1.getNome(), p2.getNome());
        System.out.println("╚══════════════════════════════════════════╝");

        int rodada = 1;

        while (p1.estaVivo() && p2.estaVivo()) {
            System.out.printf("%n  --- Rodada %d ---%n", rodada++);

            p1.atacar(p2);
            if (!p2.estaVivo()) {
                return exibirVencedor(p1, p2);
            }

            p2.atacar(p1);
            if (!p1.estaVivo()) {
                return exibirVencedor(p2, p1);
            }

            System.out.printf("%n    Status após rodada %d:%n", rodada - 1);
            System.out.printf("     %s: %d/%d HP%n",
                    p1.getNome(), p1.getVida(), p1.getVidaMaxima());
            System.out.printf("     %s: %d/%d HP%n",
                    p2.getNome(), p2.getVida(), p2.getVidaMaxima());
        }

        return p1.estaVivo() ? p1 : p2;
    }

    private Personagem exibirVencedor(Personagem vencedor, Personagem perdedor) {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════╗");
        System.out.printf( "  ║    %s venceu a batalha!%n", vencedor.getNome());
        System.out.printf( "  ║    %s foi derrotado!%n", perdedor.getNome());
        System.out.println("  ╚══════════════════════════════════╝");
        return vencedor;
    }

    public void torneio(ArrayList<Personagem> participantes) {
        if (participantes == null || participantes.size() < 2) {
            System.out.println("    É necessário pelo menos 2 participantes para o torneio!");
            return;
        }

        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║             TORNEIO ELIMINATÓRIO          ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf( "║  Participantes: %-26d║%n", participantes.size());
        System.out.println("╚══════════════════════════════════════════╝");

        int fase = 1;

        while (participantes.size() > 1) {
            System.out.printf("%n  ═══ FASE %d ═══%n", fase++);

            Personagem p1 = participantes.get(0);
            Personagem p2 = participantes.get(1);

            Personagem vencedor = batalhar(p1, p2);
            Personagem perdedor = (vencedor == p1) ? p2 : p1;

            participantes.remove(perdedor);

            vencedor.setVida(vencedor.getVidaMaxima());
            vencedor.setMana(vencedor.getManaMaxima());
            System.out.printf("%n    %s foi completamente curado para a próxima batalha!%n",
                    vencedor.getNome());
        }

        Personagem campeao = participantes.get(0);
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║           CAMPEÃO DO TORNEIO!            ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf( "║    %-38s║%n", campeao.getTipo() + " " + campeao.getNome());
        System.out.printf( "║  Nível: %-34d║%n", campeao.getNivel());
        System.out.printf( "║  Vida : %d/%-30d║%n", campeao.getVida(), campeao.getVidaMaxima());
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
