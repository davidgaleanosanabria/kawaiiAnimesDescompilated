package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class gq7 extends IOException {
    public final boolean D;
    public final byte E;

    /* JADX WARN: Multi-variable type inference failed */
    public gq7(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.D = z;
        this.E = i;
    }

    public static gq7 a(String str, Exception exc) {
        return new gq7(str, exc, true, 1);
    }

    public static gq7 b(String str) {
        return new gq7(str, null, true, 4);
    }

    public static gq7 c(String str) {
        return new gq7(str, null, true, 8);
    }

    public static gq7 d(String str) {
        return new gq7(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.D);
        sb.append(", dataType=");
        return rz1.l(sb, this.E, "}");
    }
}
