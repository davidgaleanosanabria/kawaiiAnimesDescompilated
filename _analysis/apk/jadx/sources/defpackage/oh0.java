package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class oh0 extends Exception {
    public final /* synthetic */ byte D;

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.D) {
            case 21:
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh0(String str, byte b) {
        super(str);
        this.D = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh0(String str, Throwable th, byte b) {
        super(str, th);
        this.D = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh0(Throwable th, byte b) {
        super(th);
        this.D = b;
    }
}
