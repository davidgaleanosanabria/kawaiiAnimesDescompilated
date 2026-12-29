package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rla {
    public final long a;
    public final long b;

    public rla(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rla)) {
            return false;
        }
        rla rlaVar = (rla) obj;
        return f9b.a(this.a, rlaVar.a) && f9b.a(this.b, rlaVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return dl4.p("SelectionColors(selectionHandleColor=", k02.h(this.a), ", selectionBackgroundColor=", k02.h(this.b), ")");
    }
}
