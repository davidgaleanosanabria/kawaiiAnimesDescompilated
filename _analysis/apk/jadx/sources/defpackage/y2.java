package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y2 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Collection E;

    public /* synthetic */ y2(Collection collection, byte b) {
        this.D = b;
        this.E = collection;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        boolean zContains;
        byte b = this.D;
        Collection<?> collection = this.E;
        switch (b) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            default:
                zContains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
