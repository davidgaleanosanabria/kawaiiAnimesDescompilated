package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qna {
    public static final nna a = new nna();

    static {
        String str = iib.a;
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == yl6.e ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, ona onaVar, pna pnaVar, int i2, boolean z) {
        int i3 = f(i, onaVar, false).c;
        if (m(i3, pnaVar, 0L).n != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, pnaVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                nb9.p();
                return 0;
            }
            if (i == c(z)) {
                return a(z);
            }
        } else if (i == c(z)) {
            return -1;
        }
        return i + 1;
    }

    public final boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof qna) {
                qna qnaVar = (qna) obj;
                if (qnaVar.o() == o() && qnaVar.h() == h()) {
                    pna pnaVar = new pna();
                    ona onaVar = new ona();
                    pna pnaVar2 = new pna();
                    ona onaVar2 = new ona();
                    for (int i = 0; i < o(); i++) {
                        if (m(i, pnaVar, 0L).equals(qnaVar.m(i, pnaVar2, 0L))) {
                        }
                    }
                    for (int i2 = 0; i2 < h(); i2++) {
                        if (f(i2, onaVar, true).equals(qnaVar.f(i2, onaVar2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == qnaVar.a(true) && (iC = c(true)) == qnaVar.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == qnaVar.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public ona f(int i, ona onaVar, boolean z) {
        throw new IndexOutOfBoundsException();
    }

    public ona g(Object obj, ona onaVar) {
        return f(b(obj), onaVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        pna pnaVar = new pna();
        ona onaVar = new ona();
        int iO = o() + 217;
        int i2 = 0;
        while (true) {
            i = iO * 31;
            if (i2 >= o()) {
                break;
            }
            iO = i + m(i2, pnaVar, 0L).hashCode();
            i2++;
        }
        int iH = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            iH = (iH * 31) + f(i3, onaVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(pna pnaVar, ona onaVar, int i, long j) {
        Pair pairJ = j(pnaVar, onaVar, i, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(pna pnaVar, ona onaVar, int i, long j, long j2) {
        i6c.s(i, o());
        m(i, pnaVar, j2);
        if (j == -9223372036854775807L) {
            j = pnaVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = pnaVar.m;
        f(i2, onaVar, false);
        while (i2 < pnaVar.n && onaVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, onaVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, onaVar, true);
        long jMin = j - onaVar.e;
        long j3 = onaVar.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = onaVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i, int i2) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                nb9.p();
                return 0;
            }
            if (i == a(false)) {
                return c(false);
            }
        } else if (i == a(false)) {
            return -1;
        }
        return i - 1;
    }

    public Object l(int i) {
        return yl6.e;
    }

    public pna m(int i, pna pnaVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, pna pnaVar) {
        m(i, pnaVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
