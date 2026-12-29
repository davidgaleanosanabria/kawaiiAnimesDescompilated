package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xhc implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ dic E;

    public xhc(dic dicVar, byte b) {
        this.D = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(dicVar);
                this.E = dicVar;
                break;
            default:
                Objects.requireNonNull(dicVar);
                this.E = dicVar;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        dic dicVar = this.E;
        switch (b) {
            case 0:
                dicVar.H = dicVar.M;
                break;
            default:
                dicVar.M = null;
                break;
        }
    }
}
