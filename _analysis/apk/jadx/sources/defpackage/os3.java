package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class os3 {
    public int a() {
        return 5;
    }

    public abstract boolean b(uk3 uk3Var, uk3 uk3Var2);

    public boolean c(uk3 uk3Var, i66 i66Var) {
        return false;
    }

    public final boolean d(uk3 uk3Var, ac7 ac7Var) {
        if (ac7Var instanceof uk3) {
            return b(uk3Var, (uk3) ac7Var);
        }
        if ((ac7Var instanceof i66) && f()) {
            return c(uk3Var, (i66) ac7Var);
        }
        return false;
    }

    public boolean f() {
        return false;
    }

    public void e() {
    }
}
