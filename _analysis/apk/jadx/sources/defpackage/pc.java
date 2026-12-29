package defpackage;

import android.os.Parcel;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pc implements ws8 {
    public static final pc F;
    public static final pc G;
    public static final pc H;
    public static final pc I;
    public static final pc J;
    public static final pc K;
    public static final pc L;
    public static final pc M;
    public static final pc N;
    public final /* synthetic */ byte D;
    public final String E;

    static {
        byte b = 0;
        F = new pc("TINK", b);
        G = new pc("CRUNCHY", b);
        H = new pc("LEGACY", b);
        I = new pc("NO_PREFIX", b);
        byte b2 = 1;
        J = new pc("TINK", b2);
        K = new pc("CRUNCHY", b2);
        L = new pc("NO_PREFIX", b2);
        byte b3 = 2;
        M = new pc("FOLD", b3);
        N = new pc("HINGE", b3);
    }

    public pc(String str) {
        this.D = (byte) 5;
        if (TextUtils.isEmpty(str)) {
            nb9.e();
            throw null;
        }
        this.E = str;
    }

    public static pc a(yp7 yp7Var) {
        String str;
        yp7Var.N(2);
        int iZ = yp7Var.z();
        int i = iZ >> 1;
        byte b = 3;
        int iZ2 = ((iZ & 1) << 5) | ((yp7Var.z() >> 3) & 31);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        return new pc(rz1.n(sb, iZ2 < 10 ? ".0" : ".", iZ2), b);
    }

    @Override // defpackage.ws8
    public final void accept(Object obj, Object obj2) {
        int i = toc.k;
        poc pocVar = new poc((tda) obj2);
        xoc xocVar = (xoc) ((yoc) obj).m();
        Parcel parcelE = xocVar.E();
        tcc.c(parcelE, pocVar);
        parcelE.writeString(this.E);
        xocVar.G(parcelE, 5);
    }

    public final String toString() {
        byte b = this.D;
        String str = this.E;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 4:
                return str;
            case 3:
            case 5:
            default:
                return super.toString();
            case 6:
                return hb6.l(new StringBuilder("<"), str, '>');
        }
    }

    public /* synthetic */ pc(String str, byte b) {
        this.D = b;
        this.E = str;
    }
}
