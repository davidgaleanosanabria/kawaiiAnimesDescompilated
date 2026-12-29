package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sg2 implements pw9 {
    public static final qg2 a = new qg2();
    public static final boolean b;

    static {
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, rg2.class.getClassLoader());
            if (Conscrypt.isAvailable() && rg2.a()) {
                z = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        b = z;
    }

    @Override // defpackage.pw9
    public final boolean a() {
        return b;
    }

    @Override // defpackage.pw9
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.pw9
    public final String c(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.pw9
    public final void d(SSLSocket sSLSocket, String str, List list, td1 td1Var) {
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ku7 ku7Var = ku7.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) fj4.f(list).toArray(new String[0]));
        }
    }
}
