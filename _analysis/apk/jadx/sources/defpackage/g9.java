package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g9 {
    public final int a;
    public final Uri[] b;
    public final ap6[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final h9[] g;

    static {
        String str = iib.a;
    }

    public g9(int i, int[] iArr, ap6[] ap6VarArr, long[] jArr, String[] strArr, h9[] h9VarArr) {
        Uri uri;
        int i2 = 0;
        i6c.p(iArr.length == ap6VarArr.length);
        i6c.p(iArr.length == h9VarArr.length);
        this.a = i;
        this.d = iArr;
        this.c = ap6VarArr;
        this.e = jArr;
        this.b = new Uri[ap6VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i2 >= uriArr.length) {
                this.f = strArr;
                this.g = h9VarArr;
                return;
            }
            ap6 ap6Var = ap6VarArr[i2];
            if (ap6Var == null) {
                uri = null;
            } else {
                xo6 xo6Var = ap6Var.b;
                xo6Var.getClass();
                uri = xo6Var.a;
            }
            uriArr[i2] = uri;
            i2++;
        }
    }

    public final int a(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.d;
            if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g9.class != obj.getClass()) {
            return false;
        }
        g9 g9Var = (g9) obj;
        return this.a == g9Var.a && Arrays.equals(this.c, g9Var.c) && Arrays.equals(this.d, g9Var.d) && Arrays.equals(this.e, g9Var.e) && Arrays.equals(this.f, g9Var.f) && Arrays.equals(this.g, g9Var.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
