package defpackage;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wo3 extends a2 implements uo3, RandomAccess, Serializable {
    public final Enum[] D;

    public wo3(Enum[] enumArr) {
        enumArr.getClass();
        this.D = enumArr;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) oj0.n0(r3.ordinal(), this.D)) == r3;
    }

    @Override // defpackage.g0
    public final int e() {
        return this.D.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.D;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        fi3.m(ll7.i(i, length, "index: ", ", size: "));
        return null;
    }

    @Override // defpackage.a2, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) oj0.n0(iOrdinal, this.D)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.a2, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) oj0.n0(iOrdinal, this.D)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
