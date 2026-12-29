package defpackage;

import android.media.AudioAttributes;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vm0 {
    public static final vm0 c = new vm0(0);
    public final byte a;
    public AudioAttributes b;

    static {
        String str = iib.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vm0(int i) {
        this.a = i;
    }

    public final AudioAttributes a() {
        AudioAttributes audioAttributes = this.b;
        if (audioAttributes != null) {
            return audioAttributes;
        }
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.a).setFlags(0).setUsage(1);
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            usage.setAllowedCapturePolicy(1);
            usage.setHapticChannelsMuted(true);
        }
        if (i >= 32) {
            usage.setSpatializationBehavior(0);
            usage.setIsContentSpatialized(false);
        }
        AudioAttributes audioAttributesBuild = usage.build();
        this.b = audioAttributesBuild;
        return audioAttributesBuild;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && vm0.class == obj.getClass() && this.a == ((vm0) obj).a;
    }

    public final int hashCode() {
        return ((((((527 + this.a) * 961) + 1) * 31) + 1) * 29791) + 1;
    }
}
