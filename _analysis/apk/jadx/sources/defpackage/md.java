package defpackage;

import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class md {
    public static final md c;
    public static final md d;
    public static final md e;
    public static final md f;
    public static final md g;
    public static final md h;
    public static final md i;
    public static final md j;
    public static final md k;
    public static final md l;
    public static final md m;
    public final /* synthetic */ byte a;
    public final String b;

    static {
        byte b = 0;
        c = new md("TINK", b);
        d = new md("CRUNCHY", b);
        e = new md("NO_PREFIX", b);
        byte b2 = 1;
        f = new md("SHA1", b2);
        g = new md("SHA224", b2);
        h = new md("SHA256", b2);
        i = new md("SHA384", b2);
        j = new md("SHA512", b2);
        byte b3 = 2;
        k = new md("TINK", b3);
        l = new md("CRUNCHY", b3);
        m = new md("NO_PREFIX", b3);
    }

    public md(Object obj, String str) {
        this.a = (byte) 3;
        this.b = str;
    }

    public final String toString() {
        boolean zContainsAlias;
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return str;
            default:
                StringBuilder sb = new StringBuilder("MasterKey{keyAlias=");
                sb.append(str);
                sb.append(", isKeyStoreBacked=");
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    zContainsAlias = keyStore.containsAlias(str);
                    break;
                } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
                    zContainsAlias = false;
                }
                return ll7.p("}", sb, zContainsAlias);
        }
    }

    public /* synthetic */ md(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
