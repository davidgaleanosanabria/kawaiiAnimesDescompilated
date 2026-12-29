package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class lx4 extends uw2 {
    @Override // defpackage.uw2
    public final Object b(Object obj) {
        ko4 ko4Var = (ko4) obj;
        ArrayList arrayList = ko4Var.a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            nx4.a.O((int[]) it.next());
        }
        arrayList.clear();
        return ko4Var;
    }

    @Override // defpackage.uw2
    public final Object d() {
        ko4 ko4Var = new ko4();
        ko4Var.a = new ArrayList();
        return ko4Var;
    }
}
