package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class td9 implements fe9, Iterable, mm5 {
    public final z27 D;
    public Map E;
    public boolean F;
    public boolean G;

    public td9() {
        long[] jArr = x59.a;
        this.D = new z27();
    }

    @Override // defpackage.fe9
    public final void e(ee9 ee9Var, Object obj) {
        boolean z = obj instanceof t4;
        z27 z27Var = this.D;
        if (z && z27Var.c(ee9Var)) {
            Object objG = z27Var.g(ee9Var);
            objG.getClass();
            t4 t4Var = (t4) objG;
            t4 t4Var2 = (t4) obj;
            String str = t4Var2.a;
            if (str == null) {
                str = t4Var.a;
            }
            he4 he4Var = t4Var2.b;
            if (he4Var == null) {
                he4Var = t4Var.b;
            }
            z27Var.m(ee9Var, new t4(str, he4Var));
        } else {
            z27Var.m(ee9Var, obj);
        }
        ee9Var.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td9)) {
            return false;
        }
        td9 td9Var = (td9) obj;
        return this.D.equals(td9Var.D) && this.F == td9Var.F && this.G == td9Var.G;
    }

    public final Object f(ee9 ee9Var) {
        Object objG = this.D.g(ee9Var);
        if (objG != null) {
            return objG;
        }
        throw new IllegalStateException("Key not present: " + ee9Var + " - consider getOrElse or getOrNull");
    }

    public final void h(td9 td9Var) {
        z27 z27Var = td9Var.D;
        Object[] objArr = z27Var.b;
        Object[] objArr2 = z27Var.c;
        long[] jArr = z27Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        ee9 ee9Var = (ee9) obj;
                        z27 z27Var2 = this.D;
                        Object objG = z27Var2.g(ee9Var);
                        ee9Var.getClass();
                        Object objInvoke = ee9Var.b.invoke(objG, obj2);
                        if (objInvoke != null) {
                            z27Var2.m(ee9Var, objInvoke);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.G) + rz1.e(this.D.hashCode() * 31, 31, this.F);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.E;
        if (map == null) {
            z27 z27Var = this.D;
            kl6 kl6Var = z27Var.f;
            if (kl6Var == null) {
                kl6Var = new kl6(z27Var);
                z27Var.f = kl6Var;
            }
            map = kl6Var;
            this.E = map;
        }
        return map.entrySet().iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
  0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.F) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.G) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        z27 z27Var = this.D;
        Object[] objArr = z27Var.b;
        Object[] objArr2 = z27Var.c;
        long[] jArr = z27Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((ee9) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return ka9.G(this) + "{ " + ((Object) sb) + " }";
    }
}
