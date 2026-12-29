package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class qq2 extends IOException {
    public final int D;

    public qq2(int i) {
        this.D = i;
    }

    public qq2(Exception exc, int i) {
        super(exc);
        this.D = i;
    }

    public qq2(String str, int i) {
        super(str);
        this.D = i;
    }

    public qq2(String str, Exception exc, int i) {
        super(str, exc);
        this.D = i;
    }
}
