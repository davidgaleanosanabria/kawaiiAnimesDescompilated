package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class whc implements Runnable {
    public final /* synthetic */ uhc D;
    public final /* synthetic */ uhc E;
    public final /* synthetic */ long F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ dic H;

    public whc(dic dicVar, uhc uhcVar, uhc uhcVar2, long j, boolean z) {
        this.D = uhcVar;
        this.E = uhcVar2;
        this.F = j;
        this.G = z;
        this.H = dicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.H.n1(this.D, this.E, this.F, this.G, null);
    }
}
