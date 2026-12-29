package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.work.WorkRequest;
import com.google.firebase.installations.FirebaseInstallations;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o15 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final ge a;
    public final Context b;
    public final String c;
    public final b24 d;
    public final la e;
    public ov0 f;

    public o15(Context context, String str, b24 b24Var, la laVar) {
        if (context == null) {
            fi3.j("appContext must not be null");
            throw null;
        }
        if (str == null) {
            fi3.j("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = b24Var;
        this.e = laVar;
        this.a = new ge();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        Log.isLoggable("FirebaseCrashlytics", 2);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final y14 b(boolean z) {
        String str;
        if (!((Boolean) new u7(0, jr6.I, un2.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 14).invoke()).booleanValue()) {
            Thread.currentThread().getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        b24 b24Var = this.d;
        String str2 = null;
        if (z) {
            try {
                str = ((qv0) hib.f(((FirebaseInstallations) b24Var).d(), WorkRequest.MIN_BACKOFF_MILLIS, timeUnit)).a;
            } catch (Exception unused) {
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) hib.f(((FirebaseInstallations) b24Var).c(), WorkRequest.MIN_BACKOFF_MILLIS, timeUnit);
        } catch (Exception unused2) {
        }
        return new y14(str2, str);
    }

    public final synchronized ov0 c() {
        ov0 ov0Var;
        String str;
        ov0 ov0Var2 = this.f;
        if (ov0Var2 != null && (ov0Var2.b != null || !this.e.C())) {
            return this.f;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        Context context = this.b;
        String str2 = e62.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (this.e.C()) {
            y14 y14VarB = b(false);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (y14VarB.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                y14VarB = new y14(str, null);
            }
            if (Objects.equals(y14VarB.a, string)) {
                ov0Var = new ov0(sharedPreferences.getString("crashlytics.installation.id", null), y14VarB.a, y14VarB.b);
                this.f = ov0Var;
            } else {
                ov0Var = new ov0(a(sharedPreferences, y14VarB.a), y14VarB.a, y14VarB.b);
                this.f = ov0Var;
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            ov0Var = new ov0(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
            this.f = ov0Var;
        } else {
            ov0Var = new ov0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
            this.f = ov0Var;
        }
        Objects.toString(ov0Var);
        Log.isLoggable("FirebaseCrashlytics", 2);
        return this.f;
    }

    public final String d() {
        String str;
        ge geVar = this.a;
        Context context = this.b;
        synchronized (geVar) {
            String str2 = geVar.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                geVar.b = str2;
            }
            str = "".equals(str2) ? null : geVar.b;
        }
        return str;
    }
}
