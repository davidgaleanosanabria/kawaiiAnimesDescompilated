package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zt implements va5 {
    public final ph0 a;

    public zt(ph0 ph0Var) {
        ph0Var.getClass();
        this.a = ph0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    @Override // defpackage.va5
    public final Intent a(String str, String str2, String str3, LinkedHashMap linkedHashMap) {
        Intent intent;
        Object tw8Var;
        PackageManager packageManager;
        str.getClass();
        if (str2 == null) {
            intent = null;
        } else {
            String str4 = (str.length() != 0 || str2.length() <= 0) ? null : str2;
            if (str4 != null) {
                try {
                    this.a.getClass();
                    Context context = by1.b;
                    tw8Var = (context == null || (packageManager = context.getPackageManager()) == null) ? null : packageManager.getLaunchIntentForPackage(str4);
                } catch (Throwable th) {
                    tw8Var = new tw8(th);
                }
                if (tw8Var instanceof tw8) {
                    tw8Var = null;
                }
                intent = (Intent) tw8Var;
            } else {
                intent = null;
            }
        }
        if (intent == null) {
            intent = new Intent();
            if (str2 != null) {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    intent.setPackage(str2);
                }
            }
            if (str3 != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    intent.setAction(str3);
                }
            }
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                Uri uri = Uri.parse(str);
                uri.getClass();
                intent.setData(uri);
            }
        }
        if (linkedHashMap != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str5 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    intent.putExtra(str5, (String) value);
                } else if (value instanceof Integer) {
                    intent.putExtra(str5, ((Number) value).intValue());
                } else if (value instanceof Boolean) {
                    intent.putExtra(str5, ((Boolean) value).booleanValue());
                } else if (value instanceof Float) {
                    intent.putExtra(str5, ((Number) value).floatValue());
                } else if (value instanceof Double) {
                    intent.putExtra(str5, ((Number) value).doubleValue());
                }
            }
        }
        return intent;
    }
}
