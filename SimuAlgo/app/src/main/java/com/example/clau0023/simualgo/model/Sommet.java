

public class Sommet {

    private String couleur;
    private int dist;
    private int id;
    private Sommet pere;
    private int couvert;

    public Sommet(int id) {
        this.couleur = "BLANC";
        this.dist = 0;
        this.id = id;
        this.pere = null;
        this.couvert = 0;
    }

    public Sommet(Sommet s){
        this.couleur = s.couleur;
        this.dist = s.dist;
        this.id = s.id;
        this.pere = s.pere;
    }

    public String getCouleur() {
        return this.couleur;
    }

    public int getDist() {
        return this.dist;
    }

    public int getId() {
        return this.id;
    }

    public Sommet getPere() {
        return this.pere;
    }

    public int getCouvert(){
        return this.couvert;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public void setDist(int dist) {
        this.dist = dist;
    }

    public void setNom(int id) {
        this.id = id;
    }

    public void setPere(Sommet pere) {
        this.pere = pere;
    }

    public void setCouvert(int couvert){
        this.couvert = couvert;
    }

    @Override
    public String toString() {
        return "Sommet{" + "couleur='" + couleur + '\'' + ", dist=" + dist + ", id=" + id + ", pere=" + pere + ", couvert=" + couvert + '}';
    }
}
