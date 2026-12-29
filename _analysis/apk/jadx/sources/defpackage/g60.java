package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g60 implements x0a {
    public final q5b D;
    public final sp7 E;
    public l60 F;
    public long G;
    public long H;
    public boolean I;

    public g60(q5b q5bVar, Object obj, l60 l60Var, long j, long j2, boolean z) {
        l60 l60VarM;
        this.D = q5bVar;
        this.E = bw9.a(obj);
        if (l60Var != null) {
            l60VarM = fpc.m(l60Var);
        } else {
            l60VarM = (l60) ((r5b) q5bVar).a.invoke(obj);
            l60VarM.d();
        }
        this.F = l60VarM;
        this.G = j;
        this.H = j2;
        this.I = z;
    }

    public final Object b() {
        return ((r5b) this.D).b.invoke(this.F);
    }

    @Override // defpackage.x0a
    public final Object getValue() {
        return this.E.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.E.getValue() + ", velocity=" + b() + ", isRunning=" + this.I + ", lastFrameTimeNanos=" + this.G + ", finishedTimeNanos=" + this.H + ")";
    }

    public /* synthetic */ g60(q5b q5bVar, Object obj, l60 l60Var, int i) {
        this(q5bVar, obj, (i & 4) != 0 ? null : l60Var, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
