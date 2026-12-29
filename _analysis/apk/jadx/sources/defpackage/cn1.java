package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cn1 extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ dn1 E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn1(dn1 dn1Var, oj2 oj2Var) {
        super(oj2Var);
        this.E = dn1Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return dn1.a(this.E, this);
    }
}
