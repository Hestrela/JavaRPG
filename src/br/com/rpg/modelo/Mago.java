package br.com.rpg.modelo;

public class Mago extends Personagem {

    public Mago(String nome) {
        super(nome, 80, 120, 30, 8);
    }

    @Override
    public void atacar(Personagem alvo) {
        int custoMana = 10;
        System.out.printf("%n    %s lança uma bola de fogo em %s!%n", nome, alvo.getNome());

        if (mana < custoMana) {
            System.out.printf("    %s não tem mana suficiente para atacar! (%d/%d)%n",
                    nome, mana, custoMana);
            return;
        }

        int dano = (int)(ataque * 1.5);
        mana -= custoMana;
        System.out.printf("  🔵 Mana consumida: %d (restante: %d/%d)%n",
                custoMana, mana, manaMaxima);

        boolean derrotou = alvo.receberDano(dano);
        if (derrotou) {
            ganharExperiencia(50);
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        int custoMana = 40;
        System.out.println();
        System.out.println("  ╔══════════════════════════════════╗");
        System.out.println("  ║       METEORO ARCANO!              ║");
        System.out.println("  ╚══════════════════════════════════╝");

        if (mana < custoMana) {
            System.out.printf("    %s não tem mana suficiente! (%d/%d)%n",
                    nome, mana, custoMana);
            return;
        }

        System.out.printf("    %s invoca um meteoro do céu sobre %s!%n",
                nome, alvo.getNome());
        int dano = (int)(ataque * 3.0);
        mana -= custoMana;
        System.out.printf("    Mana consumida: %d (restante: %d/%d)%n",
                custoMana, mana, manaMaxima);

        boolean derrotou = alvo.receberDano(dano);
        if (derrotou) {
            ganharExperiencia(50);
        }
    }

    public void regenerarMana(int quantidade) {
        mana = Math.min(mana + quantidade, manaMaxima);
        System.out.printf("  💙 %s regenerou mana! Mana: %d/%d%n",
                nome, mana, manaMaxima);
    }

    @Override
    public String getTipo() {
        return "Mago";
    }
}
