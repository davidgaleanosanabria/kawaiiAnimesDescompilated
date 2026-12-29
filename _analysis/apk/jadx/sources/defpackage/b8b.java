package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b8b {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final mv6 b;
    public volatile int c = 0;

    public b8b(mv6 mv6Var, int i) {
        this.b = mv6Var;
        this.a = i;
    }

    public final iv6 a() {
        ThreadLocal threadLocal = d;
        iv6 iv6Var = (iv6) threadLocal.get();
        if (iv6Var == null) {
            iv6Var = new iv6();
            threadLocal.set(iv6Var);
        }
        this.b.a.d(iv6Var, this.a);
        return iv6Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        iv6 iv6VarA = a();
        int iA = iv6VarA.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) iv6VarA.G).getInt(iA + iv6VarA.D) : 0));
        sb.append(", codepoints:");
        int iE = a().e();
        for (int i = 0; i < iE; i++) {
            sb.append(Integer.toHexString(a().d(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
