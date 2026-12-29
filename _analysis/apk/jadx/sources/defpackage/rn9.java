package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rn9 extends oj2 {
    public long D;
    public /* synthetic */ Object E;
    public final /* synthetic */ tn9 F;
    public int G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn9(tn9 tn9Var, oj2 oj2Var) {
        super(oj2Var);
        this.F = tn9Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.H(0L, 0L, this);
    }
}
