package aharcosesavarazsloharca;

public class Karakter {

    private int hp;
    private int hely;

    public Karakter(int hp, int hely) {
        setHp(hp);
        setHely(hely);
    }

    public Karakter(int hp) {
        setHp(hp);
    }

    public Karakter() {
        this(5, 0);
    }

    public int getHp() {
        return hp;
    }

    public int getHely() {
        return hely;
    }

    private void setHp(int hp) {
        if (hp <= 50 && hp >= 0) {
            this.hp = hp;
        } else {
            this.hp = 0;
        }
    }
    public void sebzodes() {
        this.hp--;
    }

    public void setHely(int hely) {
        if (hely <= 2 && hely >= 0) {
            this.hely = hely;

        } else {
            this.hely = 0;

        }

    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + this.hely;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Karakter other = (Karakter) obj;
        return this.hely == other.hely;
    }

    @Override
    public String toString() {
        return "Karakter{" + "hp=" + hp + ", hely=" + hely + '}';
    }

}
