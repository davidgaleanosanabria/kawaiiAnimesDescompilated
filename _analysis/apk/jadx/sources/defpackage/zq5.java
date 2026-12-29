package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zq5 {
    public static final zq5 d;
    public final int a;
    public final int b;
    public final int c;

    static {
        int i = 0;
        d = new zq5(i, i, 127, i);
    }

    public /* synthetic */ zq5(int i, int i2, int i3, int i4) {
        this(-1, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? -1 : i2);
    }

    public final int a() {
        int i = this.c;
        j35 j35Var = new j35(i);
        if (i == -1) {
            j35Var = null;
        }
        if (j35Var != null) {
            return j35Var.a;
        }
        return 1;
    }

    public final boolean b() {
        return this.a == -1 && this.b == 0 && this.c == -1;
    }

    public final p35 c(boolean z) {
        int i = this.a;
        xq5 xq5Var = new xq5(i);
        if (i == -1) {
            xq5Var = null;
        }
        int i2 = xq5Var != null ? xq5Var.a : 0;
        int i3 = this.b;
        br5 br5Var = i3 != 0 ? new br5(i3) : null;
        return new p35(z, i2, true, br5Var != null ? br5Var.a : 1, a(), ie6.F);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq5)) {
            return false;
        }
        zq5 zq5Var = (zq5) obj;
        return this.a == zq5Var.a && this.b == zq5Var.b && this.c == zq5Var.c;
    }

    public final int hashCode() {
        return rz1.d(this.c, rz1.d(this.b, Integer.hashCode(this.a) * 961, 31), 29791);
    }

    public final String toString() {
        String strA = xq5.a(this.a);
        String strA2 = br5.a(this.b);
        return rz1.o(rz1.s("KeyboardOptions(capitalization=", strA, ", autoCorrectEnabled=null, keyboardType=", strA2, ", imeAction="), j35.a(this.c), ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)");
    }

    public zq5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
