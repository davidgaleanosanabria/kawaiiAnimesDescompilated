package defpackage;

import android.text.TextUtils;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class myc implements Closeable {
    public final myc D = null;
    public final UUID E;
    public final String F;
    public final String G;
    public Thread H;

    public myc(String str, UUID uuid, String str2, pzc pzcVar) {
        this.G = str;
        this.E = uuid;
        this.F = str2;
        pzcVar.getClass();
        this.H = Thread.currentThread();
    }

    public static String b(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        pzc pzcVarC = azc.c();
        myc mycVar = pzcVarC.b;
        String str = this.G;
        if (mycVar == null) {
            throw new ox1(ll7.q(new StringBuilder(str.length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."), (byte) 12);
        }
        if (this == mycVar) {
            azc.b(pzcVarC, mycVar.D);
            this.H = null;
            return;
        }
        String str2 = mycVar.G;
        StringBuilder sb = new StringBuilder(str.length() + 79 + str2.length() + 1);
        rz1.z(sb, "Tried to end span ", str, ", but that span is not the current span. The current span is ", str2);
        sb.append('.');
        throw new ox1(sb.toString(), (byte) 13);
    }

    public mzc d() {
        return lzc.e;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0209  */
    /* JADX WARN: Code duplicated, block: B:91:0x025e  */
    public final String toString() {
        yw0 yw0Var;
        int i;
        int i2;
        int i3;
        Iterator it;
        nzc nzcVar;
        int i4;
        ozc ozcVar;
        AtomicReference atomicReference = azc.a;
        myc mycVar = this;
        int i5 = 0;
        int length = 0;
        while (mycVar != null) {
            i5++;
            length += mycVar.G.length();
            mycVar = mycVar.D;
            if (mycVar != null) {
                length += 4;
            }
        }
        if (i5 > 250) {
            String[] strArr = new String[i5];
            myc mycVar2 = this;
            for (int i6 = i5 - 1; i6 >= 0; i6--) {
                strArr[i6] = mycVar2.G;
                mycVar2 = mycVar2.D;
            }
            ht htVarA = yr8.a();
            int i7 = 1;
            ecb ecbVarQ = (i5 != 0 ? i5 != 1 ? k45.u(i5, (Object[]) strArr.clone()) : new er9(strArr[0]) : as8.M).iterator();
            int i8 = 0;
            while (ecbVarQ.hasNext()) {
                htVarA.h(ecbVarQ.next(), Integer.valueOf(i8));
                i8++;
            }
            yr8 yr8VarB = htVarA.b(true);
            int i9 = yr8VarB.I;
            int i10 = i5 >> 2;
            if (i9 <= i10) {
                int i11 = i5 + 1;
                int[] iArr = new int[i11];
                for (int i12 = 0; i12 < i5; i12++) {
                    iArr[i12] = ((Integer) yr8VarB.get(strArr[i12])).intValue();
                }
                iArr[i5] = i9;
                s2c s2cVar = new s2c(iArr);
                int i13 = 0;
                while (true) {
                    i = -1;
                    if (i13 >= i11) {
                        break;
                    }
                    s2cVar.d += i7;
                    int i14 = iArr[i13];
                    while (true) {
                        ozc ozcVar2 = null;
                        while (true) {
                            if (s2cVar.d <= 0) {
                                i4 = i7;
                                break;
                            }
                            int i15 = s2cVar.c;
                            ozcVar = (ozc) s2cVar.g;
                            i4 = i7;
                            if (i15 == 0) {
                                break;
                            }
                            int i16 = ((ozc) ozcVar.d.get(Integer.valueOf(iArr[s2cVar.b]))).a;
                            int i17 = s2cVar.c;
                            if (iArr[i16 + i17] == i14) {
                                if (ozcVar2 != null) {
                                    ozcVar2.c = (ozc) s2cVar.g;
                                }
                                s2cVar.c = i17 + 1;
                                s2cVar.a();
                                break;
                            }
                            ozc ozcVar3 = (ozc) ((ozc) s2cVar.g).d.get(Integer.valueOf(iArr[s2cVar.b]));
                            int i18 = ozcVar3.a;
                            int i19 = i;
                            ozc ozcVar4 = new ozc(i18, (s2cVar.c + i18) - 1);
                            ((ozc) s2cVar.g).d.put(Integer.valueOf(iArr[s2cVar.b]), ozcVar4);
                            int i20 = ozcVar4.b + 1;
                            Integer numValueOf = Integer.valueOf(iArr[i20]);
                            HashMap map = ozcVar4.d;
                            map.put(numValueOf, ozcVar3);
                            ozcVar3.a = i20;
                            if (ozcVar2 != null) {
                                ozcVar2.c = ozcVar4;
                            }
                            map.put(Integer.valueOf(i14), new ozc(i13, 1073741824));
                            s2cVar.d--;
                            s2cVar.b();
                            ozcVar2 = ozcVar4;
                            i7 = i4;
                            i = i19;
                        }
                        HashMap map2 = ozcVar.d;
                        Integer numValueOf2 = Integer.valueOf(i14);
                        if (map2.containsKey(numValueOf2)) {
                            if (ozcVar2 != null) {
                                ozcVar2.c = (ozc) s2cVar.g;
                            }
                            s2cVar.b = i13;
                            s2cVar.c++;
                            s2cVar.a();
                            break;
                        }
                        ((ozc) s2cVar.g).d.put(numValueOf2, new ozc(i13, 1073741824));
                        if (ozcVar2 != null) {
                            ozcVar2.c = (ozc) s2cVar.g;
                        }
                        s2cVar.d += i;
                        s2cVar.b();
                        i7 = i4;
                    }
                    i13++;
                    i7 = i4;
                }
                int i21 = i7;
                ArrayDeque arrayDeque = new ArrayDeque();
                ozc ozcVar5 = (ozc) s2cVar.f;
                nzc nzcVar2 = new nzc(ozcVar5, 0, i, i);
                arrayDeque.push(nzcVar2);
                while (!arrayDeque.isEmpty()) {
                    nzc nzcVar3 = (nzc) arrayDeque.pop();
                    Iterator it2 = nzcVar3.d.d.values().iterator();
                    while (it2.hasNext()) {
                        ozc ozcVar6 = (ozc) it2.next();
                        int i22 = nzcVar3.b;
                        int i23 = nzcVar3.c;
                        int i24 = ozcVar6.a;
                        ozc ozcVar7 = ozcVar5;
                        int i25 = ozcVar6.b;
                        if (s2cVar.e(i22, i23, i24, i25)) {
                            it = it2;
                        } else {
                            if (ozcVar6.d.isEmpty()) {
                                int i26 = ozcVar6.a;
                                it = it2;
                                if (s2cVar.e(i22, i23, i26, (i26 + i23) - i22)) {
                                }
                                if (nzcVar2.a < nzcVar.a) {
                                    nzcVar2 = nzcVar;
                                }
                                arrayDeque.push(nzcVar);
                                ozcVar5 = ozcVar7;
                                it2 = it;
                                i21 = 1;
                            } else {
                                it = it2;
                            }
                            nzcVar = new nzc(ozcVar6, i21, ozcVar6.a, i25);
                            if (nzcVar2.a < nzcVar.a) {
                                nzcVar2 = nzcVar;
                            }
                            arrayDeque.push(nzcVar);
                            ozcVar5 = ozcVar7;
                            it2 = it;
                            i21 = 1;
                        }
                        nzcVar = new nzc(ozcVar6, nzcVar3.a + i21, i22, i23);
                        if (nzcVar2.a < nzcVar.a) {
                            nzcVar2 = nzcVar;
                        }
                        arrayDeque.push(nzcVar);
                        ozcVar5 = ozcVar7;
                        it2 = it;
                        i21 = 1;
                    }
                    i21 = 1;
                }
                int iMin = Math.min(iArr.length, nzcVar2.c + 1);
                int i27 = 0;
                loop9: while (true) {
                    i2 = nzcVar2.b;
                    i3 = iMin - i2;
                    ozcVar5 = (ozc) ozcVar5.d.get(Integer.valueOf(iArr[(i27 % i3) + i2]));
                    if (ozcVar5 == null) {
                        break;
                    }
                    for (int i28 = ozcVar5.a; i28 < ozcVar5.b + 1 && i28 < iArr.length; i28++) {
                        if (iArr[(i27 % i3) + i2] != iArr[i28]) {
                            break loop9;
                        }
                        i27++;
                    }
                }
                int i29 = i27 / i3;
                yw0 yw0Var2 = new yw0(i2, iMin, i29);
                if (i3 * i29 < i10) {
                    yw0Var = null;
                } else {
                    yw0Var = yw0Var2;
                }
            } else {
                yw0Var = null;
            }
            String strConcat = "";
            if (yw0Var != null) {
                int i30 = yw0Var.a;
                String strConcat2 = i30 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i30))).concat(" -> ") : "";
                int i31 = yw0Var.b;
                int i32 = yw0Var.c;
                int i33 = ((i31 - i30) * i32) + i30;
                strConcat = i33 < i5 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i33, i5)))) : "";
                String strJoin = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i30, i31));
                Locale locale = Locale.US;
                strConcat = strConcat2 + "{" + strJoin + "}x" + i32 + strConcat;
            }
            if (!strConcat.isEmpty()) {
                return strConcat;
            }
        }
        char[] cArr = new char[length];
        myc mycVar3 = this;
        while (mycVar3 != null) {
            String str = mycVar3.G;
            length -= str.length();
            str.getChars(0, str.length(), cArr, length);
            mycVar3 = mycVar3.D;
            if (mycVar3 != null) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }
}
