package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xa3 implements ji8 {
    public static final Object F = new Object();
    public volatile ji8 D;
    public volatile Object E;

    public static ji8 a(ji8 ji8Var) {
        if (ji8Var instanceof xa3) {
            return ji8Var;
        }
        xa3 xa3Var = new xa3();
        xa3Var.E = F;
        xa3Var.D = ji8Var;
        return xa3Var;
    }

    @Override // defpackage.ii8
    public final Object get() {
        Object obj;
        Object obj2 = this.E;
        Object obj3 = F;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.E;
            if (obj == obj3) {
                obj = this.D.get();
                Object obj4 = this.E;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.E = obj;
                this.D = null;
            }
        }
        return obj;
    }
}
