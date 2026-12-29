package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class irc implements vw8 {
    public final Status D;
    public final th0 E;
    public final String F;
    public final String G;
    public final boolean H;

    public irc(Status status, th0 th0Var, String str, String str2, boolean z) {
        this.D = status;
        this.E = th0Var;
        this.F = str;
        this.G = str2;
        this.H = z;
    }

    @Override // defpackage.vw8
    public final Status e() {
        return this.D;
    }
}
