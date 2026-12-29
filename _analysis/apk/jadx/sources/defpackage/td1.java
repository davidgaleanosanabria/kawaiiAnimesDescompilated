package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class td1 implements Serializable, Comparable {
    public static final td1 G = new td1(new byte[0]);
    public final byte[] D;
    public transient int E;
    public transient String F;

    public td1(byte[] bArr) {
        bArr.getClass();
        this.D = bArr;
    }

    public static int h(td1 td1Var, td1 td1Var2) {
        td1Var.getClass();
        td1Var2.getClass();
        return td1Var.g(0, td1Var2.D);
    }

    public static int l(td1 td1Var, td1 td1Var2) {
        int iE = td1Var.e();
        td1Var.getClass();
        td1Var2.getClass();
        return td1Var.k(iE, td1Var2.D);
    }

    public static td1 q(td1 td1Var, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = td1Var.e();
        }
        return td1Var.p(i, i2);
    }

    public String a() {
        return a.a(this.D, true, a.a);
    }

    public String b() {
        return a.a(this.D, false, a.b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(td1 td1Var) {
        td1Var.getClass();
        int iE = e();
        int iE2 = td1Var.e();
        int iMin = Math.min(iE, iE2);
        for (int i = 0; i < iMin; i++) {
            int iJ = j(i) & 255;
            int iJ2 = td1Var.j(i) & 255;
            if (iJ != iJ2) {
                return iJ < iJ2 ? -1 : 1;
            }
        }
        if (iE == iE2) {
            return 0;
        }
        return iE < iE2 ? -1 : 1;
    }

    public td1 d(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.D, 0, e());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new td1(bArrDigest);
    }

    public int e() {
        return this.D.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof td1) {
            td1 td1Var = (td1) obj;
            int iE = td1Var.e();
            byte[] bArr = this.D;
            if (iE == bArr.length && td1Var.m(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        byte[] bArr = this.D;
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = ol.a;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public int g(int i, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = this.D;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax > length) {
            return -1;
        }
        while (!fpc.c(iMax, 0, bArr.length, bArr2, bArr)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public int hashCode() {
        int i = this.E;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.D);
        this.E = iHashCode;
        return iHashCode;
    }

    public byte[] i() {
        return this.D;
    }

    public byte j(int i) {
        return this.D[i];
    }

    public int k(int i, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = this.D;
        for (int iMin = Math.min(i, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (fpc.c(iMin, 0, bArr.length, bArr2, bArr)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean m(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.D;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && fpc.c(i, i2, i3, bArr2, bArr);
    }

    public boolean n(int i, td1 td1Var, int i2) {
        td1Var.getClass();
        return td1Var.m(0, i, i2, this.D);
    }

    public String o(Charset charset) {
        charset.getClass();
        return new String(this.D, charset);
    }

    public td1 p(int i, int i2) {
        if (i < 0) {
            fi3.j("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.D;
        if (i2 > bArr.length) {
            nb9.g(dl4.q(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (i2 - i >= 0) {
            return (i == 0 && i2 == bArr.length) ? this : new td1(oj0.a0(bArr, i, i2));
        }
        fi3.j("endIndex < beginIndex");
        return null;
    }

    public td1 r() {
        int i = 0;
        while (true) {
            byte[] bArr = this.D;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new td1(bArrCopyOf);
            }
            i++;
        }
    }

    public byte[] s() {
        byte[] bArr = this.D;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final String t() {
        String str = this.F;
        if (str != null) {
            return str;
        }
        byte[] bArrI = i();
        bArrI.getClass();
        String str2 = new String(bArrI, kr1.a);
        this.F = str2;
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x019a A[EDGE_INSN: B:163:0x019a->B:164:0x019b BREAK  A[LOOP:0: B:7:0x000e->B:224:0x000e]] */
    public String toString() {
        byte b;
        int i;
        td1 td1Var = this;
        byte[] bArr = td1Var.D;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i2 < length) {
            byte b2 = bArr[i2];
            if (b2 < 0) {
                if ((b2 >> 5) != -2) {
                    if ((b2 >> 4) != -2) {
                        if ((b2 >> 3) != -2) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i5 = i2 + 3;
                        if (length > i5) {
                            byte b3 = bArr[i2 + 1];
                            if ((b3 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b4 = bArr[i2 + 2];
                            if ((b4 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b5 = bArr[i5];
                            if ((b5 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i6 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << 18);
                            if (i6 <= 1114111) {
                                if (55296 <= i6 && i6 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                if (i6 >= 65536) {
                                    i = i4 + 1;
                                    if (i4 != 64) {
                                        if ((i6 != 10 && i6 != 13 && ((i6 >= 0 && i6 < 32) || (127 <= i6 && i6 < 160))) || i6 == 65533) {
                                            i3 = -1;
                                            break;
                                        }
                                        i3 += i6 < 65536 ? 1 : 2;
                                        i2 += 4;
                                        i4 = i;
                                    } else {
                                        break;
                                    }
                                } else {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        int i7 = i2 + 2;
                        if (length > i7) {
                            byte b6 = bArr[i2 + 1];
                            if ((b6 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b7 = bArr[i7];
                            if ((b7 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i8 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b2 << 12);
                            if (i8 >= 2048) {
                                if (55296 <= i8 && i8 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                i = i4 + 1;
                                if (i4 != 64) {
                                    if ((i8 != 10 && i8 != 13 && ((i8 >= 0 && i8 < 32) || (127 <= i8 && i8 < 160))) || i8 == 65533) {
                                        i3 = -1;
                                        break;
                                    }
                                    i3 += i8 < 65536 ? 1 : 2;
                                    i2 += 3;
                                    i4 = i;
                                } else {
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    }
                } else {
                    int i9 = i2 + 1;
                    if (length > i9) {
                        byte b8 = bArr[i9];
                        if ((b8 & 192) != 128) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i10 = (b8 ^ 3968) ^ (b2 << 6);
                        if (i10 >= 128) {
                            i = i4 + 1;
                            if (i4 != 64) {
                                if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                    i3 = -1;
                                    break;
                                }
                                i3 += i10 < 65536 ? 1 : 2;
                                i2 += 2;
                                i4 = i;
                            } else {
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        if (i4 == 64) {
                            break;
                        }
                        i3 = -1;
                        break;
                    }
                }
            } else {
                int i11 = i4 + 1;
                if (i4 != 64) {
                    if ((b2 == 10 || b2 == 13 || ((b2 < 0 || b2 >= 32) && (127 > b2 || b2 >= 160))) && b2 != 65533) {
                        i3 += b2 < 65536 ? 1 : 2;
                        i2++;
                        while (true) {
                            i4 = i11;
                            if (i2 < length && (b = bArr[i2]) >= 0) {
                                i2++;
                                i11 = i4 + 1;
                                if (i4 == 64) {
                                    break loop0;
                                }
                                if ((b == 10 || b == 13 || ((b < 0 || b >= 32) && (127 > b || b >= 160))) && b != 65533) {
                                    i3 += b < 65536 ? 1 : 2;
                                }
                            }
                        }
                    }
                    i3 = -1;
                    break;
                }
                break;
            }
        }
        if (i3 != -1) {
            String strT = td1Var.t();
            String strA0 = y5a.A0(y5a.A0(y5a.A0(strT.substring(0, i3), "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i3 >= strT.length()) {
                return ll7.o("[text=", strA0, s1.END_LIST);
            }
            return "[size=" + bArr.length + " text=" + strA0 + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + td1Var.f() + s1.END_LIST;
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            nb9.g(dl4.q(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (64 != bArr.length) {
            td1Var = new td1(oj0.a0(bArr, 0, 64));
        }
        sb.append(td1Var.f());
        sb.append("…]");
        return sb.toString();
    }

    public void u(o81 o81Var, int i) {
        o81Var.write(this.D, 0, i);
    }
}
