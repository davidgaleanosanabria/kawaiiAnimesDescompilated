package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class nl7 extends a2 implements RandomAccess {
    public final td1[] D;
    public final int[] E;

    public nl7(td1[] td1VarArr, int[] iArr) {
        this.D = td1VarArr;
        this.E = iArr;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof td1) {
            return super.contains((td1) obj);
        }
        return false;
    }

    @Override // defpackage.g0
    public final int e() {
        return this.D.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.D[i];
    }

    @Override // defpackage.a2, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof td1) {
            return super.indexOf((td1) obj);
        }
        return -1;
    }

    @Override // defpackage.a2, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof td1) {
            return super.lastIndexOf((td1) obj);
        }
        return -1;
    }
}
