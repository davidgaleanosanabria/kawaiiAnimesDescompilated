package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kx4 {
    public final up1 a;
    public int b;
    public int c;
    public ko4 d;

    public kx4(up1 up1Var) {
        up1Var.getClass();
        this.a = up1Var;
        this.d = (ko4) nx4.b.o();
    }

    public final sp1 a(String str) {
        if (this.b == 0) {
            return null;
        }
        lz8 lz8Var = hr1.a;
        int iAbs = Math.abs(hr1.b(str, 0, str.length()));
        int i = this.c;
        while (true) {
            int i2 = iAbs % i;
            int i3 = i2 * 6;
            if (this.d.a(i3) == -1) {
                return null;
            }
            if (b(str, i3)) {
                return g(i3);
            }
            iAbs = i2 + 1;
            i = this.c;
        }
    }

    public final boolean b(CharSequence charSequence, int i) {
        return hr1.a(this.a, this.d.a(i + 1), this.d.a(i + 2), charSequence);
    }

    public final sp1 c(int i) {
        return (sp1) this.a.subSequence(this.d.a(i + 1), this.d.a(i + 2));
    }

    public final void d(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = this.b;
        double d = i6;
        int i7 = this.c;
        if (d >= ((double) i7) * 0.75d) {
            ko4 ko4Var = this.d;
            this.b = 0;
            this.c = (i7 << 1) | 128;
            ko4 ko4Var2 = (ko4) nx4.b.o();
            int size = (ko4Var.a.size() << 1) | 1;
            for (int i8 = 0; i8 < size; i8++) {
                ko4Var2.a.add(nx4.a.o());
            }
            this.d = ko4Var2;
            ze9 ze9VarV = m61.v((ge4) ko4Var.b().b);
            while (ze9VarV.hasNext()) {
                int iIntValue = ((Number) ze9VarV.next()).intValue();
                d(ko4Var.a(iIntValue + 1), ko4Var.a(iIntValue + 2), ko4Var.a(iIntValue + 3), ko4Var.a(iIntValue + 4));
            }
            nx4.b.O(ko4Var);
            if (i6 != this.b) {
                fi3.j("Failed requirement.");
                return;
            }
        }
        up1 up1Var = this.a;
        int iAbs = Math.abs(hr1.b(up1Var, i, i2));
        CharSequence charSequenceSubSequence = up1Var.subSequence(i, i2);
        int i9 = iAbs % this.c;
        int i10 = -1;
        while (true) {
            i5 = i9 * 6;
            if (this.d.a(i5) == -1) {
                break;
            }
            if (b(charSequenceSubSequence, i5)) {
                i10 = i9;
            }
            i9 = (i9 + 1) % this.c;
        }
        this.d.c(i5, iAbs);
        this.d.c(i5 + 1, i);
        this.d.c(i5 + 2, i2);
        this.d.c(i5 + 3, i3);
        this.d.c(i5 + 4, i4);
        this.d.c(i5 + 5, -1);
        if (i10 != -1) {
            this.d.c((i10 * 6) + 5, i9);
        }
        this.b++;
    }

    public final void e() {
        this.b = 0;
        this.c = 0;
        lx4 lx4Var = nx4.b;
        lx4Var.O(this.d);
        this.d = (ko4) lx4Var.o();
    }

    public final sp1 f(String str) {
        if (this.b == 0) {
            return null;
        }
        lz8 lz8Var = hr1.a;
        boolean z = false;
        int iAbs = Math.abs(hr1.b(str, 0, str.length()));
        int i = this.c;
        while (true) {
            int i2 = iAbs % i;
            int i3 = i2 * 6;
            if (this.d.a(i3) == -1) {
                return null;
            }
            if (b(str, i3)) {
                if (this.d.a(i3 + 5) == -1) {
                    return g(i3);
                }
                throw new ox1(dl4.n("Duplicate ", str, " header"), z);
            }
            iAbs = i2 + 1;
            i = this.c;
        }
    }

    public final sp1 g(int i) {
        return (sp1) this.a.subSequence(this.d.a(i + 3), this.d.a(i + 4));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        mx4 mx4Var = nx4.a;
        ze9 ze9VarV = m61.v((ge4) this.d.b().b);
        while (ze9VarV.hasNext()) {
            int iIntValue = ((Number) ze9VarV.next()).intValue();
            sb.append((CharSequence) "");
            sb.append((CharSequence) c(iIntValue));
            sb.append((CharSequence) " => ");
            sb.append((CharSequence) g(iIntValue));
            sb.append((CharSequence) "\n");
        }
        return sb.toString();
    }
}
