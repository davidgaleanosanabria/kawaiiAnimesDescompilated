package defpackage;

import android.os.Build;
import android.util.Base64;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vo0 implements r8a {
    public final /* synthetic */ byte D;

    public /* synthetic */ vo0(byte b) {
        this.D = b;
    }

    @Override // defpackage.r8a
    public final Object get() {
        switch (this.D) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(iib.E("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                byte[] bArr = new byte[12];
                tw2.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 2:
                return new iw2(new lv1((byte) 4), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, -1, false, 0, false, yr8.J);
            case 3:
                String strE = iib.E("ro.vendor.api_level");
                if (strE == null) {
                    strE = "";
                }
                return g95.Y(strE);
            case 4:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e) {
                    nb9.o(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
