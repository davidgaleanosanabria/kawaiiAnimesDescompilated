package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class di1 extends oj2 {
    public ca8 D;
    public /* synthetic */ Object E;
    public final /* synthetic */ ei1 F;
    public int G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di1(ei1 ei1Var, oj2 oj2Var) {
        super(oj2Var);
        this.F = ei1Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.f(null, this);
    }
}
