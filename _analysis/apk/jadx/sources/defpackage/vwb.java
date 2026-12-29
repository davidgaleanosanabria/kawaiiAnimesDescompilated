package defpackage;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vwb implements mq5 {
    public static /* synthetic */ void a() throws r6c {
        throw new r6c();
    }

    public static /* synthetic */ void b(int i, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "Length too large: ");
        sb.append(i2);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void d(int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "Ran off end of other: 0, ");
        sb.append(i2);
        sb.append((Object) ", ");
        sb.append(i3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void e(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "Source subfield ");
        sb.append(i2);
        sb.append((Object) " is present but null: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void f(int i, Object obj, int i2, Object obj2, int i3) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        sb.append(obj2);
        sb.append(i3);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void g(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void h(String str) throws s6c {
        throw new s6c(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void j(StringBuilder sb, int i) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    @Override // defpackage.mq5
    public final pe0 c(rf9 rf9Var) throws GeneralSecurityException {
        md mdVar;
        ph8 ph8Var = (ph8) rf9Var;
        if (!ph8Var.a.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            fi3.j("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
            return null;
        }
        try {
            pxb pxbVarA = pxb.A(ph8Var.c, ow3.a());
            if (pxbVarA.y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            ym7 ym7Var = ph8Var.e;
            int iOrdinal = ym7Var.ordinal();
            if (iOrdinal == 1) {
                mdVar = md.k;
            } else if (iOrdinal == 2) {
                mdVar = md.l;
            } else if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ym7Var.b());
                }
                mdVar = md.l;
            } else {
                mdVar = md.m;
            }
            return qxb.J(mdVar, new qo6((Object) ae1.a(pxbVarA.x().l()), (byte) 10), ph8Var.f);
        } catch (hd5 unused) {
            l24.v("Parsing XChaCha20Poly1305Key failed");
            return null;
        }
    }
}
