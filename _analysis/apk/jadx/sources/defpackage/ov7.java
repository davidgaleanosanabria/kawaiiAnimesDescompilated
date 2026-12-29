package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ov7 extends CancellationException {
    public final /* synthetic */ byte D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov7(String str, byte b) {
        super(str);
        this.D = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.D) {
            case 0:
                setStackTrace(sm2.b);
                break;
            default:
                setStackTrace(no2.e);
                break;
        }
        return this;
    }
}
