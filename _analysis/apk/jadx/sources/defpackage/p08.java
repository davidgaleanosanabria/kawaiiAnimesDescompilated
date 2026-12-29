package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p08 extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ q08 E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p08(q08 q08Var, oj2 oj2Var) {
        super(oj2Var);
        this.E = q08Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        this.E.a(this);
        return il2.D;
    }
}
