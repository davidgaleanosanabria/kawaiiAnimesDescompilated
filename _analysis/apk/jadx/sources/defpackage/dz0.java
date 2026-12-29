package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class dz0 {
    public static final bz0 e = new bz0(-1, false, false);
    public static final byte[] f = {13, 10};
    public static final dz0 g = new dz0(-1, true, false);
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;

    static {
        new dz0(76, false, true);
        new dz0(64, false, true);
    }

    public dz0(int i, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = i;
        if (z && z2) {
            fi3.j("Failed requirement.");
            throw null;
        }
        this.d = i / 4;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0137 A[EDGE_INSN: B:123:0x0137->B:72:0x0137 BREAK  A[LOOP:1: B:68:0x0128->B:71:0x0134], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:61:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124  */
    /* JADX WARN: Code duplicated, block: B:68:0x0128 A[ADDED_TO_REGION, LOOP:1: B:68:0x0128->B:71:0x0134, LOOP_START, PHI: r13
  0x0128: PHI (r13v15 int) = (r13v12 int), (r13v16 int) binds: [B:67:0x0126, B:71:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0134 A[LOOP:1: B:68:0x0128->B:71:0x0134, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x014c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0152  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x015e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:0x019b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ad  */
    public static byte[] a(dz0 dz0Var, CharSequence charSequence, int i, int i2) {
        byte[] bytes;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        int i12 = (i2 & 2) != 0 ? 0 : i;
        int length = charSequence.length();
        dz0Var.getClass();
        boolean z = dz0Var.b;
        charSequence.getClass();
        if (charSequence instanceof String) {
            String str = (String) charSequence;
            qh0.j(i12, length, str.length());
            bytes = str.substring(i12, length).getBytes(kr1.e);
            bytes.getClass();
        } else {
            qh0.j(i12, length, charSequence.length());
            byte[] bArr = new byte[length - i12];
            int i13 = 0;
            while (i12 < length) {
                char cCharAt = charSequence.charAt(i12);
                if (cCharAt <= 255) {
                    bArr[i13] = (byte) cCharAt;
                    i13++;
                } else {
                    bArr[i13] = 63;
                    i13++;
                }
                i12++;
            }
            bytes = bArr;
        }
        int length2 = bytes.length;
        qh0.j(0, length2, bytes.length);
        int i14 = 1;
        int i15 = -2;
        if (length2 == 0) {
            i4 = 0;
        } else {
            if (length2 == 1) {
                fi3.j(dl4.g(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                return null;
            }
            if (z) {
                i3 = length2;
                for (int i16 = 0; i16 < length2; i16++) {
                    int i17 = fz0.b[bytes[i16] & 255];
                    if (i17 < 0) {
                        if (i17 == -2) {
                            i3 -= length2 - i16;
                            break;
                        }
                        i3--;
                    }
                }
            } else if (bytes[length2 - 1] == 61) {
                i3 = length2 - 1;
                if (bytes[length2 - 2] == 61) {
                    i3 = length2 - 2;
                }
            } else {
                i3 = length2;
            }
            i4 = (int) ((((long) i3) * 6) / 8);
        }
        byte[] bArr2 = new byte[i4];
        int[] iArr2 = dz0Var.a ? fz0.d : fz0.b;
        int i18 = -8;
        int i19 = 0;
        int i20 = 0;
        int i21 = -8;
        while (true) {
            i14 = i14;
            if (i19 >= length2) {
                i5 = 0;
                break;
            }
            if (i21 == i18) {
                i6 = 8;
                int i22 = i19 + 3;
                if (i22 < length2) {
                    iArr = iArr2;
                    int i23 = i19 + 4;
                    int i24 = (iArr2[bytes[i19] & 255] << 18) | (iArr2[bytes[i19 + 1] & 255] << 12) | (iArr[bytes[i19 + 2] & 255] << 6) | iArr[bytes[i22] & 255];
                    if (i24 >= 0) {
                        bArr2[i11] = (byte) (i24 >> 16);
                        int i25 = i11 + 2;
                        bArr2[i11 + 1] = (byte) (i24 >> 8);
                        i11 += 3;
                        bArr2[i25] = (byte) i24;
                        i14 = i14;
                        iArr2 = iArr;
                        i19 = i23;
                    }
                    i15 = -2;
                    i18 = -8;
                }
                i7 = bytes[i19] & 255;
                i8 = iArr[i7];
                if (i8 < 0) {
                    i19++;
                    i20 = (i20 << 6) | i8;
                    i9 = i21 + 6;
                    if (i9 >= 0) {
                        bArr2[i11] = (byte) (i20 >>> i9);
                        i20 &= (i14 << i9) - 1;
                        i21 -= 2;
                        i11++;
                    } else {
                        i21 = i9;
                    }
                } else {
                    if (i8 == -2) {
                        if (i21 != -8) {
                            fi3.j(dl4.g(i19, "Redundant pad character at index "));
                            return null;
                        }
                        if (i21 == -6) {
                            i19++;
                        } else if (i21 == -4) {
                            if (i21 != -2) {
                                fi3.n("Unreachable");
                                return null;
                            }
                            i19++;
                        } else {
                            i10 = i19 + 1;
                            if (z) {
                                while (i10 < length2) {
                                    if (fz0.b[bytes[i10] & 255] == -1) {
                                        break;
                                    }
                                    i10++;
                                }
                            }
                            if (i10 != length2 || bytes[i10] != 61) {
                                fi3.j(dl4.g(i10, "Missing one pad character at index "));
                                return null;
                            }
                            i19 = i10 + 1;
                        }
                        i5 = i14;
                        i15 = -2;
                        break;
                    }
                    if (z) {
                        char c = (char) i7;
                        g95.l(i6);
                        String string = Integer.toString(i7, i6);
                        string.getClass();
                        throw new IllegalArgumentException("Invalid symbol '" + c + "'(" + string + ") at index " + i19);
                    }
                    i19++;
                }
                iArr2 = iArr;
                i15 = -2;
                i18 = -8;
            } else {
                i6 = 8;
            }
            iArr = iArr2;
            i7 = bytes[i19] & 255;
            i8 = iArr[i7];
            if (i8 < 0) {
                i19++;
                i20 = (i20 << 6) | i8;
                i9 = i21 + 6;
                if (i9 >= 0) {
                    bArr2[i11] = (byte) (i20 >>> i9);
                    i20 &= (i14 << i9) - 1;
                    i21 -= 2;
                    i11++;
                } else {
                    i21 = i9;
                }
            } else {
                if (i8 == -2) {
                    if (i21 != -8) {
                        fi3.j(dl4.g(i19, "Redundant pad character at index "));
                        return null;
                    }
                    if (i21 == -6) {
                        i19++;
                    } else {
                        if (i21 == -4) {
                            i10 = i19 + 1;
                            if (z) {
                                while (i10 < length2) {
                                    if (fz0.b[bytes[i10] & 255] == -1) {
                                        break;
                                        break;
                                    }
                                    i10++;
                                }
                            }
                            if (i10 != length2) {
                            }
                            fi3.j(dl4.g(i10, "Missing one pad character at index "));
                            return null;
                        }
                        if (i21 != -2) {
                            fi3.n("Unreachable");
                            return null;
                        }
                        i19++;
                    }
                    i5 = i14;
                    i15 = -2;
                    break;
                }
                if (z) {
                    char c2 = (char) i7;
                    g95.l(i6);
                    String string2 = Integer.toString(i7, i6);
                    string2.getClass();
                    throw new IllegalArgumentException("Invalid symbol '" + c2 + "'(" + string2 + ") at index " + i19);
                }
                i19++;
            }
            iArr2 = iArr;
            i15 = -2;
            i18 = -8;
        }
        if (i21 == i15) {
            fi3.j("The last unit of input does not have enough bits");
            return null;
        }
        if (i21 != -8 && i5 == 0) {
            fi3.j("The padding option is set to PRESENT, but the input is not properly padded");
            return null;
        }
        if (i20 != 0) {
            fi3.j("The pad bits must be zeros");
            return null;
        }
        if (z) {
            while (i19 < length2) {
                if (fz0.b[bytes[i19] & 255] != -1) {
                    break;
                }
                i19++;
            }
        }
        if (i19 >= length2) {
            if (i11 == i4) {
                return bArr2;
            }
            fi3.n("Check failed.");
            return null;
        }
        int i26 = bytes[i19] & 255;
        StringBuilder sb = new StringBuilder("Symbol '");
        sb.append((char) i26);
        sb.append("'(");
        g95.l(8);
        String string3 = Integer.toString(i26, 8);
        string3.getClass();
        sb.append(string3);
        sb.append(") at index ");
        fi3.j(rz1.l(sb, i19 - 1, " is prohibited after the pad character"));
        return null;
    }

    public final int b(int i) {
        int i2 = (i / 3) << 2;
        if (i % 3 != 0) {
            i2 += 4;
        }
        if (i2 < 0) {
            fi3.j("Input is too big");
            return 0;
        }
        if (this.b) {
            i2 += ((i2 - 1) / this.c) << 1;
        }
        if (i2 >= 0) {
            return i2;
        }
        fi3.j("Input is too big");
        return 0;
    }
}
