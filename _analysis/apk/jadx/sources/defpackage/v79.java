package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v79 extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ w79 E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v79(w79 w79Var, oj2 oj2Var) {
        super(oj2Var);
        this.E = w79Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.a(0L, null, this);
    }
}
