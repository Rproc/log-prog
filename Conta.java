public class Conta {

    public String conta;
    protected String nome;
    private float saldo;

    public Conta(String nome, String conta) {
        this(nome, conta, 0);
    }

    public Conta(String nome, String conta, float saldo) {
        this.nome = nome;
        this.conta = conta;
        this.saldo = saldo;
    }

    public static void main(String[] args) {
        Conta c1 = new Conta("Valim", "00001", 50);
    }
}