

public class Arete {

    private Sommet u;
    private Sommet v;
    private int poids;

    public Arete(Sommet u, Sommet v, int poids) {
        this.u = u;
        this.v = v;
        this.poids = poids;
    }

    public Arete(){
        this.u = null;
        this.v = null;
        this.poids = 0;
    }

    public Arete(Arete a){
        this.u = new Sommet(a.getU());
        this.v = new Sommet(a.getV());
        this.poids = a.poids;
    }

    public Sommet getU() {
        return this.u;
    }

    public Sommet getV() {
        return this.v;
    }

    public int getPoids() {
        return this.poids;
    }

    public void setU(Sommet u) {
        this.u = u;
    }

    public void setV(Sommet v) {
        this.v = v;
    }

    public void setPoids(int poids) {
        this.poids = poids;
    }

    @Override
    public String toString() {
        return "Arete{" + "u=" + u + ", v=" + v + ", poids=" + poids + '}';
    }
}
