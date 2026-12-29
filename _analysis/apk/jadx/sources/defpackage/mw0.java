package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.view.autofill.AutofillId;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class mw0 {
    public static /* synthetic */ void A() {
    }

    public static /* synthetic */ Notification.Builder c(Context context) {
        return new Notification.Builder(context, "kawaii_downloads");
    }

    public static /* bridge */ /* synthetic */ AutofillId e(Object obj) {
        return (AutofillId) obj;
    }

    public static /* bridge */ /* synthetic */ WatchKey j(Object obj) {
        return (WatchKey) obj;
    }

    public static /* bridge */ /* synthetic */ WatchService k(Object obj) {
        return (WatchService) obj;
    }

    public static /* bridge */ /* synthetic */ boolean x(Drawable drawable) {
        return drawable instanceof AdaptiveIconDrawable;
    }
}
