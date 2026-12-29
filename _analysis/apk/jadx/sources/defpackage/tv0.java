package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tv0 extends if6 {
    public final long a;
    public final Integer b;
    public final rt0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final wv0 h;
    public final kv0 i;

    public tv0(long j, Integer num, rt0 rt0Var, long j2, byte[] bArr, String str, long j3, wv0 wv0Var, kv0 kv0Var) {
        this.a = j;
        this.b = num;
        this.c = rt0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = wv0Var;
        this.i = kv0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof if6)) {
            return false;
        }
        if6 if6Var = (if6) obj;
        tv0 tv0Var = (tv0) if6Var;
        if (this.a != tv0Var.a) {
            return false;
        }
        Integer num = tv0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        rt0 rt0Var = tv0Var.c;
        rt0 rt0Var2 = this.c;
        if (rt0Var2 == null) {
            if (rt0Var != null) {
                return false;
            }
        } else if (!rt0Var2.equals(rt0Var)) {
            return false;
        }
        if (this.d != tv0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (if6Var instanceof tv0 ? (tv0) if6Var : tv0Var).e)) {
            return false;
        }
        String str = tv0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != tv0Var.g) {
            return false;
        }
        wv0 wv0Var = tv0Var.h;
        wv0 wv0Var2 = this.h;
        if (wv0Var2 == null) {
            if (wv0Var != null) {
                return false;
            }
        } else if (!wv0Var2.equals(wv0Var)) {
            return false;
        }
        kv0 kv0Var = tv0Var.i;
        kv0 kv0Var2 = this.i;
        if (kv0Var2 == null) {
            return kv0Var == null;
        }
        return kv0Var2.equals(kv0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        rt0 rt0Var = this.c;
        int iHashCode2 = (iHashCode ^ (rt0Var == null ? 0 : rt0Var.hashCode())) * 1000003;
        long j2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (iHashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        wv0 wv0Var = this.h;
        int iHashCode5 = (i2 ^ (wv0Var == null ? 0 : wv0Var.hashCode())) * 1000003;
        kv0 kv0Var = this.i;
        return iHashCode5 ^ (kv0Var != null ? kv0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
