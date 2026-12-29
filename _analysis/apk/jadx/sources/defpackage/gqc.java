package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gqc {
    public final String a;
    public final boolean b;

    public gqc(String str, boolean z) {
        c6c.i(str);
        this.a = str;
        c6c.i("com.google.android.gms");
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gqc)) {
            return false;
        }
        gqc gqcVar = (gqc) obj;
        return Objects.equals(this.a, gqcVar.a) && "com.google.android.gms".equals("com.google.android.gms") && this.b == gqcVar.b;
    }

    public final int hashCode() {
        return Objects.hash(this.a, "com.google.android.gms", null, 4225, Boolean.valueOf(this.b), null);
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        c6c.l(null);
        throw null;
    }
}
