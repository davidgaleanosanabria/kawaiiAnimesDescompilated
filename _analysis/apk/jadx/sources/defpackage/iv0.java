package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iv0 {
    public final String a;
    public final Integer b;
    public final sm3 c;
    public final long d;
    public final long e;
    public final HashMap f;
    public final Integer g;
    public final String h;
    public final byte[] i;
    public final byte[] j;
    public final ArrayList k;
    public final String l;

    public iv0(String str, Integer num, sm3 sm3Var, long j, long j2, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2, ArrayList arrayList, String str3) {
        this.a = str;
        this.b = num;
        this.c = sm3Var;
        this.d = j;
        this.e = j2;
        this.f = map;
        this.g = num2;
        this.h = str2;
        this.i = bArr;
        this.j = bArr2;
        this.k = arrayList;
        this.l = str3;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final i20 c() {
        i20 i20Var = new i20();
        String str = this.a;
        if (str == null) {
            l24.r("Null transportName");
            return null;
        }
        i20Var.D = str;
        i20Var.E = this.b;
        i20Var.J = this.g;
        i20Var.K = this.h;
        i20Var.L = this.i;
        i20Var.M = this.j;
        i20Var.N = this.k;
        i20Var.O = this.l;
        sm3 sm3Var = this.c;
        if (sm3Var == null) {
            l24.r("Null encodedPayload");
            return null;
        }
        i20Var.F = sm3Var;
        i20Var.G = Long.valueOf(this.d);
        i20Var.H = Long.valueOf(this.e);
        i20Var.I = new HashMap(this.f);
        return i20Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iv0)) {
            return false;
        }
        iv0 iv0Var = (iv0) obj;
        if (!this.a.equals(iv0Var.a)) {
            return false;
        }
        Integer num = iv0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.c.equals(iv0Var.c) || this.d != iv0Var.d || this.e != iv0Var.e || !this.f.equals(iv0Var.f)) {
            return false;
        }
        Integer num3 = iv0Var.g;
        Integer num4 = this.g;
        if (num4 == null) {
            if (num3 != null) {
                return false;
            }
        } else if (!num4.equals(num3)) {
            return false;
        }
        String str = iv0Var.h;
        String str2 = this.h;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!Arrays.equals(this.i, iv0Var.i) || !Arrays.equals(this.j, iv0Var.j)) {
            return false;
        }
        ArrayList arrayList = iv0Var.k;
        ArrayList arrayList2 = this.k;
        if (arrayList2 == null) {
            if (arrayList != null) {
                return false;
            }
        } else if (!arrayList2.equals(arrayList)) {
            return false;
        }
        String str3 = iv0Var.l;
        String str4 = this.l;
        if (str4 == null) {
            return str3 == null;
        }
        return str4.equals(str3);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        long j2 = this.e;
        int iHashCode3 = (((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f.hashCode()) * 1000003;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.h;
        int iHashCode5 = (((((iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ Arrays.hashCode(this.i)) * 1000003) ^ Arrays.hashCode(this.j)) * 1000003;
        ArrayList arrayList = this.k;
        int iHashCode6 = (iHashCode5 ^ (arrayList == null ? 0 : arrayList.hashCode())) * 1000003;
        String str2 = this.l;
        return iHashCode6 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventInternal{transportName=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", encodedPayload=");
        sb.append(this.c);
        sb.append(", eventMillis=");
        sb.append(this.d);
        sb.append(", uptimeMillis=");
        sb.append(this.e);
        sb.append(", autoMetadata=");
        sb.append(this.f);
        sb.append(", productId=");
        sb.append(this.g);
        sb.append(", pseudonymousId=");
        sb.append(this.h);
        sb.append(", experimentIdsClear=");
        sb.append(Arrays.toString(this.i));
        sb.append(", experimentIdsEncrypted=");
        sb.append(Arrays.toString(this.j));
        sb.append(", experimentIdsEncryptedList=");
        sb.append(this.k);
        sb.append(", pseudonymousIdUpdateReceiverClassName=");
        return rz1.o(sb, this.l, "}");
    }
}
