package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ea7 extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ ga7 E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea7(ga7 ga7Var, oj2 oj2Var) {
        super(oj2Var);
        this.E = ga7Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.a(0L, 0L, this);
    }
}
