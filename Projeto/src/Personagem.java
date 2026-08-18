public abstract class Personagem {

    protected String nome;
    protected int vida;
    protected int pontosAtaques;

    public Personagem(String nome, int vida, int pontosAtaques) {
        this.nome = nome;
        this.vida = vida;
        this.pontosAtaques = pontosAtaques;
    }
// Criar os metodos

    public void receberDano(int dano){
        this.vida -= dano;
        if (this.vida <0){
            this.vida = 0;
        }
        System.out.println(this.nome + "sofreu " + dano + " de dano");
        System.out.println("sua vida é: " + this.vida);
    }

    //saber se nossos personagem esta vivo

    public boolean estaVivo(){
        return this.vida > 0;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getPontosAtaques() {
        return pontosAtaques;
    }

    public void setPontosAtaques(int pontosAtaques) {
        this.pontosAtaques = pontosAtaques;
    }

    public abstract void atacar(Personagem alvo);
}
