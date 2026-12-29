package defpackage;

import com.darkdeveloper.kawaiianimes.data.session.b;

/* JADX INFO: loaded from: classes.dex */
public final class b49 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ b F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b49(b bVar, mj2 mj2Var) {
        super(mj2Var);
        this.F = bVar;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.emit(null, this);
    }
}
