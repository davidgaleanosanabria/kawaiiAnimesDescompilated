package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zdb extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ aeb E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zdb(aeb aebVar, oj2 oj2Var) {
        super(oj2Var);
        this.E = aebVar;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        Object objA = this.E.a(null, null, null, null, null, this);
        return objA == il2.D ? objA : new uw8(objA);
    }
}
