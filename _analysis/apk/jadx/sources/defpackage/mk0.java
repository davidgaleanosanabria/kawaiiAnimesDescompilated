package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mk0 extends oj2 {
    public List D;
    public ma4 E;
    public int F;
    public int G;
    public /* synthetic */ Object H;
    public final /* synthetic */ nk0 I;
    public int J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk0(nk0 nk0Var, oj2 oj2Var) {
        super(oj2Var);
        this.I = nk0Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.H = obj;
        this.J |= Integer.MIN_VALUE;
        return this.I.b(this);
    }
}
