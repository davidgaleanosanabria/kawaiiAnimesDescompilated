package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a46 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ c46 c;

    public a46(c46 c46Var, int i) {
        this.c = c46Var;
        this.a = i;
    }

    public final void a(int i) {
        c46 c46Var = this.c;
        ym0 ym0Var = c46Var.c;
        if (ym0Var == null) {
            return;
        }
        this.b.add(new a68(ym0Var, i, c46Var.b, null));
    }
}
