package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vs7 implements Iterator, mm5 {
    public final /* synthetic */ byte D = 0;
    public final Object E;

    public vs7(ss7 ss7Var) {
        fxa[] fxaVarArr = new fxa[8];
        for (int i = 0; i < 8; i++) {
            fxaVarArr[i] = new hxa(this);
        }
        this.E = new ts7(ss7Var, fxaVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                return ((ts7) obj).F;
            default:
                return ((x1) obj).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                return (Map.Entry) ((ts7) obj).next();
            default:
                return ((x1) obj).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.D) {
            case 0:
                ((ts7) this.E).remove();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public vs7(Object[] objArr) {
        objArr.getClass();
        this.E = new x1(objArr);
    }
}
