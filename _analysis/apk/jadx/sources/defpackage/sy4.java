package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sy4 extends IOException implements yj2 {
    public final String D;
    public final Long E;

    public sy4(String str, Long l, Throwable th) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Request timeout has expired [url=");
        sb.append(str);
        sb.append(", request_timeout=");
        sb.append(l == null ? "unknown" : l);
        sb.append(" ms]");
        super(sb.toString(), th);
        this.D = str;
        this.E = l;
    }

    @Override // defpackage.yj2
    public final Throwable a() {
        return new sy4(this.D, this.E, getCause());
    }
}
