package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pd7 {
    public final Bundle a;
    public IconCompat b;
    public final bt8[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final CharSequence g;
    public final PendingIntent h;

    public pd7(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, bt8[] bt8VarArr, boolean z, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null && iconCompat.d() == 2) {
            this.f = iconCompat.c();
        }
        this.g = ud7.c(charSequence);
        this.h = pendingIntent;
        this.a = bundle;
        this.c = bt8VarArr;
        this.d = z;
        this.e = z2;
    }
}
