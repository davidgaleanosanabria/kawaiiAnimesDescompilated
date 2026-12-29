package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kw0 {
    public final String a;
    public final byte[] b;
    public final d98 c;

    public kw0(String str, byte[] bArr, d98 d98Var) {
        this.a = str;
        this.b = bArr;
        this.c = d98Var;
    }

    public static jr6 a() {
        jr6 jr6Var = new jr6((byte) 7, false);
        jr6Var.G = d98.D;
        return jr6Var;
    }

    public final kw0 b(d98 d98Var) {
        jr6 jr6VarA = a();
        jr6VarA.G(this.a);
        if (d98Var == null) {
            l24.r("Null priority");
            return null;
        }
        jr6VarA.G = d98Var;
        jr6VarA.F = this.b;
        return jr6VarA.j();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kw0) {
            kw0 kw0Var = (kw0) obj;
            if (this.a.equals(kw0Var.a) && Arrays.equals(this.b, kw0Var.b) && this.c.equals(kw0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return rz1.o(sb, strEncodeToString, ")");
    }
}
