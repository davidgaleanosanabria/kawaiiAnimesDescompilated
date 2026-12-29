package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uic {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final /* synthetic */ yic d;

    /* JADX WARN: Multi-variable type inference failed */
    public uic(yic yicVar, int i, boolean z, boolean z2) {
        this.d = yicVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final void a(String str) {
        this.d.k1(this.a, this.b, this.c, str, null, null, null);
    }

    public final void b(Object obj, String str) {
        this.d.k1(this.a, this.b, this.c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.d.k1(this.a, this.b, this.c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.d.k1(this.a, this.b, this.c, str, obj, obj2, obj3);
    }
}
