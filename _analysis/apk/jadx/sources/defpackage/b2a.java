package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b2a extends oj2 {
    public le9 D;
    public /* synthetic */ Object E;
    public final /* synthetic */ d2a F;
    public int G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2a(d2a d2aVar, oj2 oj2Var) {
        super(oj2Var);
        this.F = d2aVar;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.a(this);
    }
}
