package defpackage;

import java.lang.reflect.Type;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zp8 implements le5 {
    @Override // defpackage.le5
    public dp8 a(dc4 dc4Var) {
        Object next;
        dc4Var.getClass();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (vc5.c(cp8.a(d3b.u(d3b.s(((dp8) next).M))).a(), dc4Var)) {
                return (dp8) next;
            }
        }
        next = null;
        return (dp8) next;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof zp8) && vc5.c(b(), ((zp8) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
