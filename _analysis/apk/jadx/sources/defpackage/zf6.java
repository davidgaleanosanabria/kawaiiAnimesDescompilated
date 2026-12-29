package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class zf6 {
    public static final uf6 c;
    public final fk5 a;
    public final String b;

    static {
        List listG = vec.G(new sf6(ni4.F));
        fk5 fk5Var = new fk5();
        fk5Var.a = k01.a;
        fk5Var.b = listG;
        c = new uf6(fk5Var, "");
    }

    public zf6(fk5 fk5Var, String str) {
        this.a = fk5Var;
        this.b = str;
    }

    public String a() {
        return this.b;
    }

    public final void b(tk9 tk9Var, String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        for (qf6 qf6Var : this.a.b) {
            if (qf6Var.a(str, tk9Var)) {
                qf6Var.b(tk9Var, str2, str, th);
            }
        }
    }
}
