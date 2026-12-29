package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sh0 {
    public final String a;
    public final gi b;

    public sh0(String str, gi giVar) {
        hb6.v(str, Build.MODEL, Build.VERSION.RELEASE);
        this.a = str;
        this.b = giVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh0)) {
            return false;
        }
        sh0 sh0Var = (sh0) obj;
        if (!vc5.c(this.a, sh0Var.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!vc5.c(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return vc5.c(str2, str2) && this.b.equals(sh0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((hf6.LOG_ENVIRONMENT_PROD.hashCode() + ll7.e((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 49441082) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=4.0.2, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + hf6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
