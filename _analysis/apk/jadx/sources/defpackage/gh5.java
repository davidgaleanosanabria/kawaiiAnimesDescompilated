package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class gh5 extends hh5 {
    private final String classSerialName;
    private final String hint;
    private final String shortMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh5(String str, String str2, String str3) {
        super(ih5.formatEncodingException(str, str3), null);
        str.getClass();
        this.shortMessage = str;
        this.classSerialName = str2;
        this.hint = str3;
    }

    public final String getClassSerialName() {
        return this.classSerialName;
    }

    @Override // defpackage.hh5
    public String getHint() {
        return this.hint;
    }

    @Override // defpackage.hh5
    public String getShortMessage() {
        return this.shortMessage;
    }

    public /* synthetic */ gh5(String str, String str2, String str3, int i, fu2 fu2Var) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
