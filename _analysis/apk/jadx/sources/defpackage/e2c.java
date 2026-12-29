package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e2c extends k2c {
    public final /* synthetic */ k2c c;
    public final /* synthetic */ k2c d;

    public e2c(k2c k2cVar, k2c k2cVar2) {
        this.c = k2cVar;
        this.d = k2cVar2;
    }

    @Override // defpackage.k2c
    public final void a() {
        k2c k2cVar = this.d;
        try {
            this.c.a();
        } finally {
            k2cVar.a();
        }
    }
}
