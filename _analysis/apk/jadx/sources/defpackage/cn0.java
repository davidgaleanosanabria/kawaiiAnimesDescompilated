package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cn0 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ en0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn0(en0 en0Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = en0Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.c();
    }
}
