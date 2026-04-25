package br.com.rpg.modelo;

public class Guerreiro extends Personagem {

    public Guerreiro(String nome) {
        super(nome, 150, 30, 25, 20);
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.printf("%n     %s desfere um golpe poderoso em %s!%n", nome, alvo.getNome());
        int dano = (int)(ataque * 1.2);
        boolean derrotou = alvo.receberDano(dano);
        if (derrotou) {
            ganharExperiencia(50);
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        int custoMana = 20;
        System.out.println();
        System.out.println("  ╔══════════════════════════════════╗");
        System.out.println("  ║     INVESTIDA FURIOSA!          ║");
        System.out.println("  ╚══════════════════════════════════╝");

        if (mana < custoMana) {
            System.out.printf("    %s não tem mana suficiente! (%d/%d)%n",
                    nome, mana, custoMana);
            return;
        }

        System.out.printf("      %s parte em uma investida furiosa contra %s!%n",
                nome, alvo.getNome());
        int dano = (int)(ataque * 2.5);
        mana -= custoMana;
        System.out.printf("    Mana consumida: %d (restante: %d/%d)%n",
                custoMana, mana, manaMaxima);

        boolean derrotou = alvo.receberDano(dano);
        if (derrotou) {
            ganharExperiencia(50);
        }
    }

    @Override
    public String getTipo() {
        return "Guerreiro";
    }
}
