package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class eq1 implements CharSequence {
    private final char[] buffer;
    private int length;

    public eq1(char[] cArr) {
        cArr.getClass();
        this.buffer = cArr;
        this.length = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return get(i);
    }

    public char get(int i) {
        return this.buffer[i];
    }

    public final char[] getBuffer$org_jetbrains_kotlinx_kotlinx_serialization_json() {
        return this.buffer;
    }

    public int getLength() {
        return this.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public void setLength(int i) {
        this.length = i;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return y5a.o0(this.buffer, i, Math.min(i2, length()));
    }

    public final String substring(int i, int i2) {
        return y5a.o0(this.buffer, i, Math.min(i2, length()));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return substring(0, length());
    }

    public final void trim(int i) {
        setLength(Math.min(this.buffer.length, i));
    }
}
