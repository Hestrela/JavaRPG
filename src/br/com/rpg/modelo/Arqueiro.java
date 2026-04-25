package br.com.rpg.modelo;

public class Arqueiro extends Personagem {

    private int flechas;

    public Arqueiro(String nome) {
        super(nome, 100, 50, 28, 12);
        this.flechas = 30;
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.printf("%n    %s dispara uma flecha certeira em %s!%n",
                nome, alvo.getNome());

        if (flechas <= 0) {
            System.out.printf("    %s não tem flechas! Precisa recarregar.%n", nome);
            return;
        }

        int dano = (int)(ataque * 1.3);
        flechas--;
        System.out.printf("    Flechas restantes: %d%n", flechas);

        boolean derrotou = alvo.receberDano(dano);
        if (derrotou) {
            ganharExperiencia(50);
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        int custoMana   = 15;
        int custoFlechas = 5;

        System.out.println();
        System.out.println("  ╔══════════════════════════════════╗");
        System.out.println("  ║       CHUVA DE FLECHAS!           ║");
        System.out.println("  ╚══════════════════════════════════╝");

        if (mana < custoMana) {
            System.out.printf("    %s não tem mana suficiente! (%d/%d)%n",
                    nome, mana, custoMana);
            return;
        }
        if (flechas < custoFlechas) {
            System.out.printf("    %s não tem flechas suficientes! (%d/%d)%n",
                    nome, flechas, custoFlechas);
            return;
        }

        System.out.printf("    %s solta uma enxurrada de flechas sobre %s!%n",
                nome, alvo.getNome());

        mana    -= custoMana;
        flechas -= custoFlechas;
        System.out.printf("    Mana consumida: %d (restante: %d/%d)%n",
                custoMana, mana, manaMaxima);
        System.out.printf("    Flechas consumidas: %d (restante: %d)%n",
                custoFlechas, flechas);

        for (int i = 1; i <= 3; i++) {
            if (!alvo.estaVivo()) break;
            System.out.printf("    Ataque %d:%n", i);
            int dano = (int)(ataque * 2.0);
            alvo.receberDano(dano);
        }

        if (!alvo.estaVivo()) {
            ganharExperiencia(50);
        }
    }

    public void recarregarFlechas(int quantidade) {
        flechas += quantidade;
        System.out.printf("    %s recarregou %d flechas! Total: %d%n",
                nome, quantidade, flechas);
    }

    public int getFlechas() {
        return flechas;
    }

    @Override
    public String getTipo() {
        return "Arqueiro";
    }
}
