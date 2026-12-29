package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class b58 {
    public final i6b a;
    public final List b;
    public final String c;
    public final b58 d;

    public b58(i6b i6bVar, List list, String str) {
        this.a = i6bVar;
        this.b = list;
        this.c = str;
        b58 b58Var = null;
        if (str != null) {
            i6b i6bVarA = i6bVar != null ? i6bVar.a() : null;
            ArrayList arrayList = new ArrayList(f02.a0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i6b i6bVar2 = (i6b) it.next();
                arrayList.add(i6bVar2 != null ? i6bVar2.a() : null);
            }
            b58Var = new b58(i6bVarA, arrayList, null);
        }
        this.d = b58Var;
    }
}
