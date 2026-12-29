package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class x20 implements wdb {
    public final Context a;
    public final hl2 b;
    public final b1a c;
    public final hm8 d;
    public zz9 e;
    public String f;
    public File g;
    public boolean h;

    public x20(Context context, hl2 hl2Var) {
        hl2Var.getClass();
        this.a = context;
        this.b = hl2Var;
        b1a b1aVarA = zzc.a(rdb.a);
        this.c = b1aVarA;
        this.d = s27.g(b1aVarA);
    }

    public final void a(String str) {
        str.getClass();
        zz9 zz9Var = this.e;
        if (zz9Var == null || !zz9Var.e()) {
            this.f = str;
            mj2 mj2Var = null;
            if (Build.VERSION.SDK_INT >= 26) {
                Context context = this.a;
                if (!context.getPackageManager().canRequestPackageInstalls()) {
                    b1a b1aVar = this.c;
                    Object value = b1aVar.getValue();
                    tdb tdbVar = tdb.a;
                    if (!vc5.c(value, tdbVar)) {
                        b1aVar.l(null, tdbVar);
                        return;
                    }
                    try {
                        this.h = true;
                        context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                        return;
                    } catch (Exception unused) {
                        this.h = false;
                        b1aVar.l(null, new qdb("No se pudo abrir el permiso de instalación. Actívalo en los ajustes de la app."));
                        return;
                    }
                }
            }
            this.e = q61.O(this.b, null, null, new sp(this, str, mj2Var, (byte) 4), 3);
        }
    }
}
