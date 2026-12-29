package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y17 {
    public long[] a;
    public int[] b;
    public int c;
    public int d;
    public int e;

    public y17(int i) {
        this.a = x59.a;
        this.b = la5.a;
        if (i >= 0) {
            f(x59.d(i));
        } else {
            fi3.j("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(int i) {
        int i2 = this.d;
        this.b[d(i)] = i;
        return this.d != i2;
    }

    public final void b() {
        this.d = 0;
        long[] jArr = this.a;
        if (jArr != x59.a) {
            oj0.f0(jArr, -9187201950435737472L);
            long[] jArr2 = this.a;
            int i = this.c;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        this.e = x59.a(this.c) - this.d;
    }

    public final boolean c(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.c;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(int i) {
        int i2;
        long j;
        int i3;
        long j2;
        long[] jArr;
        int[] iArr;
        int i4 = -862048943;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.c;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr2 = this.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = 1;
            long j3 = (jArr2[i11] >>> i12) | ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
            long j4 = i7;
            int i14 = i10;
            int i15 = 0;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            long j6 = (j5 - 72340172838076673L) & (~j5);
            long j7 = -9187201950435737472L;
            long j8 = j6 & (-9187201950435737472L);
            while (j8 != 0) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j8) >> 3)) & i8;
                int i16 = i4;
                long j9 = j7;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    return iNumberOfTrailingZeros;
                }
                j8 &= j8 - 1;
                i4 = i16;
                j7 = j9;
            }
            int i17 = i4;
            long j10 = j7;
            char c = '\b';
            if ((j3 & ((~j3) << 6) & j10) != 0) {
                int iE = e(i6);
                long j11 = 255;
                if (this.e != 0 || ((this.a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                    i2 = 0;
                    j = 255;
                    i3 = 1;
                    j2 = 128;
                } else {
                    int i18 = this.c;
                    if (i18 <= 8 || Long.compare((((long) this.d) << 5) ^ Long.MIN_VALUE, (((long) i18) * 25) ^ Long.MIN_VALUE) > 0) {
                        i2 = 0;
                        j = 255;
                        i3 = 1;
                        j2 = 128;
                        int iB = x59.b(this.c);
                        long[] jArr3 = this.a;
                        int[] iArr2 = this.b;
                        int i19 = this.c;
                        f(iB);
                        long[] jArr4 = this.a;
                        int[] iArr3 = this.b;
                        int i20 = this.c;
                        int i21 = 0;
                        while (i21 < i19) {
                            if (((jArr3[i21 >> 3] >> ((i21 & 7) << 3)) & 255) < 128) {
                                int i22 = iArr2[i21];
                                int iHashCode2 = Integer.hashCode(i22) * i17;
                                int i23 = iHashCode2 ^ (iHashCode2 << 16);
                                int iE2 = e(i23 >>> 7);
                                long j12 = i23 & 127;
                                int i24 = iE2 >> 3;
                                int i25 = (iE2 & 7) << 3;
                                jArr = jArr4;
                                long j13 = (jArr4[i24] & (~(255 << i25))) | (j12 << i25);
                                jArr[i24] = j13;
                                jArr[(((iE2 - 7) & i20) + (i20 & 7)) >> 3] = j13;
                                iArr3[iE2] = i22;
                            } else {
                                jArr = jArr4;
                            }
                            i21++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                        }
                    } else {
                        long[] jArr5 = this.a;
                        int i26 = this.c;
                        int[] iArr4 = this.b;
                        int i27 = (i26 + 7) >> 3;
                        int i28 = 0;
                        j2 = 128;
                        while (i28 < i27) {
                            long j14 = jArr5[i28] & j10;
                            jArr5[i28] = ((~j14) + (j14 >>> 7)) & (-72340172838076674L);
                            i28++;
                            i15 = i15;
                            c = c;
                            j11 = j11;
                        }
                        i2 = i15;
                        j = j11;
                        int iL0 = oj0.l0(jArr5);
                        int i29 = iL0 - 1;
                        long j15 = 72057594037927935L;
                        jArr5[i29] = (jArr5[i29] & 72057594037927935L) | (-72057594037927936L);
                        jArr5[iL0] = jArr5[i2];
                        int i30 = i2;
                        while (i30 != i26) {
                            int i31 = i30 >> 3;
                            int i32 = (i30 & 7) << 3;
                            long j16 = (jArr5[i31] >> i32) & j;
                            if (j16 == 128 || j16 != 254) {
                                i30++;
                            } else {
                                int iHashCode3 = Integer.hashCode(iArr4[i30]) * i17;
                                int i33 = iHashCode3 ^ (iHashCode3 << 16);
                                int i34 = i33 >>> 7;
                                int iE3 = e(i34);
                                int i35 = i34 & i26;
                                long j17 = j15;
                                if (((iE3 - i35) & i26) / 8 == ((i30 - i35) & i26) / 8) {
                                    iArr = iArr4;
                                    jArr5[i31] = (jArr5[i31] & (~(j << i32))) | (((long) (i33 & 127)) << i32);
                                    jArr5[jArr5.length - 1] = (jArr5[i2] & j17) | Long.MIN_VALUE;
                                } else {
                                    iArr = iArr4;
                                    int i36 = iE3 >> 3;
                                    long j18 = jArr5[i36];
                                    int i37 = (iE3 & 7) << 3;
                                    if (((j18 >> i37) & j) == 128) {
                                        int i38 = i30;
                                        jArr5[i36] = (j18 & (~(j << i37))) | (((long) (i33 & 127)) << i37);
                                        jArr5[i31] = (jArr5[i31] & (~(j << i32))) | (128 << i32);
                                        iArr[iE3] = iArr[i38];
                                        iArr[i38] = i2;
                                        i30 = i38;
                                    } else {
                                        int i39 = i30;
                                        jArr5[i36] = (j18 & (~(j << i37))) | (((long) (i33 & 127)) << i37);
                                        int i40 = iArr[iE3];
                                        iArr[iE3] = iArr[i39];
                                        iArr[i39] = i40;
                                        i30 = i39 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[i2] & j17) | Long.MIN_VALUE;
                                }
                                i30++;
                                iArr4 = iArr;
                                j15 = j17;
                                i13 = i13;
                            }
                        }
                        i3 = i13;
                        this.e = x59.a(this.c) - this.d;
                    }
                    iE = e(i6);
                }
                this.d++;
                int i41 = this.e;
                long[] jArr6 = this.a;
                int i42 = iE >> 3;
                long j19 = jArr6[i42];
                int i43 = (iE & 7) << 3;
                if (((j19 >> i43) & j) == j2) {
                    i2 = i3;
                }
                this.e = i41 - i2;
                int i44 = this.c;
                long j20 = (j19 & (~(j << i43))) | (j4 << i43);
                jArr6[i42] = j20;
                jArr6[(((iE - 7) & i44) + (i44 & 7)) >> 3] = j20;
                return iE;
            }
            i10 = i14 + 8;
            i9 = (i9 + i10) & i8;
            i4 = i17;
        }
    }

    public final int e(int i) {
        int i2 = this.c;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = (jArr[i5] >>> i6) | ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63));
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y17)) {
            return false;
        }
        y17 y17Var = (y17) obj;
        if (y17Var.d != this.d) {
            return false;
        }
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !y17Var.c(iArr[(i << 3) + i3])) {
                            return false;
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return true;
    }

    public final void f(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, x59.c(i)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = x59.a;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.a = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.e = x59.a(this.c) - this.d;
        this.b = new int[iMax];
    }

    public final boolean g(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.c;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            h(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final void h(int i) {
        this.d--;
        long[] jArr = this.a;
        int i2 = this.c;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        iHashCode = Integer.hashCode(iArr[(i << 3) + i3]) + iHashCode;
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return iHashCode;
                }
            }
            if (i == length) {
                return iHashCode;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[DONT_INVERT, PHI: r5
  0x0058: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:6:0x0021, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[LOOP:0: B:5:0x0013->B:21:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005d A[EDGE_INSN: B:26:0x005d->B:22:0x005d BREAK  A[LOOP:0: B:5:0x0013->B:21:0x005a], SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = iArr[(i << 3) + i4];
                            if (i2 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            if (i2 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            sb.append(i5);
                            i2++;
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ y17() {
        this(6);
    }
}
