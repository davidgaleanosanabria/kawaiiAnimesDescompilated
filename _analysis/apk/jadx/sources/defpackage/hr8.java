package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hr8 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ir8 E;

    public /* synthetic */ hr8(ir8 ir8Var, byte b) {
        this.D = b;
        this.E = ir8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        ir8 ir8Var = this.E;
        switch (b) {
            case 0:
                SparseArray sparseArray = ir8Var.h;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((lr8) sparseArray.valueAt(i)).getClass();
                }
                sparseArray.clear();
                break;
            default:
                or8 or8Var = ir8Var.i;
                if (or8Var.Q == ir8Var) {
                    or8Var.j();
                }
                break;
        }
    }
}
