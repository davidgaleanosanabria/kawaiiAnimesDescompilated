package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class il6 extends o2 {
    public final Object D;
    public Object E;
    public final /* synthetic */ jl6 F;

    public il6(jl6 jl6Var, Object obj, Object obj2) {
        this.F = jl6Var;
        this.D = obj;
        this.E = obj2;
    }

    @Override // defpackage.o2, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.D.equals(entry.getKey()) && this.E.equals(entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.D;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.E;
    }

    @Override // defpackage.o2, java.util.Map.Entry
    public final int hashCode() {
        return this.D.hashCode() ^ this.E.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.F.put(this.D, obj);
        this.E = obj;
        return objPut;
    }
}
