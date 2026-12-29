package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class una extends CancellationException implements yj2 {
    public final transient vna D;

    public una(String str, vna vnaVar) {
        super(str);
        this.D = vnaVar;
    }

    @Override // defpackage.yj2
    public final Throwable a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        una unaVar = new una(message, this.D);
        unaVar.initCause(this);
        return unaVar;
    }
}
