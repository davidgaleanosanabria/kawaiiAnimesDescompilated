package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class thc implements vw8 {
    public final nhc D;

    public thc(nhc nhcVar) {
        this.D = nhcVar;
    }

    @Override // defpackage.vw8
    public final Status e() {
        return Status.H;
    }

    public final String toString() {
        nhc nhcVar = this.D;
        c6c.l(nhcVar);
        return "OptInOptionsResultImpl[" + (nhcVar.D == 1) + "]";
    }
}
