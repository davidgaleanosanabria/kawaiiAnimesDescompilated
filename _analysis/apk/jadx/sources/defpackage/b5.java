package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b5 extends y4 {
    public static b5 d;

    @Override // defpackage.y4
    public final int[] c(int i) {
        int length = e().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && e().charAt(i) == '\n' && (e().charAt(i) == '\n' || (i != 0 && e().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !o(i2)) {
            i2++;
        }
        return d(i, i2);
    }

    @Override // defpackage.y4
    public final int[] n(int i) {
        int length = e().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && e().charAt(i - 1) == '\n' && !o(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && (e().charAt(i2) == '\n' || (i2 != 0 && e().charAt(i2 - 1) != '\n'))) {
            i2--;
        }
        return d(i2, i);
    }

    public final boolean o(int i) {
        if (i <= 0 || e().charAt(i - 1) == '\n') {
            return false;
        }
        return i == e().length() || e().charAt(i) == '\n';
    }
}
