package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class isb extends oj2 {
    public Throwable D;
    public float E;
    public float F;
    public /* synthetic */ Object G;
    public final /* synthetic */ jsb H;
    public int I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isb(jsb jsbVar, oj2 oj2Var) {
        super(oj2Var);
        this.H = jsbVar;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.a(null, 0.0f, this);
    }
}
