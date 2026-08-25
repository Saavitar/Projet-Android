

public class Liste {

    private Cellule tete;

    public Liste() {
        this.tete = null;
    }

    public Cellule getTete() {
        return this.tete;
    }

    public void setTete(Cellule tete) {
        this.tete = tete;
    }

    public void detruire_liste(){
        while(this.getTete() == null){
            supprimer(this.getTete());
        }
    }

    public void supprimer(Cellule c){
        if(c.getPred() != null){
            c.getPred().setSuiv(c.getSuiv());
        } else {
            this.setTete(c.getSuiv());
        }
        if(c.getSuiv() != null){
            c.getSuiv().setPred(c.getPred());
        }
    }

    public void inserer(Cellule c){
        c.setSuiv(this.getTete());
        if(this.getTete() != null){
            this.getTete().setPred(c);
        }
        this.setTete(c);
        c.setPred(null);
    }

    public Cellule rechercher(int k){
        Cellule x = new Cellule(this.getTete());
        while(x != null && x.getId() == k){
            x = x.getSuiv();
        }
        return x;
    }

    @Override
    public String toString() {
        return "liste{" + "tete=" + tete + '}';
    }
}
