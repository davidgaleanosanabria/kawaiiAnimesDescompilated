package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kz6 extends p81 {
    public final long F;
    public final ArrayList G;
    public final ArrayList H;

    public kz6(int i, long j) {
        super(i);
        this.F = j;
        this.G = new ArrayList();
        this.H = new ArrayList();
    }

    public final kz6 d(int i) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            kz6 kz6Var = (kz6) arrayList.get(i2);
            if (kz6Var.E == i) {
                return kz6Var;
            }
        }
        return null;
    }

    public final lz6 e(int i) {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            lz6 lz6Var = (lz6) arrayList.get(i2);
            if (lz6Var.E == i) {
                return lz6Var;
            }
        }
        return null;
    }

    @Override // defpackage.p81
    public final String toString() {
        return p81.b(this.E) + " leaves: " + Arrays.toString(this.G.toArray()) + " containers: " + Arrays.toString(this.H.toArray());
    }
}
