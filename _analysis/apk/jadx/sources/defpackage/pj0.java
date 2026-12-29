package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class pj0 extends a2 implements RandomAccess {
    public final /* synthetic */ int[] D;

    public pj0(int[] iArr) {
        this.D = iArr;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return oj0.R(this.D, ((Number) obj).intValue());
    }

    @Override // defpackage.g0
    public final int e() {
        return this.D.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return Integer.valueOf(this.D[i]);
    }

    @Override // defpackage.a2, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.D;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (iIntValue == iArr[i]) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.g0, java.util.Collection
    public final boolean isEmpty() {
        return this.D.length == 0;
    }

    @Override // defpackage.a2, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Number) obj).intValue();
            int[] iArr = this.D;
            int length = iArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (iIntValue == iArr[length]) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        }
        return -1;
    }
}
