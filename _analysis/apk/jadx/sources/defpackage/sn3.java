package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sn3 extends oj2 {
    public long D;
    public long E;
    public long F;
    public /* synthetic */ Object G;
    public final /* synthetic */ tn3 H;
    public int I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn3(tn3 tn3Var, oj2 oj2Var) {
        super(oj2Var);
        this.H = tn3Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.H(0L, 0L, this);
    }
}
