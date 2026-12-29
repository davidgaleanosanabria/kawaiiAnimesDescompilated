package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rl5 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final String a(ql5 ql5Var) {
        ql5Var.getClass();
        ConcurrentHashMap concurrentHashMap = a;
        String str = (String) concurrentHashMap.get(ql5Var);
        if (str != null) {
            return str;
        }
        String name = d3b.u(ql5Var).getName();
        concurrentHashMap.put(ql5Var, name);
        return name;
    }
}
