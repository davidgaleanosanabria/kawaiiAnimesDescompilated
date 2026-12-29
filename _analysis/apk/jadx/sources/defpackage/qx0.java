package defpackage;

import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qx0 {
    public final ArrayList a;
    public boolean b;
    public final CopyOnWriteArrayList c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public qx0(boolean z) {
        this.a = new ArrayList();
        this.b = z;
        this.c = new CopyOnWriteArrayList();
    }

    public final void d(boolean z) {
        this.b = z;
        for (fi7 fi7Var : this.a) {
            fi7Var.i(fi7Var.i && z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx0(Object obj, byte b) {
        this(false);
        this.d = b;
        this.e = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qx0(vd4 vd4Var) {
        this(true);
        this.d = (byte) 2;
        this.e = vd4Var;
    }

    public final void a() {
    }

    public final void b(kx0 kx0Var) {
    }

    public final void c(kx0 kx0Var) {
    }
}
