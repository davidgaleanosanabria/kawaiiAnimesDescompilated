package defpackage;

import android.app.Application;
import android.content.Context;
import java.lang.ref.WeakReference;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class by1 {
    public static WeakReference a;
    public static Context b;
    public static Application c;
    public static String d;
    public static String e;

    static {
        new X500Principal("CN=Android Debug,O=Android,C=US");
    }
}
