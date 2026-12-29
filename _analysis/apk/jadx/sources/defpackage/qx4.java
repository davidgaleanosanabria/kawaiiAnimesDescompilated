package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qx4 {
    public static final qx4 b;
    public static final qx4 c;
    public static final qx4 d;
    public static final qx4 e;
    public static final qx4 f;
    public static final qx4 g;
    public static final qx4 h;
    public static final qx4 i;
    public static final qx4 j;
    public static final List k;
    public final String a;

    static {
        qx4 qx4Var = new qx4("GET");
        b = qx4Var;
        qx4 qx4Var2 = new qx4("POST");
        c = qx4Var2;
        qx4 qx4Var3 = new qx4("PUT");
        d = qx4Var3;
        qx4 qx4Var4 = new qx4("PATCH");
        e = qx4Var4;
        qx4 qx4Var5 = new qx4("DELETE");
        f = qx4Var5;
        qx4 qx4Var6 = new qx4("HEAD");
        g = qx4Var6;
        qx4 qx4Var7 = new qx4("OPTIONS");
        h = qx4Var7;
        i = new qx4("TRACE");
        j = new qx4("QUERY");
        k = vec.H(qx4Var, qx4Var2, qx4Var3, qx4Var4, qx4Var5, qx4Var6, qx4Var7);
    }

    public qx4(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qx4) && vc5.c(this.a, ((qx4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
