package defpackage;

import android.net.Uri;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kt8 {
    public final sh0 a;
    public final xk2 b;

    public kt8(sh0 sh0Var, xk2 xk2Var) {
        sh0Var.getClass();
        xk2Var.getClass();
        this.a = sh0Var;
        this.b = xk2Var;
    }

    public final URL a() {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        sh0 sh0Var = this.a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(sh0Var.a).appendPath("settings");
        gi giVar = sh0Var.b;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", giVar.c).appendQueryParameter("display_version", giVar.b).build().toString());
    }
}
