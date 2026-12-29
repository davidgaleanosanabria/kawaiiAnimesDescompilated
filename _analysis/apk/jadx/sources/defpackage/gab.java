package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gab {
    public final int a;
    public final dw9 b;
    public final dw9 c;

    public gab(List list, int i, List list2) {
        this.a = i;
        if (!(i >= 0)) {
            p75.a("Capacity must be a positive integer");
        }
        if (!(list.size() + list2.size() <= i)) {
            p75.a("Initial list of undo and redo operations have a size greater than the given capacity.");
        }
        dw9 dw9Var = new dw9();
        dw9Var.addAll(list);
        this.b = dw9Var;
        dw9 dw9Var2 = new dw9();
        dw9Var2.addAll(list2);
        this.c = dw9Var2;
    }
}
