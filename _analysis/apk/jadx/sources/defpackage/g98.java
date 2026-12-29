package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g98 extends l15 {
    public final String b;
    public final byte[] c;

    public g98(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g98.class != obj.getClass()) {
            return false;
        }
        g98 g98Var = (g98) obj;
        return this.b.equals(g98Var.b) && Arrays.equals(this.c, g98Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ll7.e(527, 31, this.b);
    }

    @Override // defpackage.l15
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
