package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class eo6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public eo6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != eo6.class) {
            return false;
        }
        eo6 eo6Var = (eo6) obj;
        return TextUtils.equals(this.a, eo6Var.a) && this.b == eo6Var.b && this.c == eo6Var.c;
    }

    public final int hashCode() {
        return ((ll7.e(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
