package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v6b {
    public static final v6b i = new v6b(new v6b(null, 2047), 2012);
    public final boolean a;
    public final boolean b;
    public final v6b c;
    public final boolean d;
    public final v6b e;
    public final v6b f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ v6b(v6b v6bVar, int i2) {
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) != 0;
        v6b v6bVar2 = (i2 & 32) != 0 ? null : v6bVar;
        this(z, z2, v6bVar2, true, v6bVar2, v6bVar2, (i2 & 512) == 0, (i2 & 1024) == 0);
    }

    public v6b(boolean z, boolean z2, v6b v6bVar, boolean z3, v6b v6bVar2, v6b v6bVar3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = v6bVar;
        this.d = z3;
        this.e = v6bVar2;
        this.f = v6bVar3;
        this.g = z4;
        this.h = z5;
    }
}
