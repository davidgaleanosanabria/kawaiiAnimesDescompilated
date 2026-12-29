package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class n3a extends IOException {
    public final jr3 D;

    public n3a(jr3 jr3Var) {
        super("stream was reset: " + jr3Var);
        this.D = jr3Var;
    }
}
