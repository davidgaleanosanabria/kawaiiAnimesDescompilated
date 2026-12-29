package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sd5 extends ag5 {
    public static final /* synthetic */ long I = tj0.a.objectFieldOffset(sd5.class.getDeclaredField("_invoked$volatile"));
    public final vd4 H;
    private volatile /* synthetic */ int _invoked$volatile;

    public sd5(vd4 vd4Var) {
        this.H = vd4Var;
    }

    @Override // defpackage.ag5
    public final boolean l() {
        return true;
    }

    @Override // defpackage.ag5
    public final void n(Throwable th) {
        if (tj0.a.compareAndSwapInt(this, I, 0, 1)) {
            this.H.invoke(th);
        }
    }
}
