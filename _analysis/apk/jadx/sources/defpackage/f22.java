package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class f22 extends oj2 {
    public String D;
    public boolean E;
    public /* synthetic */ Object F;
    public final /* synthetic */ g22 G;
    public int H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f22(g22 g22Var, mj2 mj2Var) {
        super(mj2Var);
        this.G = g22Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.invoke(null, this);
    }
}
