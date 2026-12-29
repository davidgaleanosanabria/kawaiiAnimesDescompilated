package defpackage;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wv8 implements xv8 {
    public final String a;
    public final int b;
    public final InetAddress c;

    public wv8(String str, int i, InetAddress inetAddress) {
        this.a = str;
        this.b = i;
        this.c = inetAddress;
    }

    @Override // defpackage.xv8
    public final int a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv8)) {
            return false;
        }
        wv8 wv8Var = (wv8) obj;
        return this.a.equals(wv8Var.a) && this.b == wv8Var.b && this.c.equals(wv8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rz1.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "IpAddress(name=" + this.a + ", timeToLive=" + this.b + ", address=" + this.c + ')';
    }
}
