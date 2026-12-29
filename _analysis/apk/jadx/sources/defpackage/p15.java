package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p15 implements Map.Entry, pm5 {
    public final Map.Entry D;

    public p15(Map.Entry entry) {
        entry.getClass();
        this.D = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return ((q15) this.D.getKey()).a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.D.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        return this.D.setValue(obj);
    }
}
