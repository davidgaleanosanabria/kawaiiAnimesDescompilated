package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hq4 extends iq4 {
    public static final hq4 n;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final wb4 i;
    public final List j;
    public final Map k;
    public final List l;
    public final b85 m;

    static {
        List list = Collections.EMPTY_LIST;
        n = new hq4("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list, null);
    }

    public hq4(String str, List list, List list2, List list3, List list4, List list5, List list6, wb4 wb4Var, List list7, boolean z, Map map, List list8, b85 b85Var) {
        super(str, z, list);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list2.size(); i++) {
            Uri uri = ((gq4) list2.get(i)).a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(arrayList, list3);
        b(arrayList, list4);
        b(arrayList, list5);
        b(arrayList, list6);
        this.d = Collections.unmodifiableList(arrayList);
        this.e = Collections.unmodifiableList(list2);
        this.f = Collections.unmodifiableList(list3);
        this.g = Collections.unmodifiableList(list4);
        this.h = Collections.unmodifiableList(list5);
        Collections.unmodifiableList(list6);
        this.i = wb4Var;
        this.j = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.k = Collections.unmodifiableMap(map);
        this.l = Collections.unmodifiableList(list8);
        this.m = b85Var;
    }

    public static void b(ArrayList arrayList, List list) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = ((fq4) list.get(i)).a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(List list, int i, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                j3a j3aVar = (j3a) list2.get(i3);
                if (j3aVar.E == i && j3aVar.F == i2) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.iq4
    public final Object a(List list) {
        ArrayList arrayListC = c(this.e, 0, list);
        List list2 = Collections.EMPTY_LIST;
        return new hq4(this.a, this.b, arrayListC, list2, c(this.g, 1, list), c(this.h, 2, list), list2, this.i, this.j, this.c, this.k, this.l, this.m);
    }
}
