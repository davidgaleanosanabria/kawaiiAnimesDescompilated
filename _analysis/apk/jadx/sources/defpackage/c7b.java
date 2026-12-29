package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c7b {
    public static final c7b d = new c7b(im3.D, km3.D, null);
    public final List a;
    public final Map b;
    public final c7b c;

    public c7b(List list, Map map, c7b c7bVar) {
        this.a = list;
        this.b = map;
        this.c = c7bVar;
    }

    public final nn5 a(int i) {
        nn5 nn5Var = (nn5) this.b.get(Integer.valueOf(i));
        if (nn5Var != null) {
            return nn5Var;
        }
        c7b c7bVar = this.c;
        if (c7bVar != null) {
            return c7bVar.a(i);
        }
        return null;
    }
}
