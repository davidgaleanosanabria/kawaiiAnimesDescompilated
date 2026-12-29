package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jaa extends oj2 implements re4 {
    private final int arity;

    public jaa(int i, mj2 mj2Var) {
        super(mj2Var);
        this.arity = i;
    }

    @Override // defpackage.re4
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.wz0
    public String toString() {
        return getCompletion() == null ? pq8.a.j(this) : super.toString();
    }
}
