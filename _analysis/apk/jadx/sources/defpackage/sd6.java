package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sd6 {
    public final long a;
    public final float b;
    public final long c;

    public sd6(rd6 rd6Var) {
        this.a = rd6Var.a;
        this.b = rd6Var.b;
        this.c = rd6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd6)) {
            return false;
        }
        sd6 sd6Var = (sd6) obj;
        return this.a == sd6Var.a && this.b == sd6Var.b && this.c == sd6Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
