package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class it2 {
    public final String a;
    public final wb4 b;
    public final wb4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public it2(String str, wb4 wb4Var, wb4 wb4Var2, int i, int i2) {
        i6c.p(i == 0 || i2 == 0);
        i6c.p(!TextUtils.isEmpty(str));
        this.a = str;
        wb4Var.getClass();
        this.b = wb4Var;
        wb4Var2.getClass();
        this.c = wb4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || it2.class != obj.getClass()) {
            return false;
        }
        it2 it2Var = (it2) obj;
        return this.d == it2Var.d && this.e == it2Var.e && this.a.equals(it2Var.a) && this.b.equals(it2Var.b) && this.c.equals(it2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ll7.e((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
