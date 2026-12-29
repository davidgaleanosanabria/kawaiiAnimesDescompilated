package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wh {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public final void a(qd1 qd1Var, d9 d9Var) {
        d9Var.getClass();
        this.a.put(qd1Var, d9Var);
    }

    public final void b(String str, qd1 qd1Var) {
        Object objPutIfAbsent;
        str.getClass();
        ConcurrentHashMap concurrentHashMap = this.b;
        Object arrayList = concurrentHashMap.get(str);
        if (arrayList == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (arrayList = new ArrayList()))) != null) {
            arrayList = objPutIfAbsent;
        }
        ((List) arrayList).add(qd1Var);
    }

    public final d9 c(qd1 qd1Var) {
        qd1Var.getClass();
        return (d9) this.a.get(qd1Var);
    }
}
