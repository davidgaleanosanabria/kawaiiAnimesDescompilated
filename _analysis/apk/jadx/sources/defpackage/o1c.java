package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1c implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ tda E;

    public /* synthetic */ o1c(tda tdaVar, byte b) {
        this.D = b;
        this.E = tdaVar;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        byte b = this.D;
        tda tdaVar = this.E;
        switch (b) {
            case 0:
                tdaVar.b(new IOException("TIMEOUT"));
                break;
            default:
                wdc.d.a("get checkbox consent timed out", new Object[0]);
                tdaVar.c(Boolean.FALSE);
                break;
        }
    }
}
