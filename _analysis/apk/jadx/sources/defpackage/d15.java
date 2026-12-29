package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d15 {
    public final zk9 a;
    public final zk9 b;
    public final zk9 c;

    public d15(zk9 zk9Var, zk9 zk9Var2, zk9 zk9Var3) {
        this.a = zk9Var;
        this.b = zk9Var2;
        this.c = zk9Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d15)) {
            return false;
        }
        d15 d15Var = (d15) obj;
        return vc5.c(this.a, d15Var.a) && vc5.c(this.b, d15Var.b) && vc5.c(this.c, d15Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
