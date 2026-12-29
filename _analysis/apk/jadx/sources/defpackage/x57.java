package defpackage;

import com.darkdeveloper.kawaiianimes.utils.NativeProtectionBridgeV30;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x57 {
    public static final boolean a;

    static {
        Object tw8Var;
        try {
            System.loadLibrary("protection");
            tw8Var = Boolean.valueOf(NativeProtectionBridgeV30.INSTANCE.confirmRuntimeV30(5116045944381L) == 2501677203856L);
        } catch (Throwable th) {
            tw8Var = new tw8(th);
        }
        Object obj = Boolean.FALSE;
        if (tw8Var instanceof tw8) {
            tw8Var = obj;
        }
        a = ((Boolean) tw8Var).booleanValue();
    }
}
