package defpackage;

import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class h33 {
    private final Map<SerialDescriptor, Map<a, Object>> map = vn2.createMapForCache(16);

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static final class a {
    }

    public final <T> T get(SerialDescriptor serialDescriptor, a aVar) {
        serialDescriptor.getClass();
        aVar.getClass();
        Map<a, Object> map = this.map.get(serialDescriptor);
        T t = map != null ? (T) map.get(aVar) : null;
        if (t == null) {
            return null;
        }
        return t;
    }

    public final <T> T getOrPut(SerialDescriptor serialDescriptor, a aVar, sd4 sd4Var) {
        serialDescriptor.getClass();
        aVar.getClass();
        sd4Var.getClass();
        T t = (T) get(serialDescriptor, aVar);
        if (t != null) {
            return t;
        }
        T t2 = (T) sd4Var.invoke();
        set(serialDescriptor, aVar, t2);
        return t2;
    }

    public final <T> void set(SerialDescriptor serialDescriptor, a aVar, T t) {
        serialDescriptor.getClass();
        aVar.getClass();
        t.getClass();
        Map<SerialDescriptor, Map<a, Object>> map = this.map;
        Map<a, Object> mapCreateMapForCache = map.get(serialDescriptor);
        if (mapCreateMapForCache == null) {
            mapCreateMapForCache = vn2.createMapForCache(2);
            map.put(serialDescriptor, mapCreateMapForCache);
        }
        mapCreateMapForCache.put(aVar, t);
    }
}
