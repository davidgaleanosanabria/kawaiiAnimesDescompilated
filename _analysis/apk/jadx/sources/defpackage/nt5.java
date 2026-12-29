package defpackage;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nt5 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public static au a(String str) throws GeneralSecurityException {
        boolean zStartsWith;
        for (au auVar : a) {
            synchronized (auVar) {
                zStartsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (zStartsWith) {
                return auVar;
            }
        }
        throw new GeneralSecurityException(ll7.n("No KMS client does support: ", str));
    }
}
