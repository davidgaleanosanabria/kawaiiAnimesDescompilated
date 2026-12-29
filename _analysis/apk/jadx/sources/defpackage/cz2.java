package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz2 implements pw9 {
    public final bz2 a;
    public pw9 b;

    public cz2(bz2 bz2Var) {
        this.a = bz2Var;
    }

    @Override // defpackage.pw9
    public final boolean a() {
        return true;
    }

    @Override // defpackage.pw9
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.b(sSLSocket);
    }

    @Override // defpackage.pw9
    public final String c(SSLSocket sSLSocket) {
        pw9 pw9VarE = e(sSLSocket);
        if (pw9VarE != null) {
            return pw9VarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.pw9
    public final void d(SSLSocket sSLSocket, String str, List list, td1 td1Var) {
        pw9 pw9VarE = e(sSLSocket);
        if (pw9VarE != null) {
            pw9VarE.d(sSLSocket, str, list, td1Var);
        }
    }

    public final synchronized pw9 e(SSLSocket sSLSocket) {
        if (this.b == null && this.a.b(sSLSocket)) {
            this.b = this.a.e(sSLSocket);
        }
        return this.b;
    }
}
