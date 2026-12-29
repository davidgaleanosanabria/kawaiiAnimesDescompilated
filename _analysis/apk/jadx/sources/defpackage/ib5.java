package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ib5 {
    public static final AtomicReferenceFieldUpdater[] a;
    private volatile qj1 acceptHandlerReference;
    private volatile qj1 connectHandlerReference;
    private volatile qj1 readHandlerReference;
    private volatile qj1 writeHandlerReference;

    static {
        nl5 nl5Var;
        ic9.E.getClass();
        ic9[] ic9VarArr = ic9.F;
        ArrayList arrayList = new ArrayList(ic9VarArr.length);
        for (ic9 ic9Var : ic9VarArr) {
            int iOrdinal = ic9Var.ordinal();
            if (iOrdinal == 0) {
                nl5Var = eb5.D;
            } else if (iOrdinal == 1) {
                nl5Var = fb5.D;
            } else if (iOrdinal == 2) {
                nl5Var = gb5.D;
            } else {
                if (iOrdinal != 3) {
                    z02.a();
                    return;
                }
                nl5Var = hb5.D;
            }
            arrayList.add(AtomicReferenceFieldUpdater.newUpdater(ib5.class, qj1.class, nl5Var.getName()));
        }
        a = (AtomicReferenceFieldUpdater[]) arrayList.toArray(new AtomicReferenceFieldUpdater[0]);
    }

    public final String toString() {
        return "R " + this.readHandlerReference + " W " + this.writeHandlerReference + " C " + this.connectHandlerReference + " A " + this.acceptHandlerReference;
    }
}
