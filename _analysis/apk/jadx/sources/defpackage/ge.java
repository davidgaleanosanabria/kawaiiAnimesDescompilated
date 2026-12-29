package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ge {
    public static final ge c;
    public static final ge d;
    public static final ge e;
    public static final ge f;
    public static final ge g;
    public static final ge h;
    public static final ge i;
    public static final ge j;
    public static final Object k = new Object();
    public static volatile yr8 l;
    public final /* synthetic */ byte a;
    public String b;

    static {
        byte b = 0;
        c = new ge("TINK", b);
        d = new ge("CRUNCHY", b);
        e = new ge("NO_PREFIX", b);
        byte b2 = 1;
        f = new ge("VERTICAL", b2);
        g = new ge("HORIZONTAL", b2);
        byte b3 = 2;
        h = new ge("ENABLED", b3);
        i = new ge("DISABLED", b3);
        j = new ge("DESTROYED", b3);
    }

    public ge(Context context, ztc ztcVar) {
        this.a = (byte) 3;
        this.b = ztcVar.u() ? opc.b(context, ztcVar.t()) : ztcVar.t();
    }

    public static void b(yx1 yx1Var, hk9 hk9Var) {
        String str = hk9Var.a;
        if (str != null) {
            yx1Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        yx1Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        yx1Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "21.1.0");
        yx1Var.A("Accept", "application/json");
        yx1Var.A("X-CRASHLYTICS-DEVICE-MODEL", hk9Var.b);
        String str2 = hk9Var.c;
        if (str2 != null) {
            yx1Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = hk9Var.d;
        if (str3 != null) {
            yx1Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = hk9Var.e.c().a;
        if (str4 != null) {
            yx1Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(hk9 hk9Var) {
        HashMap map = new HashMap();
        map.put("build_version", hk9Var.h);
        map.put("display_version", hk9Var.g);
        map.put("source", Integer.toString(hk9Var.i));
        String str = hk9Var.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public static CharSequence e(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(e(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(e(it.next()));
                }
            }
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final String d(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ge(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public /* synthetic */ ge() {
        this.a = (byte) 5;
    }

    public ge(String str, eh6 eh6Var) {
        this.a = (byte) 4;
        this.b = str;
    }

    public ge(String str) {
        this.a = (byte) 6;
        str.getClass();
        this.b = str;
    }
}
