package defpackage;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pn2 implements Predicate {
    public final /* synthetic */ byte a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return ((File) obj).exists();
            case 1:
                return ((fx8) obj).c == null;
            default:
                return ((fx8) obj).c != null;
        }
    }
}
