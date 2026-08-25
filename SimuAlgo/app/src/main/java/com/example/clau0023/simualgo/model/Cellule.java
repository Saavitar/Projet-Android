

public class Cellule {

    private int id;
    private Cellule pred;
    private Cellule suiv;
    private int poids;

    public Cellule(int id, int poids) {
        this.id = id;
        this.pred = null;
        this.suiv = null;
        this.poids = poids;
    }

    public Cellule(Cellule c){
        this.id = c.id;
        this.pred = c.pred;
        this.suiv = c.suiv;
        this.poids = c.poids;
    }

    public int getId() {
        return this.id;
    }

    public Cellule getPred() { return this.pred; }

    public Cellule getSuiv() {
        return this.suiv;
    }

    public int getPoids() { return this.poids; }

    public void setNom(int id) {
        this.id = id;
    }

    public void setPred(Cellule pred) {this.pred = pred; }

    public void setSuiv(Cellule suiv) {
        this.suiv = suiv;
    }

    public void setPoids(int poids) { this.poids = poids; }

    @Override
    public String toString() {
        return "Cellule{" + "id='" + id + '\'' + ", pred=" + pred + ", suiv=" + suiv + ", poids=" + poids + '}';
    }
}
