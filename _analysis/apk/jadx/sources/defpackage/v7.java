package defpackage;

import android.net.DnsResolver;
import android.net.DnsResolver$Callback;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v7 implements DnsResolver$Callback {
    public final /* synthetic */ vd4 a;

    public v7(vd4 vd4Var) {
        this.a = vd4Var;
    }

    public final void onAnswer(Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        this.a.invoke(bArr);
    }

    public final void onError(DnsResolver.DnsException dnsException) {
        dnsException.getClass();
        this.a.invoke(null);
    }
}
