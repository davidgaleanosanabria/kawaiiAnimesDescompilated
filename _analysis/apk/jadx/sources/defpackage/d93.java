package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class d93 extends q1 {
    public final Iterator F;
    public final vd4 G;
    public final HashSet H;

    public d93(Iterator it, vd4 vd4Var) {
        it.getClass();
        this.F = it;
        this.G = vd4Var;
        this.H = new HashSet();
    }

    @Override // defpackage.q1
    public final void a() {
        Object next;
        do {
            Iterator it = this.F;
            if (!it.hasNext()) {
                this.D = (byte) 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.H.add(this.G.invoke(next)));
        this.E = next;
        this.D = (byte) 1;
    }
}
