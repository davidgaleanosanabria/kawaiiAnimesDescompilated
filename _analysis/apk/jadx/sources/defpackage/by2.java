package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class by2 extends aua {
    public static final by2 G = new by2(new ay2());
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final SparseArray E;
    public final SparseBooleanArray F;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    static {
        String str = iib.a;
    }

    public by2(ay2 ay2Var) {
        super(ay2Var);
        this.x = ay2Var.x;
        this.y = ay2Var.y;
        this.z = ay2Var.z;
        this.A = ay2Var.A;
        this.B = ay2Var.B;
        this.C = ay2Var.C;
        this.D = ay2Var.D;
        this.E = ay2Var.E;
        this.F = ay2Var.F;
    }

    @Override // defpackage.aua
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && by2.class == obj.getClass()) {
            by2 by2Var = (by2) obj;
            if (super.equals(by2Var) && this.x == by2Var.x && this.y == by2Var.y && this.z == by2Var.z && this.A == by2Var.A && this.B == by2Var.B && this.C == by2Var.C && this.D == by2Var.D) {
                SparseBooleanArray sparseBooleanArray = by2Var.F;
                SparseBooleanArray sparseBooleanArray2 = this.F;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i = 0; i < size; i++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = by2Var.E;
                    SparseArray sparseArray2 = this.E;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i2 = 0; i2 < size2; i2++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i2));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i2);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        uta utaVar = (uta) entry.getKey();
                                        if (!map2.containsKey(utaVar) || !Objects.equals(entry.getValue(), map2.get(utaVar))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.aua
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.x ? 1 : 0)) * 961) + (this.y ? 1 : 0)) * 961) + (this.z ? 1 : 0)) * 28629151) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 961) + (this.D ? 1 : 0)) * 31;
    }
}
