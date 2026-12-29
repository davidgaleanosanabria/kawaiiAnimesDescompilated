package okhttp3.internal.platform;

import android.content.Context;
import androidx.startup.Initializer;
import defpackage.im3;
import defpackage.ku7;
import defpackage.wi2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/platform/PlatformInitializer;", "Landroidx/startup/Initializer;", "Lku7;", "<init>", "()V", "okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformInitializer implements Initializer<ku7> {
    @Override // androidx.startup.Initializer
    public final ku7 create(Context context) {
        context.getClass();
        ku7 ku7Var = ku7.a;
        Object obj = ku7.a;
        wi2 wi2Var = obj != null ? (wi2) obj : null;
        if (wi2Var != null) {
            wi2Var.a(context);
        }
        return ku7.a;
    }

    @Override // androidx.startup.Initializer
    public final List dependencies() {
        return im3.D;
    }
}
