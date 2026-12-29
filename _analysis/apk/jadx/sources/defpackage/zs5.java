package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zs5 {
    public static final /* synthetic */ kn5[] q = {new w27(zs5.class, "_hasSetter", "get_hasSetter()Z", 0), new w27(zs5.class, "_hasGetter", "get_hasGetter()Z", 0)};
    public int a;
    public final String b;
    public final at5 c;
    public final at5 d;
    public final ArrayList e;
    public bt5 f;
    public final ArrayList g;
    public final ArrayList h;
    public ft5 i;
    public bt5 j;
    public final ArrayList k;
    public final LinkedHashMap l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;

    public zs5(int i, int i2, int i3, String str) {
        int i4;
        str.getClass();
        this.a = i;
        this.b = str;
        q34 q34Var = v34.C;
        q34Var.getClass();
        m34 m34Var = new m34(q34Var, 1);
        j34 j34Var = j34.D;
        int i5 = m34Var.b;
        if (i5 != 1 || (i4 = m34Var.c) != 1) {
            nb9.g(hb6.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", m34Var, " was passed"));
            throw null;
        }
        q34 q34Var2 = v34.B;
        q34Var2.getClass();
        m34 m34Var2 = new m34(q34Var2, 1);
        if (m34Var2.b != 1 || m34Var2.c != 1) {
            nb9.g(hb6.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", m34Var2, " was passed"));
            throw null;
        }
        int i6 = 1 << m34Var2.a;
        at5 at5Var = new at5(i2);
        kn5[] kn5VarArr = q;
        kn5VarArr[1].getClass();
        j34Var.set(this, Integer.valueOf(this.a | i6));
        this.c = at5Var;
        kn5VarArr[0].getClass();
        this.d = ((((Number) j34Var.get(this)).intValue() >>> m34Var.a) & ((1 << i5) - 1)) == i4 ? new at5(i3) : null;
        this.e = new ArrayList(0);
        this.g = new ArrayList(0);
        new ArrayList(0);
        this.h = new ArrayList();
        this.k = new ArrayList(0);
        this.l = new LinkedHashMap(0);
        this.m = new ArrayList(0);
        this.n = new ArrayList(0);
        this.o = new ArrayList(0);
        gv6.a.getClass();
        List listA = fv6.a();
        ArrayList arrayList = new ArrayList(f02.a0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((ck5) ((gv6) it.next())).getClass();
            arrayList.add(new lk5());
        }
        this.p = arrayList;
    }
}
