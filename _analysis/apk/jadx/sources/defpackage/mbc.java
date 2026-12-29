package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mbc implements vw8 {
    public final /* synthetic */ byte D = 2;
    public final Status E;

    public mbc(ecc eccVar, Status status) {
        this.E = status;
        Objects.requireNonNull(eccVar);
    }

    @Override // defpackage.vw8
    public final Status e() {
        byte b = this.D;
        return this.E;
    }

    public mbc(obc obcVar, Status status) {
        this.E = status;
    }

    public mbc(Status status) {
        this.E = status;
    }
}
