import java.util.Random;

public class Guerreiro extends Personagem implements Magia {

    public Guerreiro(String nome, int vida, int pontosAtaques) {
        super(nome, vida, pontosAtaques);
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println("O guerreiro atacou!");

        int danoCausado = this.pontosAtaques;

        Random random = new Random();
        int chance = random.nextInt(110);

        if (chance > 103) {
            danoCausado *= 2;
            System.out.println("CRÍTICO!");
        }

        alvo.receberDano(danoCausado);
    }

    @Override
    public void curar() {
        System.out.println("O " + this.nome + " não pode se curar");
    }

    @Override
    public void FireBall(Personagem alvo) {
        System.out.println("O " + this.nome + " não pode usar esse poder");
    }
}