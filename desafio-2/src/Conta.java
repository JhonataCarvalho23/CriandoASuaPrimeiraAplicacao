public class Conta {

    private String nome;
    private String tipoDaConta;
    private int saldo;

    public String getnome(){
        return nome;
    }

    public String gettipoDaConta(){
        return tipoDaConta;
    }

    public int getsaldo(){
        return saldo;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setTipoDaConta(String tipoDaConta){
        this.tipoDaConta = tipoDaConta;
    }

    public void setSaldo(int saldo){
        this.saldo = saldo;
    }

    public void exibaInformacoes(){
        System.out.println("\n--- Informações do Cliente ---");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo da conta: " + tipoDaConta);
        System.out.println("Saldo da conta: " + saldo);
    }

    public void exibaMenu(){
        System.out.println("\n--- Opções ---");
        System.out.println("\n1- Consultar saldo");
        System.out.println("2- Depositar");
        System.out.println("3- Sacar");
        System.out.println("4- Sair");
        System.out.println("\nDigite a opção desejada");
    }

    public void verSaldo(){
        System.out.println("\nO saldo da conta: " + saldo);
    }

    public void deposita(double valorDoDeposito){
        saldo += valorDoDeposito;
        System.out.println("\nO saldo atual da conta é: " + saldo);
    }

    public void sacar(double valorDoSaque){
        if (valorDoSaque > saldo){
            System.out.println("\nVocê não tem saldo suficiente!");
        } else {
            saldo -= valorDoSaque;
            System.out.println("\nSaldo atual da conta: " + saldo);
        }
    }
}