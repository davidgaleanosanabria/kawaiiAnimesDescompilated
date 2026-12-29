package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class da6 implements Iterator, mm5 {
    public final CharSequence D;
    public byte E;
    public int F;
    public int G;
    public int H;

    public da6(CharSequence charSequence) {
        this.D = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.E;
        if (b != 0) {
            return b == 1;
        }
        if (this.H < 0) {
            this.E = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.D;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.F; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.E = (byte) 1;
                this.H = i;
                this.G = length;
                return true;
            }
        }
        i = -1;
        this.E = (byte) 1;
        this.H = i;
        this.G = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            l24.f();
            return null;
        }
        this.E = (byte) 0;
        int i = this.G;
        int i2 = this.F;
        this.F = this.H + i;
        return this.D.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
