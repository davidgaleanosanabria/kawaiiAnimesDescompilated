package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class yl8 extends oj2 {
    public Iterator D;
    public /* synthetic */ Object E;
    public final /* synthetic */ zl8 F;
    public int G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl8(zl8 zl8Var, oj2 oj2Var) {
        super(oj2Var);
        this.F = zl8Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.a(this);
    }
}
