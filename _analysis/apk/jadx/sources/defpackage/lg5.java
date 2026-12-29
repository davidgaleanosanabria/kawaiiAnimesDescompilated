package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class lg5 {
    private final List<zg5> content = new ArrayList();

    public final boolean add(zg5 zg5Var) {
        zg5Var.getClass();
        this.content.add(zg5Var);
        return true;
    }

    public final boolean addAll(Collection<? extends zg5> collection) {
        collection.getClass();
        return this.content.addAll(collection);
    }

    public final kg5 build() {
        return new kg5(this.content);
    }
}
