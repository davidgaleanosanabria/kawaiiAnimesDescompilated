package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ns8 {
    public static final <T> l87 rememberNavigationEventState(f69 f69Var, ae2 ae2Var, int i) {
        c69 c69Var = new c69(f69Var.c);
        ArrayList arrayList = f69Var.d;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(new c69((b69) arrayList.get(i2)));
        }
        return ms8.rememberNavigationEventState(c69Var, arrayList2, null, ae2Var, 0, 4);
    }
}
