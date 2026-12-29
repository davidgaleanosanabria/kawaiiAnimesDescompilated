package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ua6 {
    public static final qa6 a = new qa6();
    public static final sa6 b = new sa6();

    public void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) xcb.h(obj, j);
        if (list instanceof a66) {
            objUnmodifiableList = ((a66) list).c();
        } else {
            if (qa6.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof q88) && (list instanceof qb5)) {
                d3 d3Var = (d3) ((qb5) list);
                boolean z = d3Var.D;
                if (z && z) {
                    d3Var.D = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        xcb.o(j, obj, objUnmodifiableList);
    }

    public void b(long j, Object obj, Object obj2) {
        List list = (List) xcb.h(obj2, j);
        List listD = qa6.d(list.size(), j, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        xcb.o(j, obj, list);
    }

    public List c(Object obj, long j) {
        return qa6.d(10, j, obj);
    }
}
