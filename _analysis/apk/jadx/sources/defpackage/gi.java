package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gi {
    public final String a;
    public final String b;
    public final String c;
    public final r98 d;
    public final ArrayList e;

    public gi(String str, String str2, String str3, r98 r98Var, ArrayList arrayList) {
        hb6.v(str2, str3, Build.MANUFACTURER);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = r98Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi)) {
            return false;
        }
        gi giVar = (gi) obj;
        if (!this.a.equals(giVar.a) || !vc5.c(this.b, giVar.b) || !vc5.c(this.c, giVar.c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return vc5.c(str, str) && this.d.equals(giVar.d) && this.e.equals(giVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ll7.e(ll7.e(ll7.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
