package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class au3 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public au3(long j, byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }

    public static au3 a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[eu3.E[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new au3(byteBufferWrap.array(), 4, 1);
    }

    public static au3 b(cu3 cu3Var, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[eu3.E[5]]);
        byteBufferWrap.order(byteOrder);
        cu3 cu3Var2 = new cu3[]{cu3Var}[0];
        byteBufferWrap.putInt((int) cu3Var2.a);
        byteBufferWrap.putInt((int) cu3Var2.b);
        return new au3(byteBufferWrap.array(), 5, 1);
    }

    public static au3 c(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[eu3.E[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i}[0]);
        return new au3(byteBufferWrap.array(), 3, 1);
    }

    public final double d(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objG instanceof String) {
            return Double.parseDouble((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof int[]) {
            int[] iArr = (int[]) objG;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof double[]) {
            double[] dArr = (double[]) objG;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof cu3[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        cu3[] cu3VarArr = (cu3[]) objG;
        if (cu3VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        cu3 cu3Var = cu3VarArr[0];
        return cu3Var.a / cu3Var.b;
    }

    public final int e(ByteOrder byteOrder) {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objG instanceof String) {
            return Integer.parseInt((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objG;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String f(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            return null;
        }
        if (objG instanceof String) {
            return (String) objG;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objG instanceof int[]) {
            int[] iArr = (int[]) objG;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objG instanceof double[]) {
            double[] dArr = (double[]) objG;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objG instanceof cu3[])) {
            return null;
        }
        cu3[] cu3VarArr = (cu3[]) objG;
        while (i < cu3VarArr.length) {
            sb.append(cu3VarArr[i].a);
            sb.append('/');
            sb.append(cu3VarArr[i].b);
            i++;
            if (i != cu3VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r11v11, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r11v13, types: [cu3[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v14, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v15, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v16, types: [cu3[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v17, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v18, types: [double[], java.io.Serializable] */
    public final Serializable g(ByteOrder byteOrder) throws Throwable {
        zt3 zt3Var;
        byte b;
        byte[] bArr = this.d;
        zt3 zt3Var2 = null;
        try {
            zt3Var = new zt3(bArr);
            try {
                zt3Var.F = byteOrder;
                int i = this.a;
                int length = 0;
                int i2 = this.b;
                switch (i) {
                    case 1:
                    case 6:
                        if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                            String str = new String(bArr, eu3.N);
                            try {
                                zt3Var.close();
                                break;
                            } catch (IOException unused) {
                            }
                            return str;
                        }
                        String str2 = new String(new char[]{(char) (b + 48)});
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused2) {
                        }
                        return str2;
                    case 2:
                    case 7:
                        if (i2 >= eu3.F.length) {
                            int i3 = 0;
                            while (true) {
                                byte[] bArr2 = eu3.F;
                                if (i3 >= bArr2.length) {
                                    length = bArr2.length;
                                } else if (bArr[i3] == bArr2[i3]) {
                                    i3++;
                                }
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        try {
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    String string = sb.toString();
                                    zt3Var.close();
                                    return string;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            zt3Var.close();
                            break;
                        } catch (IOException unused3) {
                        }
                        String string2 = sb.toString();
                        return string2;
                    case 3:
                        ?? r11 = new int[i2];
                        while (length < i2) {
                            r11[length] = zt3Var.readUnsignedShort();
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused4) {
                        }
                        return r11;
                    case 4:
                        ?? r12 = new long[i2];
                        while (length < i2) {
                            r12[length] = ((long) zt3Var.readInt()) & 4294967295L;
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused5) {
                        }
                        return r12;
                    case 5:
                        ?? r13 = new cu3[i2];
                        while (length < i2) {
                            r13[length] = new cu3(((long) zt3Var.readInt()) & 4294967295L, ((long) zt3Var.readInt()) & 4294967295L);
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused6) {
                        }
                        return r13;
                    case 8:
                        ?? r14 = new int[i2];
                        while (length < i2) {
                            r14[length] = zt3Var.readShort();
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused7) {
                        }
                        return r14;
                    case 9:
                        ?? r15 = new int[i2];
                        while (length < i2) {
                            r15[length] = zt3Var.readInt();
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused8) {
                        }
                        return r15;
                    case 10:
                        ?? r16 = new cu3[i2];
                        while (length < i2) {
                            r16[length] = new cu3(zt3Var.readInt(), zt3Var.readInt());
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused9) {
                        }
                        return r16;
                    case 11:
                        ?? r17 = new double[i2];
                        while (length < i2) {
                            r17[length] = zt3Var.readFloat();
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused10) {
                        }
                        return r17;
                    case 12:
                        ?? r18 = new double[i2];
                        while (length < i2) {
                            r18[length] = zt3Var.readDouble();
                            length++;
                        }
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused11) {
                        }
                        return r18;
                    default:
                        try {
                            zt3Var.close();
                            break;
                        } catch (IOException unused12) {
                        }
                        return null;
                }
            } catch (IOException unused13) {
                if (zt3Var != null) {
                    try {
                        zt3Var.close();
                    } catch (IOException unused14) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                zt3Var2 = zt3Var;
                if (zt3Var2 != null) {
                    try {
                        zt3Var2.close();
                    } catch (IOException unused15) {
                    }
                }
                throw th;
            }
        } catch (IOException unused16) {
            zt3Var = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(eu3.D[this.a]);
        sb.append(", data length:");
        return rz1.l(sb, this.d.length, ")");
    }

    public au3(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }
}
