package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class yg5 extends hh5 {
    private final String hint;
    private final String input;
    private final int offset;
    private final String path;
    private final String shortMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @z03
    public yg5(String str, String str2, int i, String str3, String str4, String str5) {
        super(str, null);
        str.getClass();
        str2.getClass();
        this.shortMessage = str2;
        this.offset = i;
        this.path = str3;
        this.input = str4;
        this.hint = str5;
    }

    @Override // defpackage.hh5
    public String getHint() {
        return this.hint;
    }

    public final String getInput() {
        return this.input;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final String getPath() {
        return this.path;
    }

    @Override // defpackage.hh5
    public String getShortMessage() {
        return this.shortMessage;
    }
}
