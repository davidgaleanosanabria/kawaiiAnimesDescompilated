package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g13 extends p1a implements x0a {
    public final sd4 E;
    public final uv9 F;
    public f13 G = new f13(nv9.h().g());

    public g13(sd4 sd4Var, uv9 uv9Var) {
        this.E = sd4Var;
        this.F = uv9Var;
    }

    @Override // defpackage.o1a
    public final q1a e() {
        return this.G;
    }

    public final f13 g(f13 f13Var, iv9 iv9Var, boolean z, sd4 sd4Var) {
        f13 f13Var2;
        uv9 uv9Var;
        int i;
        int i2;
        ja5 ja5Var;
        long[] jArr;
        long[] jArr2;
        int i3;
        ja5 ja5Var2;
        if (!f13Var.d(this, iv9Var)) {
            k27 k27Var = new k27();
            b68 b68Var = wv9.a;
            ja5 ja5Var3 = (ja5) b68Var.p();
            if (ja5Var3 == null) {
                ja5Var3 = new ja5();
                b68Var.t(ja5Var3);
            }
            int i4 = ja5Var3.a;
            m37 m37VarA = w55.a();
            Object[] objArr = m37VarA.D;
            int i5 = m37VarA.F;
            for (int i6 = 0; i6 < i5; i6++) {
                ((y55) objArr[i6]).a(this);
            }
            x55 x55Var = x55.a;
            try {
                ja5Var3.a = i4 + 1;
                Object objR0 = ql6.r0(new e13((Object) this, (Object) ja5Var3, (Object) k27Var, i4, (byte) 0), sd4Var);
                ja5Var3.a = i4;
                Object[] objArr2 = m37VarA.D;
                int i7 = m37VarA.F;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((y55) objArr2[i8]).b(this, objR0);
                }
                Object obj = nv9.d;
                synchronized (obj) {
                    iv9 iv9VarH = nv9.h();
                    Object obj2 = f13Var.f;
                    if (obj2 == f13.h || (uv9Var = this.F) == null || !uv9Var.l(objR0, obj2)) {
                        f13 f13Var3 = this.G;
                        synchronized (obj) {
                            q1a q1aVarK = nv9.k(f13Var3, this);
                            q1aVarK.a(f13Var3);
                            q1aVarK.a = iv9VarH.g();
                            f13Var2 = (f13) q1aVarK;
                            f13Var2.e = k27Var;
                            f13Var2.g = f13Var2.e(this, iv9VarH);
                            f13Var2.f = objR0;
                        }
                        return f13Var2;
                    }
                    f13Var.e = k27Var;
                    f13Var.g = f13Var.e(this, iv9VarH);
                    f13Var2 = f13Var;
                }
                ja5 ja5Var4 = (ja5) wv9.a.p();
                if (ja5Var4 == null || ja5Var4.a != 0) {
                    return f13Var2;
                }
                nv9.h().m();
                synchronized (obj) {
                    iv9 iv9VarH2 = nv9.h();
                    f13Var2.c = iv9VarH2.g();
                    f13Var2.d = iv9VarH2.h();
                    return f13Var2;
                }
            } catch (Throwable th) {
                Object[] objArr3 = m37VarA.D;
                int i9 = m37VarA.F;
                for (int i10 = 0; i10 < i9; i10++) {
                    ((y55) objArr3[i10]).b(this, x55Var);
                }
                throw th;
            }
        }
        if (z) {
            m37 m37VarA2 = w55.a();
            Object[] objArr4 = m37VarA2.D;
            int i11 = m37VarA2.F;
            for (int i12 = 0; i12 < i11; i12++) {
                ((y55) objArr4[i12]).a(this);
            }
            x55 x55Var2 = x55.a;
            try {
                k27 k27Var2 = f13Var.e;
                b68 b68Var2 = wv9.a;
                ja5 ja5Var5 = (ja5) b68Var2.p();
                if (ja5Var5 == null) {
                    ja5Var5 = new ja5();
                    b68Var2.t(ja5Var5);
                }
                int i13 = ja5Var5.a;
                Object[] objArr5 = k27Var2.b;
                int[] iArr = k27Var2.c;
                long[] jArr3 = k27Var2.a;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j = jArr3[i14];
                        ja5 ja5Var6 = ja5Var5;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i15 = 8;
                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j & 255) < 128) {
                                    int i18 = (i14 << 3) + i17;
                                    i3 = i15;
                                    o1a o1aVar = (o1a) objArr5[i18];
                                    int i19 = i13 + iArr[i18];
                                    jArr2 = jArr3;
                                    ja5Var2 = ja5Var6;
                                    ja5Var2.a = i19;
                                    vd4 vd4VarE = iv9Var.e();
                                    if (vd4VarE != null) {
                                        vd4VarE.invoke(o1aVar);
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i3 = i15;
                                    ja5Var2 = ja5Var6;
                                }
                                j >>= i3;
                                i17++;
                                i15 = i3;
                                ja5Var6 = ja5Var2;
                                jArr3 = jArr2;
                            }
                            jArr = jArr3;
                            ja5Var = ja5Var6;
                            if (i16 != i15) {
                                break;
                            }
                        } else {
                            jArr = jArr3;
                            ja5Var = ja5Var6;
                        }
                        if (i14 == length) {
                            break;
                        }
                        i14++;
                        ja5Var5 = ja5Var;
                        jArr3 = jArr;
                    }
                } else {
                    ja5Var = ja5Var5;
                }
                ja5Var.a = i13;
                oab oabVar = oab.a;
                Object[] objArr6 = m37VarA2.D;
                i = m37VarA2.F;
                for (int i20 = 0; i2 < i; i2++) {
                    ((y55) objArr6[i2]).b(this, oabVar);
                }
            } finally {
                Object[] objArr7 = m37VarA2.D;
                i = m37VarA2.F;
                for (i2 = 0; i2 < i; i2++) {
                    ((y55) objArr7[i2]).b(this, x55Var2);
                }
            }
        }
        return f13Var;
    }

    @Override // defpackage.x0a
    public final Object getValue() {
        vd4 vd4VarE = nv9.h().e();
        if (vd4VarE != null) {
            vd4VarE.invoke(this);
        }
        iv9 iv9VarH = nv9.h();
        return g((f13) nv9.f(this.G, iv9VarH), iv9VarH, true, this.E).f;
    }

    @Override // defpackage.o1a
    public final void h(q1a q1aVar) {
        this.G = (f13) q1aVar;
    }

    public final f13 i() {
        iv9 iv9VarH = nv9.h();
        return g((f13) nv9.f(this.G, iv9VarH), iv9VarH, false, this.E);
    }

    public final boolean j(Object obj) {
        uv9 uv9Var = this.F;
        if (uv9Var == null) {
            uv9Var = zf7.I;
        }
        return !uv9Var.l(i().f, obj);
    }

    public final String toString() {
        f13 f13Var = (f13) nv9.g(this.G, this);
        return "DerivedState(value=" + (f13Var.d(this, nv9.h()) ? String.valueOf(f13Var.f) : "<Not calculated>") + ")@" + hashCode();
    }
}
