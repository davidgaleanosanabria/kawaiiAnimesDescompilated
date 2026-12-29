package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class aa6 implements LineHeightSpan {
    public final float D;
    public final int E;
    public final boolean F;
    public final boolean G;
    public final float H;
    public final int I;
    public int J = Integer.MIN_VALUE;
    public int K = Integer.MIN_VALUE;
    public int L = Integer.MIN_VALUE;
    public int M = Integer.MIN_VALUE;
    public int N;
    public int O;

    public aa6(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.D = f;
        this.E = i;
        this.F = z;
        this.G = z2;
        this.H = f2;
        this.I = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            n75.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        float fAbs = this.H;
        float f = this.D;
        int i5 = this.E;
        boolean z = this.F;
        boolean z2 = this.G;
        int i6 = this.I;
        if (i6 == 3) {
            int i7 = fontMetricsInt.ascent;
            int i8 = fontMetricsInt.descent;
            int i9 = i8 - i7;
            if (i9 > 0) {
                boolean z3 = i == 0;
                boolean z4 = i2 == i5;
                if (z3 && z4 && z && z2) {
                    return;
                }
                int iCeil = (int) Math.ceil(f);
                int i10 = iCeil - i9;
                if (i10 <= 0) {
                    if (z3) {
                        this.N = 0;
                    }
                    if (z4) {
                        this.O = 0;
                        return;
                    }
                    return;
                }
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(i7) / i9;
                }
                int iCeil2 = ((int) Math.ceil((1.0f - fAbs) * i10)) + i8;
                int iMin = (z3 && z) ? i7 : Math.min(i7, iCeil2 - iCeil);
                int iMax = (z4 && z2) ? i8 : Math.max(i8, iCeil2);
                if (z3) {
                    this.N = i7 - iMin;
                }
                if (z4) {
                    this.O = iMax - i8;
                }
                fontMetricsInt.ascent = iMin;
                fontMetricsInt.descent = iMax;
                return;
            }
            return;
        }
        int i11 = fontMetricsInt.descent;
        int i12 = fontMetricsInt.ascent;
        if (i11 - i12 > 0) {
            boolean z5 = i == 0;
            boolean z6 = i2 == i5;
            if (z5 && z6 && z && z2 && i6 != 2) {
                return;
            }
            if (this.J == Integer.MIN_VALUE) {
                int iCeil3 = (int) Math.ceil(f);
                int i13 = iCeil3 - (i11 - i12);
                if (i6 != 1 || i13 > 0) {
                    if (fAbs == -1.0f) {
                        fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                    }
                    float f2 = i13;
                    int iCeil4 = (int) (i13 <= 0 ? Math.ceil(f2 * fAbs) : Math.ceil((1.0f - fAbs) * f2));
                    int i14 = fontMetricsInt.descent;
                    int i15 = iCeil4 + i14;
                    this.L = i15;
                    int i16 = i15 - iCeil3;
                    this.K = i16;
                    if (i6 == 0 || i13 >= 0) {
                        if (z) {
                            i16 = fontMetricsInt.ascent;
                        }
                        this.J = i16;
                        if (z2) {
                            i15 = i14;
                        }
                        this.M = i15;
                        this.N = fontMetricsInt.ascent - i16;
                        this.O = i15 - i14;
                    } else if (i6 == 2) {
                        int i17 = fontMetricsInt.ascent;
                        this.J = z ? Math.max(i17, i16) : Math.min(i17, i16);
                        int i18 = fontMetricsInt.descent;
                        int i19 = this.L;
                        this.M = z2 ? Math.min(i18, i19) : Math.max(i18, i19);
                        this.N = 0;
                        this.O = 0;
                    }
                } else {
                    int i20 = fontMetricsInt.ascent;
                    this.K = i20;
                    int i21 = fontMetricsInt.descent;
                    this.L = i21;
                    this.J = i20;
                    this.M = i21;
                    this.N = 0;
                    this.O = 0;
                }
            }
            fontMetricsInt.ascent = z5 ? this.J : this.K;
            fontMetricsInt.descent = z6 ? this.M : this.L;
        }
    }
}
