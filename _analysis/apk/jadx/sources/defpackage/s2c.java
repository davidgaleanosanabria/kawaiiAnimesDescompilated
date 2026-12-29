package defpackage;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s2c {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public final Object f;
    public Object g;

    public s2c(y3c y3cVar, Object[] objArr, StringBuilder sb) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = -1;
        ik1.w0(y3cVar, "context");
        this.e = y3cVar;
        this.d = 0;
        this.f = objArr;
        this.g = sb;
    }

    public static void f(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(a3c.a(obj));
        sb.append(s1.END_LIST);
    }

    public final void a() {
        if (this.c == 0) {
            return;
        }
        HashMap map = ((ozc) this.g).d;
        int[] iArr = (int[]) this.e;
        ozc ozcVar = (ozc) map.get(Integer.valueOf(iArr[this.b]));
        while (true) {
            int i = (ozcVar.b - ozcVar.a) + 1;
            int i2 = this.c;
            if (i > i2) {
                return;
            }
            int i3 = this.b + i;
            this.b = i3;
            this.g = ozcVar;
            int i4 = i2 - i;
            this.c = i4;
            if (i4 > 0) {
                ozcVar = (ozc) ozcVar.d.get(Integer.valueOf(iArr[i3]));
            }
        }
    }

    public final void b() {
        ozc ozcVar = ((ozc) this.g).c;
        if (ozcVar != null) {
            this.g = ozcVar;
        } else {
            this.g = (ozc) this.f;
            int i = this.c;
            if (i > 0) {
                this.c = i - 1;
            }
            if (this.d > 0) {
                this.b++;
            }
        }
        a();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0043  */
    /* JADX WARN: Code duplicated, block: B:37:0x0051  */
    /* JADX WARN: Code duplicated, block: B:60:0x008d  */
    public final void c(Object obj, u2c u2cVar, v2c v2cVar) {
        String simpleName;
        v2c v2cVar2;
        boolean zIsValidCodePoint;
        StringBuilder sb = (StringBuilder) this.g;
        int i = u2cVar.E;
        String string = u2cVar.G;
        int iZ = hb6.z(i);
        if (iZ != 0) {
            if (iZ == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iZ != 2) {
                if (iZ != 3) {
                    if (iZ != 4) {
                        throw null;
                    }
                    if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                        zIsValidCodePoint = true;
                    } else {
                        zIsValidCodePoint = false;
                    }
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                    zIsValidCodePoint = true;
                } else {
                    zIsValidCodePoint = false;
                }
            } else if (obj instanceof Character) {
                zIsValidCodePoint = true;
            } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
            } else {
                zIsValidCodePoint = false;
            }
            if (!zIsValidCodePoint) {
                f(sb, obj, string);
                return;
            }
        }
        int iOrdinal = u2cVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (v2cVar.a()) {
                    sb.append(obj);
                    return;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 5) {
                        if (v2cVar.a()) {
                            v2cVar2 = v2cVar;
                        } else {
                            int i2 = v2cVar.a;
                            int i3 = i2 & 128;
                            if (i3 == 0) {
                                v2cVar2 = v2c.e;
                            } else if (i3 == i2 && v2cVar.b == -1 && v2cVar.c == -1) {
                                v2cVar2 = v2cVar;
                            } else {
                                v2cVar2 = new v2c(i3, -1, -1);
                            }
                        }
                        if (v2cVar2.equals(v2cVar)) {
                            Number number = (Number) obj;
                            Locale locale = a3c.a;
                            boolean zC = v2cVar.c();
                            long jLongValue = number.longValue();
                            if (number instanceof Long) {
                                a3c.b(sb, jLongValue, zC);
                                return;
                            }
                            if (number instanceof Integer) {
                                a3c.b(sb, jLongValue & 4294967295L, zC);
                                return;
                            }
                            if (number instanceof Byte) {
                                a3c.b(sb, jLongValue & 255, zC);
                                return;
                            }
                            if (number instanceof Short) {
                                a3c.b(sb, jLongValue & 65535, zC);
                                return;
                            }
                            if (!(number instanceof BigInteger)) {
                                fi3.n("unsupported number type: ".concat(String.valueOf(number.getClass())));
                                return;
                            }
                            String string2 = ((BigInteger) number).toString(16);
                            if (zC) {
                                string2 = string2.toUpperCase(a3c.a);
                            }
                            sb.append(string2);
                            return;
                        }
                    }
                } else if (v2cVar.a()) {
                    sb.append(obj);
                    return;
                }
            } else if (v2cVar.a()) {
                if (obj instanceof Character) {
                    sb.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb.append((char) iIntValue);
                    return;
                } else {
                    sb.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else {
            if (obj instanceof Formattable) {
                Formattable formattable = (Formattable) obj;
                Locale locale2 = a3c.a;
                int i4 = v2cVar.a;
                int i5 = i4 & 162;
                if (i5 != 0) {
                    i5 = ((i4 & 32) == 0 ? 0 : 1) | ((i4 & 128) != 0 ? 2 : 0) | ((i4 & 2) == 0 ? 0 : 4);
                }
                int length = sb.length();
                Formatter formatter = new Formatter(sb, a3c.a);
                try {
                    formattable.formatTo(formatter, i5, v2cVar.b, v2cVar.c);
                    return;
                } catch (RuntimeException e) {
                    sb.setLength(length);
                    try {
                        Appendable appendableOut = formatter.out();
                        try {
                            simpleName = e.toString();
                        } catch (RuntimeException e2) {
                            simpleName = e2.getClass().getSimpleName();
                        }
                        appendableOut.append(a3c.c(formattable, simpleName));
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            }
            if (v2cVar.a()) {
                sb.append(a3c.a(obj));
                return;
            }
        }
        if (!v2cVar.a()) {
            int i6 = u2cVar.D;
            if (v2cVar.c()) {
                i6 &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            v2cVar.d(sb2);
            sb2.append((char) i6);
            string = sb2.toString();
        }
        sb.append(String.format(a3c.a, string, obj));
    }

    public final void d(ozc ozcVar, StringBuilder sb) {
        for (ozc ozcVar2 : ozcVar.d.values()) {
            sb.append("  ");
            sb.append(ozcVar);
            sb.append(" -> ");
            sb.append(ozcVar2);
            sb.append(" [label=\"");
            int[] iArr = (int[]) this.e;
            sb.append(Arrays.toString(Arrays.copyOfRange(iArr, ozcVar2.a, Math.min(iArr.length, ozcVar2.b + 1))));
            sb.append("\"]\n");
            d(ozcVar2, sb);
        }
    }

    public final boolean e(int i, int i2, int i3, int i4) {
        if (i < 0 || i3 < 0) {
            return false;
        }
        int[] iArr = (int[]) this.e;
        int length = iArr.length;
        int iMin = Math.min(length, i2);
        if (iMin - i != Math.min(length, i4) - i3) {
            return false;
        }
        for (int i5 = i; i5 <= iMin; i5++) {
            if (iArr[i5] != iArr[(i3 + i5) - i]) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("digraph {\n");
                d((ozc) this.f, sb);
                sb.append(s1.END_OBJ);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public s2c(int[] iArr) {
        this.a = (byte) 1;
        this.e = iArr;
        ozc ozcVar = new ozc(-1, -1);
        this.f = ozcVar;
        this.g = ozcVar;
    }
}
