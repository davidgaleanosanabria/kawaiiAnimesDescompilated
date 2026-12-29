package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ys5 implements rs5 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList(0);
    public final ArrayList d;

    public ys5() {
        gv6.a.getClass();
        List listA = fv6.a();
        ArrayList arrayList = new ArrayList(f02.a0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((ck5) ((gv6) it.next())).getClass();
            arrayList.add(new hk5());
        }
        this.d = arrayList;
    }

    @Override // defpackage.rs5
    public final ArrayList a() {
        return this.b;
    }

    @Override // defpackage.rs5
    public final ArrayList b() {
        return this.a;
    }

    @Override // defpackage.rs5
    public final ArrayList c() {
        return this.c;
    }
}
