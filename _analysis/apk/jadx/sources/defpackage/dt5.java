package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dt5 {
    public int a;
    public final String b;
    public final int c;
    public final gt5 d;
    public final ArrayList e;
    public final ArrayList f;

    public dt5(int i, String str, int i2, gt5 gt5Var) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = gt5Var;
        this.e = new ArrayList(1);
        gv6.a.getClass();
        List listA = fv6.a();
        ArrayList arrayList = new ArrayList(f02.a0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((ck5) ((gv6) it.next())).getClass();
            arrayList.add(new kl5());
        }
        this.f = arrayList;
    }
}
