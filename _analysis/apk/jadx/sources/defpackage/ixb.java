package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ixb {
    public static final ixb b;
    public zn7 a;

    static {
        ixb ixbVar = new ixb();
        ixbVar.a = null;
        b = ixbVar;
    }

    public static zn7 a(Context context) {
        zn7 zn7Var;
        ixb ixbVar = b;
        synchronized (ixbVar) {
            zn7Var = ixbVar.a;
            if (zn7Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zn7Var = new zn7(context, (byte) 0);
                ixbVar.a = zn7Var;
            }
        }
        return zn7Var;
    }
}
