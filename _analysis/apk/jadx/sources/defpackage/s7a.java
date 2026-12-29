package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class s7a extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ t7a E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7a(t7a t7aVar, mj2 mj2Var) {
        super(mj2Var);
        this.E = t7aVar;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        this.E.collect(null, this);
        return il2.D;
    }
}
