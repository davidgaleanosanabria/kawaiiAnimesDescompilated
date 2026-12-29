package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ij1 implements g94 {
    public static final ij1 a = new ij1();
    public static Boolean b;

    @Override // defpackage.g94
    public final boolean a() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw hb6.e("canFocus is read before it is written");
    }

    @Override // defpackage.g94
    public final void d(boolean z) {
        b = Boolean.valueOf(z);
    }
}
