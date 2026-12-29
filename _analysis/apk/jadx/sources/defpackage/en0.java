package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class en0 {
    public final Context a;
    public final b7 b;
    public final Handler c;
    public final bn0 d;
    public final dn0 e;
    public final cn0 f;
    public by9 g;
    public an0 h;
    public AudioDeviceInfo i;
    public vm0 j;
    public boolean k;

    public en0(Context context, b7 b7Var, vm0 vm0Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = b7Var;
        this.j = vm0Var;
        this.i = audioDeviceInfo;
        Handler handlerP = iib.p(null);
        this.c = handlerP;
        this.d = new bn0(this);
        this.e = new dn0(this, (byte) 0);
        tr8 tr8Var = an0.e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f = uriFor != null ? new cn0(this, handlerP, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final List a() {
        by9 by9Var;
        Spatializer spatializer;
        int i = Build.VERSION.SDK_INT;
        if (i < 32 || (by9Var = this.g) == null) {
            a45 a45Var = g45.E;
            return tr8.H;
        }
        Spatializer spatializer2 = by9Var.a;
        if (spatializer2 == null || !by9Var.b || !spatializer2.isAvailable() || (spatializer = by9Var.a) == null || !spatializer.isEnabled()) {
            a45 a45Var2 = g45.E;
            return tr8.H;
        }
        if (i < 36) {
            return g45.B(252);
        }
        Spatializer spatializer3 = by9Var.a;
        spatializer3.getClass();
        return h5.c(spatializer3).getSpatializedChannelMasks();
    }

    public final void b(an0 an0Var) {
        if (!this.k || an0Var.equals(this.h)) {
            return;
        }
        this.h = an0Var;
        wo0 wo0Var = (wo0) this.b.E;
        wo0Var.f();
        an0 an0Var2 = wo0Var.g;
        if (an0Var2 == null || an0Var.equals(an0Var2)) {
            return;
        }
        wo0Var.g = an0Var;
        tb6 tb6Var = wo0Var.e;
        if (tb6Var != null) {
            tb6Var.f(-1, new fi3((byte) 14));
        }
    }

    public final void c() {
        List listA = a();
        vm0 vm0Var = this.j;
        AudioDeviceInfo audioDeviceInfo = this.i;
        tr8 tr8Var = an0.e;
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        Context context = this.a;
        b(an0.b(context, context.registerReceiver(null, intentFilter), vm0Var, audioDeviceInfo, listA));
    }
}
