package defpackage;

import android.content.Context;
import android.os.StatFs;
import android.os.SystemClock;
import androidx.window.extensions.layout.WindowLayoutComponent;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDataBackup;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDataDto;
import java.io.File;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j4b implements sd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ j4b(byte b) {
        this.D = b;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentA;
        Object yw3Var;
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
                return oabVar;
            case 4:
                return new n8b();
            case 5:
                return new o8b(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767);
            case 6:
                Context context = by1.b;
                if (context != null) {
                    return fm5.h0(context, "webview_config.pb");
                }
                fi3.n("WebViewConfigDataStore: ApplicationContext not initialized");
                return null;
            case 7:
                Context context2 = by1.b;
                if (context2 != null) {
                    return fm5.h0(context2, "glinfo.pb");
                }
                fi3.n("GlInfoDataStore: ApplicationContext not initialized");
                return null;
            case 8:
                return UserDataBackup._childSerializers$_anonymous_();
            case 9:
                return UserDataBackup._childSerializers$_anonymous_$0();
            case 10:
                return UserDataBackup._childSerializers$_anonymous_$1();
            case 11:
                return UserDataBackup._childSerializers$_anonymous_$2();
            case 12:
                return UserDataDto._childSerializers$_anonymous_();
            case 13:
                return UserDataDto._childSerializers$_anonymous_$0();
            case 14:
                return UserDataDto._childSerializers$_anonymous_$1();
            case 15:
                return UserDataDto._childSerializers$_anonymous_$2();
            case 16:
                return UserDataDto._childSerializers$_anonymous_$3();
            case 17:
                return UserDataDto._childSerializers$_anonymous_$4();
            case 18:
                return UserDataDto._childSerializers$_anonymous_$5();
            case 19:
                el5 el5Var = q04.D;
                zq7 zq7VarE = q04.E.e("coil3_disk_cache");
                long jL = 10485760;
                try {
                    File file = zq7VarE.toFile();
                    file.mkdir();
                    StatFs statFs = new StatFs(file.getAbsolutePath());
                    jL = uc5.l((long) (0.02d * statFs.getBlockSizeLong() * statFs.getBlockCountLong()), 10485760L, 262144000L);
                    break;
                } catch (Exception unused) {
                }
                return new sm8(jL, el5Var, zq7VarE);
            case 20:
                return oabVar;
            case 21:
                return new zl4();
            case 22:
                return new br7();
            case 23:
                return new zh7();
            case 24:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 25:
                return UUID.randomUUID();
            default:
                try {
                    ClassLoader classLoader = btb.class.getClassLoader();
                    e39 e39Var = classLoader != null ? new e39(classLoader, new y47(classLoader)) : null;
                    if (e39Var == null || (windowLayoutComponentA = e39Var.a()) == null) {
                        return null;
                    }
                    y47 y47Var = new y47(classLoader);
                    int iA = ex3.a();
                    if (iA >= 9) {
                        yw3Var = new bx3(windowLayoutComponentA, y47Var);
                    } else if (iA >= 6) {
                        yw3Var = new ax3(windowLayoutComponentA, y47Var);
                    } else if (iA >= 2) {
                        yw3Var = new zw3(windowLayoutComponentA, y47Var);
                    } else {
                        yw3Var = iA == 1 ? new yw3(windowLayoutComponentA, y47Var) : new ww3();
                    }
                    return yw3Var;
                } catch (Throwable unused2) {
                    return null;
                }
        }
    }
}
