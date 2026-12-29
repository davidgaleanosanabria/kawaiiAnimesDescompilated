package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class va6 {
    public static final ra6 a = new ra6();
    public static final ta6 b = new ta6();

    public void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) wcb.j(obj, j);
        if (list instanceof z56) {
            objUnmodifiableList = ((z56) list).c();
        } else {
            if (ra6.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof p88) && (list instanceof pb5)) {
                c3 c3Var = (c3) ((pb5) list);
                if (c3Var.D) {
                    c3Var.D = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        wcb.q(j, obj, objUnmodifiableList);
    }

    public void b(long j, Object obj, Object obj2) {
        List list = (List) wcb.j(obj2, j);
        List listD = ra6.d(list.size(), j, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        wcb.q(j, obj, list);
    }

    public List c(Object obj, long j) {
        return ra6.d(10, j, obj);
    }
}
