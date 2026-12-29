package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m36 implements Comparator {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ht E;

    public /* synthetic */ m36(ht htVar, byte b) {
        this.D = b;
        this.E = htVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.D;
        ht htVar = this.E;
        switch (b) {
            case 0:
                return Integer.valueOf(htVar.f(((v36) obj).getKey())).compareTo(Integer.valueOf(htVar.f(((v36) obj2).getKey())));
            case 1:
                return Integer.valueOf(htVar.f(((v36) obj).getKey())).compareTo(Integer.valueOf(htVar.f(((v36) obj2).getKey())));
            case 2:
                return Integer.valueOf(htVar.f(((v36) obj2).getKey())).compareTo(Integer.valueOf(htVar.f(((v36) obj).getKey())));
            default:
                return Integer.valueOf(htVar.f(((v36) obj2).getKey())).compareTo(Integer.valueOf(htVar.f(((v36) obj).getKey())));
        }
    }
}
