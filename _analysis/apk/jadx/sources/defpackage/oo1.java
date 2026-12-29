package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oo1 extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ po1 E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo1(po1 po1Var, oj2 oj2Var) {
        super(oj2Var);
        this.E = po1Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        this.E.R(null, this);
        return il2.D;
    }
}
