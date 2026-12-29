package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hh5 extends tf9 {
    private final String message;

    private hh5(String str) {
        super(str);
        this.message = str;
    }

    public abstract String getHint();

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public abstract String getShortMessage();

    public /* synthetic */ hh5(String str, fu2 fu2Var) {
        this(str);
    }
}
