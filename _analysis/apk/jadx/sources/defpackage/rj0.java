package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class rj0 implements ye9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ rj0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.ye9
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new x1((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return new ea6(this);
            case 3:
                return m61.v((ge4) obj);
            case 4:
                return (Iterator) obj;
            case 5:
                return new ef9(obj, (byte) 0);
            case 6:
                Iterator it = ((e93) obj).iterator();
                it.getClass();
                return !it.hasNext() ? hm3.D : m61.v(new ht9(20, 20, it, null));
            case 7:
                return new da6((CharSequence) obj);
            default:
                return new zg4(this);
        }
    }
}
