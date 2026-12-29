package defpackage;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tta {
    public final int a;
    public final String b;
    public final int c;
    public final wb4[] d;
    public int e;

    static {
        String str = iib.a;
    }

    public tta(String str, wb4... wb4VarArr) {
        i6c.p(wb4VarArr.length > 0);
        this.b = str;
        this.d = wb4VarArr;
        this.a = wb4VarArr.length;
        String str2 = wb4VarArr[0].p;
        this.c = TextUtils.isEmpty(str2) ? tv6.h(wb4VarArr[0].o) : tv6.h(str2);
        String str3 = wb4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = wb4VarArr[0].f | c91.BATCH_SIZE;
        for (int i2 = 1; i2 < wb4VarArr.length; i2++) {
            String str4 = wb4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b(i2, "languages", wb4VarArr[0].d, wb4VarArr[i2].d);
                return;
            } else {
                if (i != (wb4VarArr[i2].f | c91.BATCH_SIZE)) {
                    b(i2, "role flags", Integer.toBinaryString(wb4VarArr[0].f), Integer.toBinaryString(wb4VarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static void b(int i, String str, String str2, String str3) {
        StringBuilder sbS = rz1.s("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbS.append(str3);
        sbS.append("' (track ");
        sbS.append(i);
        sbS.append(")");
        c6c.u("", new IllegalStateException(sbS.toString()));
    }

    public final int a(wb4 wb4Var) {
        int i = 0;
        while (true) {
            wb4[] wb4VarArr = this.d;
            if (i >= wb4VarArr.length) {
                return -1;
            }
            if (wb4Var == wb4VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tta.class == obj.getClass()) {
            tta ttaVar = (tta) obj;
            if (this.b.equals(ttaVar.b) && Arrays.equals(this.d, ttaVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.d) + ll7.e(527, 31, this.b);
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
