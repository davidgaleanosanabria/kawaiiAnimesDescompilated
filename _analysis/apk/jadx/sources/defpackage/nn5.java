package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nn5 implements gm5 {
    public final Object D;
    public final yz5 E = hib.D(e66.E, new qs4(this, 17));

    public nn5(Object obj) {
        this.D = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nn5)) {
            return false;
        }
        nn5 nn5Var = (nn5) obj;
        return vc5.c(i(), nn5Var.i()) && this.D.equals(nn5Var.D);
    }

    public abstract List getUpperBounds();

    public final int hashCode() {
        return i().hashCode() + (this.D.hashCode() * 31);
    }

    public abstract String i();

    public abstract vn5 j();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iOrdinal = j().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sb.append("in ");
            } else {
                if (iOrdinal != 2) {
                    z02.a();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(i());
        return sb.toString();
    }
}
