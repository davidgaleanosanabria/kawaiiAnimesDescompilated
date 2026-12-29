package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z75 implements a85 {
    public final InputContentInfo D;

    public z75(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.D = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // defpackage.a85
    public final Uri a() {
        return this.D.getContentUri();
    }

    @Override // defpackage.a85
    public final void b() {
        this.D.requestPermission();
    }

    @Override // defpackage.a85
    public final Uri c() {
        return this.D.getLinkUri();
    }

    @Override // defpackage.a85
    public final Object e() {
        return this.D;
    }

    @Override // defpackage.a85
    public final ClipDescription getDescription() {
        return this.D.getDescription();
    }

    public z75(Object obj) {
        this.D = (InputContentInfo) obj;
    }
}
