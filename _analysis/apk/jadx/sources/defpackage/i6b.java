package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class i6b {
    public final LinkedHashMap a;

    public i6b(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public final i6b a() {
        LinkedHashMap linkedHashMap = this.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ql6.p0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            qf5 qf5Var = (qf5) entry.getValue();
            linkedHashMap2.put(key, new qf5(qf5Var.a, qf5Var.b, qf5Var.c, true, true));
        }
        return new i6b(linkedHashMap2);
    }
}
