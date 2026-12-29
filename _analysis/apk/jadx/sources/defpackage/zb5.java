package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zb5 {
    static final /* synthetic */ zb5 $$INSTANCE = new zb5();

    private zb5() {
    }

    public final void doWriteEscaping(String str, ie4 ie4Var) {
        str.getClass();
        ie4Var.getClass();
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < w4a.getESCAPE_STRINGS().length && w4a.getESCAPE_STRINGS()[cCharAt] != null) {
                ie4Var.invoke(str, Integer.valueOf(i), Integer.valueOf(i2));
                String str2 = w4a.getESCAPE_STRINGS()[cCharAt];
                str2.getClass();
                ie4Var.invoke(str2, 0, Integer.valueOf(str2.length()));
                i = i2 + 1;
            }
        }
        ie4Var.invoke(str, Integer.valueOf(i), Integer.valueOf(str.length()));
    }
}
