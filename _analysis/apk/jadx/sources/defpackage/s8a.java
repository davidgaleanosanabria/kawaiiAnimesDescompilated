package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s8a implements r8a, Serializable {
    public final transient Object D = new Object();
    public final r8a E;
    public volatile transient boolean F;
    public transient Object G;

    public s8a(r8a r8aVar) {
        r8aVar.getClass();
        this.E = r8aVar;
    }

    @Override // defpackage.r8a
    public final Object get() {
        if (!this.F) {
            synchronized (this.D) {
                if (!this.F) {
                    Object obj = this.E.get();
                    this.G = obj;
                    this.F = true;
                    return obj;
                }
            }
        }
        return this.G;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.F) {
            obj = "<supplier that returned " + this.G + ">";
        } else {
            obj = this.E;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
