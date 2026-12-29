package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qg2 implements bz2 {
    @Override // defpackage.bz2
    public final boolean b(SSLSocket sSLSocket) {
        return sg2.b && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.bz2
    public final pw9 e(SSLSocket sSLSocket) {
        return new sg2();
    }
}
