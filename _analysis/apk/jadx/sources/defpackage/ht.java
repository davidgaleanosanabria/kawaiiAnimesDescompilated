package defpackage;

import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ht implements s31 {
    public final /* synthetic */ byte D;
    public int E;
    public Object F;
    public Object G;

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    public ht(ha5 ha5Var, z3c z3cVar) {
        Object aw2Var;
        this.D = (byte) 7;
        ht htVarW = z3cVar.w();
        int i = ha5Var.D;
        if (i < 0) {
            p75.c("negative nearestRange.first");
        }
        int iMin = Math.min(ha5Var.E, htVarW.E - 1);
        if (iMin < i) {
            k27 k27Var = rf7.a;
            k27Var.getClass();
            this.F = k27Var;
            this.G = new Object[0];
            this.E = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.G = new Object[i2];
        this.E = i;
        k27 k27Var2 = new k27(i2);
        m37 m37Var = (m37) htVarW.F;
        if (i < 0 || i >= htVarW.E) {
            p75.e("Index " + i + ", size " + htVarW.E);
        }
        if (iMin < 0 || iMin >= htVarW.E) {
            p75.e("Index " + iMin + ", size " + htVarW.E);
        }
        if (iMin < i) {
            p75.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ")");
        }
        int iC = eb3.c(i, m37Var);
        int i3 = ((nc5) m37Var.D[iC]).a;
        while (i3 <= iMin) {
            nc5 nc5Var = (nc5) m37Var.D[iC];
            vd4 key = nc5Var.c.getKey();
            int i4 = nc5Var.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (nc5Var.b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        aw2Var = key.invoke(Integer.valueOf(iMax - i4));
                        aw2Var = aw2Var == null ? new aw2(iMax) : aw2Var;
                    }
                    k27Var2.g(iMax, aw2Var);
                    ((Object[]) this.G)[iMax - this.E] = aw2Var;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i3 += nc5Var.b;
            iC++;
        }
        this.F = k27Var2;
    }

    @Override // defpackage.s31
    public final void F() {
        yp7 yp7Var = (yp7) this.G;
        byte[] bArr = iib.b;
        yp7Var.K(bArr.length, bArr);
    }

    public final void a(int i, l36 l36Var) {
        if (i < 0) {
            p75.a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        nc5 nc5Var = new nc5(this.E, i, l36Var);
        this.E += i;
        ((m37) this.F).b(nc5Var);
    }

    public final yr8 b(boolean z) {
        i45 i45Var;
        i45 i45Var2;
        if (z && (i45Var2 = (i45) this.G) != null) {
            throw i45Var2.a();
        }
        yr8 yr8VarC = yr8.c(this.E, (Object[]) this.F, this);
        if (!z || (i45Var = (i45) this.G) == null) {
            return yr8VarC;
        }
        throw i45Var.a();
    }

    public final nc5 c(int i) {
        if (i < 0 || i >= this.E) {
            p75.e("Index " + i + ", size " + this.E);
        }
        nc5 nc5Var = (nc5) this.G;
        if (nc5Var != null) {
            int i2 = nc5Var.a;
            if (i < nc5Var.b + i2 && i2 <= i) {
                return nc5Var;
            }
        }
        m37 m37Var = (m37) this.F;
        nc5 nc5Var2 = (nc5) m37Var.D[eb3.c(i, m37Var)];
        this.G = nc5Var2;
        return nc5Var2;
    }

    @Override // defpackage.s31
    public final r31 d(ox3 ox3Var, long j) {
        long j2;
        long position = ox3Var.getPosition();
        int iMin = (int) Math.min(112800L, ox3Var.getLength() - position);
        yp7 yp7Var = (yp7) this.G;
        yp7Var.J(iMin);
        ox3Var.G(yp7Var.a, 0, iMin);
        int i = yp7Var.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (true) {
            if (yp7Var.a() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = yp7Var.a;
            int i2 = yp7Var.b;
            while (true) {
                if (i2 >= i) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i2] == 71) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jQ = i6c.Q(yp7Var, i2, this.E);
            if (jQ != j2) {
                long jB = ((zna) this.F).b(jQ);
                if (jB > j) {
                    return j5 == j2 ? new r31(-1, jB, position) : new r31(0, -9223372036854775807L, position + j4);
                }
                j5 = jB;
                if (100000 + j5 > j) {
                    return new r31(0, -9223372036854775807L, position + ((long) i2));
                }
                j4 = i2;
            }
            yp7Var.M(i3);
            j3 = i3;
        }
        return j5 != j2 ? new r31(-2, j5, position + j3) : r31.e;
    }

    public final Object e(int i) {
        SparseArray sparseArray = (SparseArray) this.F;
        if (this.E == -1) {
            this.E = 0;
        }
        while (true) {
            int i2 = this.E;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.E--;
        }
        while (this.E < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.E + 1)) {
            this.E++;
        }
        return sparseArray.valueAt(this.E);
    }

    public final int f(Object obj) {
        k27 k27Var = (k27) this.F;
        int iD = k27Var.d(obj);
        if (iD >= 0) {
            return k27Var.c[iD];
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int g(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        int i8 = i & 33554431;
        long[] jArr = (long[]) this.F;
        int i9 = this.E;
        int i10 = i9 + 3;
        this.E = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length << 1, i10);
            this.F = Arrays.copyOf(jArr, iMax);
            this.G = Arrays.copyOf((long[]) this.G, iMax);
        }
        long[] jArr2 = (long[]) this.F;
        jArr2[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i11 = i6 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) i11) << 25) | ((long) (i & 33554431));
        if (i6 == -1) {
            return i9;
        }
        if ((i7 != -4) == false) {
            m75.c("Inserted child " + i8 + " without valid parent index");
        }
        int i12 = i7 + 2;
        long j = jArr2[i12];
        if (!((((int) j) & 33554431) == i11)) {
            m75.c("Inserted child " + i8 + " without valid parent index or parent " + i11 + " not found");
        }
        jArr2[i12] = (j & (-1151795604700004353L)) | (((long) Math.min((i9 - i7) / 3, 1023)) << 50);
        return i9;
    }

    public final void h(Object obj, Object obj2) {
        int i = (this.E + 1) << 1;
        Object[] objArr = (Object[]) this.F;
        if (i > objArr.length) {
            this.F = Arrays.copyOf(objArr, t35.e(objArr.length, i));
        }
        z3c.g(obj, obj2);
        Object[] objArr2 = (Object[]) this.F;
        int i2 = this.E;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.E = i2 + 1;
    }

    public final void i(Set set) {
        if (set instanceof Collection) {
            int size = (set.size() + this.E) << 1;
            Object[] objArr = (Object[]) this.F;
            if (size > objArr.length) {
                this.F = Arrays.copyOf(objArr, t35.e(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            h(entry.getKey(), entry.getValue());
        }
    }

    public final String j() {
        zy0 zy0Var = (zy0) this.F;
        String strB = zy0Var.b("X-GUploader-UploadID");
        return "HttpResponse:\n   " + this.E + "  " + String.valueOf(zy0Var) + (strB == null ? "\n No upload id." : "\n Upload id: ".concat(strB));
    }

    public final void k(int i, int i2, int i3, long j) {
        long j2;
        char c;
        int i4;
        char c2 = '2';
        if ((((int) (j >> 50)) & 1023) > 0) {
            long j3 = -1125899873288193L;
            int i5 = 33554431;
            char c3 = 25;
            long[] jArr = (long[]) this.F;
            long[] jArr2 = (long[]) this.G;
            int i6 = this.E;
            jArr2[0] = (j & (-1125899873288193L)) | (((long) (i & 33554431)) << 25);
            int i7 = 1;
            while (i7 > 0) {
                i7--;
                long j4 = jArr2[i7];
                int i8 = ((int) j4) & i5;
                int i9 = ((int) (j4 >> c3)) & i5;
                int i10 = ((int) (j4 >> c2)) & 1023;
                int i11 = i10 == 1023 ? i6 : (i10 * 3) + i9;
                if (i9 < 0) {
                    return;
                }
                while (i9 < i6 - 2 && i9 <= i11) {
                    int i12 = i9 + 2;
                    long j5 = jArr[i12];
                    char c4 = c2;
                    int i13 = i5;
                    if ((((int) (j5 >> c3)) & i13) == i8) {
                        long j6 = jArr[i9];
                        int i14 = i9 + 1;
                        j2 = j3;
                        long j7 = jArr[i14];
                        c = c3;
                        i4 = i11;
                        jArr[i9] = (((long) (((int) (j6 >> 32)) + i2)) << 32) | (((long) (((int) j6) + i3)) & 4294967295L);
                        jArr[i14] = (((long) (((int) (j7 >> 32)) + i2)) << 32) | (((long) (((int) j7) + i3)) & 4294967295L);
                        jArr[i12] = (((j5 >> 63) & 1) << 60) | j5;
                        if ((((int) (j5 >> c4)) & 1023) > 0) {
                            jArr2[i7] = (j5 & j2) | (((long) ((i9 + 3) & i13)) << c);
                            i7++;
                        }
                    } else {
                        j2 = j3;
                        c = c3;
                        i4 = i11;
                    }
                    i9 += 3;
                    i11 = i4;
                    c3 = c;
                    i5 = i13;
                    c2 = c4;
                    j3 = j2;
                }
                c3 = c3;
                i5 = i5;
                c2 = c2;
                j3 = j3;
            }
        }
    }

    public final String toString() {
        switch (this.D) {
            case 11:
                StringBuilder sb = new StringBuilder();
                if (((bi8) this.F) == bi8.F) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.E);
                sb.append(' ');
                sb.append((String) this.G);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ht(Object obj, int i, String str, byte b) {
        this.D = b;
        this.F = obj;
        this.E = i;
        this.G = str;
    }

    public ht(int i, zy0 zy0Var, InputStream inputStream) {
        this.D = (byte) 3;
        this.E = i;
        this.F = zy0Var;
        this.G = inputStream;
    }

    public ht(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.D = (byte) 0;
        this.F = arrayList;
        this.E = i;
        this.G = motionEvent;
        if (arrayList.isEmpty()) {
            fi3.j("changes cannot be empty");
            throw null;
        }
    }

    public ht(zk2 zk2Var, zl zlVar) {
        this.D = (byte) 1;
        int i = Build.VERSION.SDK_INT;
        zk2Var.getClass();
        this.F = zk2Var;
        this.G = zlVar;
        this.E = i;
    }

    public /* synthetic */ ht(byte b) {
        this.D = b;
    }

    public ht(rj6 rj6Var) {
        this.D = (byte) 10;
        this.F = new SparseArray();
        this.G = rj6Var;
        this.E = -1;
    }

    public ht(int i, zna znaVar) {
        this.D = (byte) 12;
        this.E = i;
        this.F = znaVar;
        this.G = new yp7();
    }

    public ht() {
        this.D = (byte) 6;
        this.F = new m37(0, new nc5[16]);
    }

    public ht(rmb rmbVar) {
        this.D = (byte) 2;
        this.F = rmbVar;
    }

    public ht(int i) {
        this.D = (byte) 4;
        this.F = new Object[i << 1];
        this.E = 0;
    }
}
