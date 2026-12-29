package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface gn6 {
    default int a(oc5 oc5Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new wv2((cn6) list.get(i2), pc5.E, sc5.D, b));
        }
        return b(new bd5(oc5Var, oc5Var.getLayoutDirection()), arrayList, yg2.b(0, 0, 0, i, 7)).b();
    }

    hn6 b(kn6 kn6Var, List list, long j);

    default int c(oc5 oc5Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new wv2((cn6) list.get(i2), pc5.D, sc5.D, b));
        }
        return b(new bd5(oc5Var, oc5Var.getLayoutDirection()), arrayList, yg2.b(0, 0, 0, i, 7)).b();
    }

    default int d(oc5 oc5Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new wv2((cn6) list.get(i2), pc5.E, sc5.E, b));
        }
        return b(new bd5(oc5Var, oc5Var.getLayoutDirection()), arrayList, yg2.b(0, i, 0, 0, 13)).a();
    }

    default int e(oc5 oc5Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new wv2((cn6) list.get(i2), pc5.D, sc5.E, b));
        }
        return b(new bd5(oc5Var, oc5Var.getLayoutDirection()), arrayList, yg2.b(0, i, 0, 0, 13)).a();
    }
}
