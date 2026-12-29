package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p24 extends oj2 {
    public LinkedHashMap D;
    public Iterator E;
    public ij9 F;
    public LinkedHashMap G;
    public Object H;
    public /* synthetic */ Object I;
    public final /* synthetic */ q24 J;
    public int K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(q24 q24Var, mj2 mj2Var) {
        super(mj2Var);
        this.J = q24Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.I = obj;
        this.K |= Integer.MIN_VALUE;
        return this.J.b(this);
    }
}
