package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class ox1 extends IllegalStateException {
    public final /* synthetic */ byte D;

    public ox1(uy4 uy4Var, String str) {
        this.D = (byte) 8;
        uy4Var.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder("Bad response: ");
        sb.append(uy4Var);
        sb.append(". Text: \"");
        super(hb6.l(sb, str, s1.STRING));
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        switch (this.D) {
            case 0:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox1(String str, Throwable th, byte b) {
        super(str, th);
        this.D = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox1(String str, boolean z) {
        super(str);
        this.D = (byte) 6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox1(byte b) {
        super("Solo usuarios Premium pueden descargar");
        this.D = b;
        switch (b) {
            case 7:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox1(String str, byte b) {
        super(str);
        this.D = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox1(String str, Throwable th) {
        super("Concurrent " + str + " attempts", th);
        this.D = (byte) 2;
        str.getClass();
    }
}
