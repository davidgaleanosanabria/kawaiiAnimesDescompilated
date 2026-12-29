package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dua {
    public final long a;
    public final long b;
    public final boolean c;

    public dua(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final dua a(dua duaVar) {
        return new dua(zg7.f(this.a, duaVar.a), Math.max(this.b, duaVar.b), this.c || duaVar.c);
    }
}
