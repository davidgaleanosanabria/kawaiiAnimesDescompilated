package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class s4a implements ac5 {
    private char[] array = vp1.INSTANCE.take();
    private int size;

    private final void appendStringSlowPath(int i, int i2, String str) {
        byte b;
        int length = str.length();
        while (i < length) {
            int iEnsureTotalCapacity = ensureTotalCapacity(i2, 2);
            char cCharAt = str.charAt(i);
            if (cCharAt >= w4a.getESCAPE_MARKERS().length || (b = w4a.getESCAPE_MARKERS()[cCharAt]) == 0) {
                int i3 = iEnsureTotalCapacity + 1;
                this.array[iEnsureTotalCapacity] = cCharAt;
                i2 = i3;
            } else if (b == 1) {
                String str2 = w4a.getESCAPE_STRINGS()[cCharAt];
                str2.getClass();
                int iEnsureTotalCapacity2 = ensureTotalCapacity(iEnsureTotalCapacity, str2.length());
                str2.getChars(0, str2.length(), this.array, iEnsureTotalCapacity2);
                int length2 = str2.length() + iEnsureTotalCapacity2;
                this.size = length2;
                i2 = length2;
            } else {
                char[] cArr = this.array;
                cArr[iEnsureTotalCapacity] = s1.STRING_ESC;
                cArr[iEnsureTotalCapacity + 1] = (char) b;
                i2 = iEnsureTotalCapacity + 2;
                this.size = i2;
            }
            i++;
        }
        int iEnsureTotalCapacity3 = ensureTotalCapacity(i2, 1);
        this.array[iEnsureTotalCapacity3] = s1.STRING;
        this.size = iEnsureTotalCapacity3 + 1;
    }

    private final void ensureAdditionalCapacity(int i) {
        ensureTotalCapacity(this.size, i);
    }

    private final int ensureTotalCapacity(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.array;
        if (cArr.length <= i3) {
            int i4 = i << 1;
            if (i3 < i4) {
                i3 = i4;
            }
            this.array = Arrays.copyOf(cArr, i3);
        }
        return i;
    }

    @Override // defpackage.ac5
    public void release() {
        vp1.INSTANCE.release(this.array);
    }

    public String toString() {
        return new String(this.array, 0, this.size);
    }

    @Override // defpackage.ac5
    public void write(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        ensureAdditionalCapacity(length);
        str.getChars(0, str.length(), this.array, this.size);
        this.size += length;
    }

    @Override // defpackage.ac5
    public void writeChar(char c) {
        ensureAdditionalCapacity(1);
        char[] cArr = this.array;
        int i = this.size;
        this.size = i + 1;
        cArr[i] = c;
    }

    @Override // defpackage.ac5
    public void writeLong(long j) {
        write(String.valueOf(j));
    }

    @Override // defpackage.ac5
    public void writeQuoted(String str) {
        str.getClass();
        ensureAdditionalCapacity(str.length() + 2);
        char[] cArr = this.array;
        int i = this.size;
        int i2 = i + 1;
        cArr[i] = s1.STRING;
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        for (int i4 = i2; i4 < i3; i4++) {
            if (w4a.isCodePointRequiringEscapeSequence(cArr[i4])) {
                appendStringSlowPath(i4 - i2, i4, str);
                return;
            }
        }
        cArr[i3] = s1.STRING;
        this.size = i3 + 1;
    }
}
