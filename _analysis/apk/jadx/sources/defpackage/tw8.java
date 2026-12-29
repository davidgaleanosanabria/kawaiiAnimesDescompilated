package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class tw8 implements Serializable {
    public final Throwable D;

    public tw8(Throwable th) {
        th.getClass();
        this.D = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tw8) {
            return vc5.c(this.D, ((tw8) obj).D);
        }
        return false;
    }

    public final int hashCode() {
        return this.D.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.D + ')';
    }
}
