package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class phc implements Runnable {
    public final long D;
    public final long E;
    public final /* synthetic */ qhc F;

    public phc(qhc qhcVar, long j, long j2) {
        this.F = qhcVar;
        this.D = j;
        this.E = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.F.W().p1(new cc6((Object) this, (byte) 19));
    }
}
