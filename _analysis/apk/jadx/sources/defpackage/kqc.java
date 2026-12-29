package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kqc {
    public static final ij0 a = new ij0(0);

    public static synchronized void a() {
        ij0 ij0Var = a;
        Iterator it = ((gj0) ij0Var.values()).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            throw null;
        }
        ij0Var.clear();
    }
}
