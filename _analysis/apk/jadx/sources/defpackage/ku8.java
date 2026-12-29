package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ku8 {
    public static final /* synthetic */ int a = 0;

    static {
        td1.G.getClass();
    }

    public static final ju8 c(is6 is6Var, String str) {
        str.getClass();
        Charset charset = kr1.a;
        if (is6Var != null) {
            Charset charsetA = is6.a(is6Var);
            if (charsetA == null) {
                try {
                    is6Var = fpc.s(is6Var + "; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    is6Var = null;
                }
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return po2.o(bytes.length, is6Var, bytes);
    }

    public abstract long a();

    public is6 b() {
        return null;
    }

    public boolean d() {
        return false;
    }

    public abstract void e(jm8 jm8Var);
}
