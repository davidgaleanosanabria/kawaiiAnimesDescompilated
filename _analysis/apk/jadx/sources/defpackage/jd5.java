package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jd5 extends IOException {
    public s2 D;

    public jd5(String str) {
        super(str);
        this.D = null;
    }

    public static jd5 a() {
        return new jd5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
