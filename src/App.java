public class App {

    public static void main(String[] args) {

        System.out.println("Ciao");
        System.out.println("ciao sono massimo il cane di Anna");

        Studente s1 = new Studente();
        Studente s2 = new Studente();

        s1.nome = "MARCO";
        s1.eta = 15;

        s2.nome = "ALBERTO";
        s2.eta = 17;

        System.out.println(s1.nome);
        System.out.println(s1.eta);

        System.out.println(s2.nome);
        System.out.println(s2.eta);
    }
}

class Studente {
    String nome;
    int eta;
}