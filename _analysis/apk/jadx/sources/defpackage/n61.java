package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class n61 implements pw9 {
    public static final l61 a = new l61();
    public static final boolean b;

    static {
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, m61.class.getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        b = z;
    }

    @Override // defpackage.pw9
    public final boolean a() {
        return b;
    }

    @Override // defpackage.pw9
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.pw9
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.pw9
    public final void d(SSLSocket sSLSocket, String str, List list, td1 td1Var) {
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            ku7 ku7Var = ku7.a;
            parameters.setApplicationProtocols((String[]) fj4.f(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
