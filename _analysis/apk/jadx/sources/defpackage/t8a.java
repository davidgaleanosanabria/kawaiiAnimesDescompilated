package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class t8a implements r8a {
    public static final vo0 G = new vo0((byte) 5);
    public final Object D = new Object();
    public volatile r8a E;
    public Object F;

    public t8a(r8a r8aVar) {
        r8aVar.getClass();
        this.E = r8aVar;
    }

    @Override // defpackage.r8a
    public final Object get() {
        r8a r8aVar = this.E;
        vo0 vo0Var = G;
        if (r8aVar != vo0Var) {
            synchronized (this.D) {
                if (this.E != vo0Var) {
                    Object obj = this.E.get();
                    this.F = obj;
                    this.E = vo0Var;
                    return obj;
                }
            }
        }
        return this.F;
    }

    public final String toString() {
        Object obj = this.E;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == G) {
            obj = "<supplier that returned " + this.F + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
