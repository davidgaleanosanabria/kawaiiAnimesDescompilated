package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fnc implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ jgc E;
    public final /* synthetic */ long F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ vnc H;

    public /* synthetic */ fnc(vnc vncVar, jgc jgcVar, long j, boolean z, byte b) {
        this.D = b;
        this.E = jgcVar;
        this.F = j;
        this.G = z;
        this.H = vncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        long j = this.F;
        boolean z = this.G;
        jgc jgcVar = this.E;
        vnc vncVar = this.H;
        switch (b) {
            case 0:
                vncVar.n1(jgcVar);
                vncVar.z1(jgcVar, j, z);
                break;
            default:
                vncVar.n1(jgcVar);
                vncVar.z1(jgcVar, j, z);
                break;
        }
    }
}
