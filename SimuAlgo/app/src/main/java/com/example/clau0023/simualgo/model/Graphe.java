

public class Graphe {

    private int n_sommets;
    private int n_aretes;
    private int oriente;
    private int value;
    private Liste[] l_adj;
    private Sommet[] l_som;
    private Arete[] l_are;

    public Graphe(int n_sommets, int n_aretes, int oriente, int value, Liste[] l_adj, Sommet[] l_som, Arete[] l_are) {
        this.n_sommets = n_sommets;
        this.n_aretes = n_aretes;
        this.oriente = oriente;
        this.value = value;
        this.l_adj = l_adj;
        this.l_som = l_som;
        this.l_are = l_are;
    }

    public int getN_sommets() {
        return this.n_sommets;
    }

    public int getN_aretes() {
        return this.n_aretes;
    }

    public int getOriente() {
        return this.oriente;
    }

    public int getValue() {
        return this.value;
    }

    public Liste[] getL_adj() {
        return this.l_adj;
    }

    public Sommet[] getL_som() {
        return this.l_som;
    }

    public Arete[] getL_are() {
        return this.l_are;
    }

    public void setN_sommets(int n_sommets) {
        this.n_sommets = n_sommets;
    }

    public void setN_aretes(int n_aretes) {
        this.n_aretes = n_aretes;
    }

    public void setOriente(int oriente) {
        this.oriente = oriente;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void setL_adj(Liste[] l_adj) {
        this.l_adj = l_adj;
    }

    public void setL_som(Sommet[] l_som) {
        this.l_som = l_som;
    }

    public void setL_are(Arete[] l_are) {
        this.l_are = l_are;
    }

    @Override
    public String toString() {
        return "Graphe{" + "n_sommets=" + n_sommets + ", n_aretes=" + n_aretes + ", oriente=" + oriente + ", value=" + value + ", l_adj=" + l_adj + ", l_som=" + l_som + ", l_are=" + l_are + '}';
    }
}
