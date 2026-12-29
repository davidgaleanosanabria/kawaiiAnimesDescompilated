package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zic {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final Bundle e;

    public zic(long j, long j2, Bundle bundle, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.e = bundle;
        this.c = j;
        this.d = j2;
    }

    public static zic a(bcc bccVar) {
        String str = bccVar.D;
        String str2 = bccVar.F;
        return new zic(bccVar.G, bccVar.H, bccVar.E.l(), str, str2);
    }

    public final bcc b() {
        qbc qbcVar = new qbc(new Bundle(this.e));
        return new bcc(this.a, qbcVar, this.b, this.c, this.d);
    }

    public final String toString() {
        String string = this.e.toString();
        String str = this.b;
        int length = String.valueOf(str).length();
        String str2 = this.a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        rz1.z(sb, "origin=", str, ",name=", str2);
        return rz1.o(sb, ",params=", string);
    }
}
