package defpackage;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx8 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ cx8(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        fx8 fx8Var = (fx8) obj;
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return fx8Var.d.equals(this.b);
    }
}
