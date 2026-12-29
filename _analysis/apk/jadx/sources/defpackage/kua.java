package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kua {
    public boolean f;
    public final long a = Thread.currentThread().getId();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final LinkedHashSet d = new LinkedHashSet();
    public final LinkedHashSet e = new LinkedHashSet();
    public boolean g = true;

    public final void a() {
        if (this.a != Thread.currentThread().getId()) {
            fi3.n("Transaction objects (`TransactionWithReturn` and `TransactionWithoutReturn`) must be used\nonly within the transaction lambda scope.");
            return;
        }
        boolean z = this.f && this.g;
        d10 d10Var = (d10) this;
        f10 f10Var = d10Var.i;
        kua kuaVar = d10Var.h;
        if (kuaVar == null) {
            if (z) {
                f10Var.k().setTransactionSuccessful();
                f10Var.k().endTransaction();
            } else {
                f10Var.k().endTransaction();
            }
        }
        f10Var.E.set(kuaVar);
        fk8.a.getClass();
    }
}
