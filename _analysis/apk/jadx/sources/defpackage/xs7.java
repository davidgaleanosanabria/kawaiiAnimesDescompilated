package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xs7 extends r3 implements l45 {
    public final /* synthetic */ byte D;
    public final qs7 E;

    public /* synthetic */ xs7(qs7 qs7Var, byte b) {
        this.D = b;
        this.E = qs7Var;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        byte b = this.D;
        qs7 qs7Var = this.E;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = qs7Var.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && qs7Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return qs7Var.containsKey(obj);
        }
    }

    @Override // defpackage.g0
    public final int e() {
        byte b = this.D;
        qs7 qs7Var = this.E;
        switch (b) {
            case 0:
                break;
        }
        return qs7Var.E;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.D;
        qs7 qs7Var = this.E;
        switch (b) {
            case 0:
                exa exaVar = qs7Var.D;
                fxa[] fxaVarArr = new fxa[8];
                for (int i = 0; i < 8; i++) {
                    fxaVarArr[i] = new gxa((byte) 0);
                }
                return new ys7(exaVar, fxaVarArr);
            default:
                exa exaVar2 = qs7Var.D;
                fxa[] fxaVarArr2 = new fxa[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    fxaVarArr2[i2] = new gxa((byte) 1);
                }
                return new ys7(exaVar2, fxaVarArr2);
        }
    }
}
