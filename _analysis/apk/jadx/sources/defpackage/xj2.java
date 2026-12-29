package defpackage;

import java.util.HashMap;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xj2 {
    public static final /* synthetic */ long a = tj0.a.objectFieldOffset(xj2.class.getDeclaredField("current"));
    private volatile /* synthetic */ Object current = km3.D;

    public final Object a(Object obj, rq3 rq3Var) {
        xj2 xj2Var;
        while (true) {
            Map map = (Map) this.current;
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                return obj2;
            }
            HashMap map2 = new HashMap(map);
            Object objInvoke = rq3Var.invoke(obj);
            map2.put(obj, objInvoke);
            while (true) {
                Unsafe unsafe = tj0.a;
                long j = a;
                xj2Var = this;
                if (unsafe.compareAndSwapObject(xj2Var, j, map, map2)) {
                    return objInvoke;
                }
                if (unsafe.getObjectVolatile(xj2Var, j) != map) {
                    break;
                }
                this = xj2Var;
            }
            this = xj2Var;
        }
    }

    public final Object b(qs3 qs3Var) {
        return ((Map) this.current).get(qs3Var);
    }
}
