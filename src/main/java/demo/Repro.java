package demo;


public class Repro {

    public final boolean x;

    public Repro(boolean x) {
        this.x = x;
    }

    @jakarta.annotation.Nullable
    public Boolean f1() {
        if (x) {
            return null;
        }
        return true;
    }

    @javax.annotation.Nullable
    public Boolean f2() {
        if (x) {
            return null;
        }
        return true;
    }

    @org.jetbrains.annotations.Nullable
    public Boolean f3() {
        if (x) {
            return null;
        }
        return true;
    }

    @edu.umd.cs.findbugs.annotations.Nullable
    public Boolean f4() {
        if (x) {
            return null;
        }
        return true;
    }
}
