package br.com.rpg.modelo;

public abstract class Personagem {

    protected String nome;
    protected int nivel;
    protected int vida;
    protected int vidaMaxima;
    protected int mana;
    protected int manaMaxima;
    protected int ataque;
    protected int defesa;
    protected int experiencia;

    public Personagem(String nome, int vida, int mana, int ataque, int defesa) {
        this.nome       = nome;
        this.vida       = vida;
        this.vidaMaxima = vida;
        this.mana       = mana;
        this.manaMaxima = mana;
        this.ataque     = ataque;
        this.defesa     = defesa;
        this.nivel      = 1;
        this.experiencia = 0;
    }

    public void exibirStatus() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.printf( "║  %-32s║%n", getTipo() + " - " + nome);
        System.out.println("╠══════════════════════════════════╣");
        System.out.printf( "║  Nível      : %-19d║%n", nivel);
        System.out.printf( "║  Vida       : %d/%-15d║%n", vida, vidaMaxima);
        System.out.printf( "║  Mana       : %d/%-15d║%n", mana, manaMaxima);
        System.out.printf( "║  Ataque     : %-19d║%n", ataque);
        System.out.printf( "║  Defesa     : %-19d║%n", defesa);
        System.out.printf( "║  Experiência: %-19d║%n", experiencia);
        System.out.println("╚══════════════════════════════════╝");
    }

    public boolean receberDano(int dano) {
        int danoReal = dano - (defesa / 2);
        if (danoReal < 1) danoReal = 1;

        vida -= danoReal;
        if (vida < 0) vida = 0;

        System.out.printf("    %s recebeu %d de dano! (Vida: %d/%d)%n",
                nome, danoReal, vida, vidaMaxima);

        if (!estaVivo()) {
            System.out.printf("    %s foi derrotado!%n", nome);
            return true;
        }
        return false;
    }

    public void curar(int quantidade) {
        vida = Math.min(vida + quantidade, vidaMaxima);
        System.out.printf("    %s foi curado! Vida: %d/%d%n", nome, vida, vidaMaxima);
    }

    public void ganharExperiencia(int exp) {
        experiencia += exp;
        System.out.printf("    %s ganhou %d de experiência! (Total: %d/100)%n",
                nome, exp, experiencia);
        if (experiencia >= 100) {
            subirNivel();
        }
    }

    public void subirNivel() {
        nivel++;
        vidaMaxima  += 20;
        manaMaxima  += 10;
        ataque      += 5;
        defesa      += 3;
        vida        = vidaMaxima;
        mana        = manaMaxima;
        experiencia = 0;

        System.out.println();
        System.out.println("  ╔══════════════════════════════╗");
        System.out.printf( "  ║    LEVEL UP! %s            %n", nome);
        System.out.printf( "  ║  Nível: %d → %d               %n", nivel - 1, nivel);
        System.out.println("  ║  Atributos aumentados!       ");
        System.out.println("  ╚══════════════════════════════╝");
        System.out.println();
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public String getNome()       { return nome; }
    public int    getNivel()      { return nivel; }
    public int    getVida()       { return vida; }
    public int    getVidaMaxima() { return vidaMaxima; }
    public int    getMana()       { return mana; }
    public int    getManaMaxima() { return manaMaxima; }
    public int    getAtaque()     { return ataque; }
    public int    getDefesa()     { return defesa; }
    public int    getExperiencia(){ return experiencia; }

    public void setVida(int vida) {
        this.vida = Math.max(0, Math.min(vida, vidaMaxima));
    }

    public void setMana(int mana) {
        this.mana = Math.max(0, Math.min(mana, manaMaxima));
    }

    public abstract void atacar(Personagem alvo);

    public abstract void usarHabilidadeEspecial(Personagem alvo);

    public abstract String getTipo();
}
