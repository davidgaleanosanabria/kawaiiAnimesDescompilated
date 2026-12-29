package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class uw8 implements Serializable {
    public final Object D;

    public /* synthetic */ uw8(Object obj) {
        this.D = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof tw8) {
            return ((tw8) obj).D;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uw8) {
            return vc5.c(this.D, ((uw8) obj).D);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.D;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.D;
        if (obj instanceof tw8) {
            return ((tw8) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
