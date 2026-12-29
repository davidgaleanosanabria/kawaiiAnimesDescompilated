package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d58 implements c58, Serializable {
    public final List D;

    public d58(List list) {
        this.D = list;
    }

    @Override // defpackage.c58
    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.D;
            if (i >= list.size()) {
                return true;
            }
            if (!((c58) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d58) {
            return this.D.equals(((d58) obj).D);
        }
        return false;
    }

    public final int hashCode() {
        return this.D.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.D) {
            if (!z) {
                sb.append(s1.COMMA);
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
