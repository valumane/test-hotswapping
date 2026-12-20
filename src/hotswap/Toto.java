package hotswap;

public class Toto {
    private int x;

    public Toto() {
        this(0);
    }

    public Toto(int n) {
        this.x = n;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int n) {
        this.x = n;
    }

    public int getN(){
        return 3; //change
    }
}
