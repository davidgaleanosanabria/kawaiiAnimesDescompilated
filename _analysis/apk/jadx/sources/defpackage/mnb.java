package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mnb implements AutoCloseable {
    public final /* synthetic */ nnb D;
    public final /* synthetic */ pnb E;
    public final /* synthetic */ Object F;

    public /* synthetic */ mnb(nnb nnbVar, pnb pnbVar, Object obj) {
        this.D = nnbVar;
        this.E = pnbVar;
        this.F = obj;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        nnb nnbVar = this.D;
        int i = nnbVar.c - 1;
        nnbVar.c = i;
        if (!nnbVar.d || i > 0) {
            return;
        }
        this.E.a().e(this.F);
    }
}
