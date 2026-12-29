package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class gr6 extends fr6 {
    @Override // defpackage.fr6
    public final kr6 b() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        kr6 kr6Var = new kr6();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            l24.r("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            fi3.j("packageName should be nonempty");
            return null;
        }
        kr6Var.a = new mr6(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return kr6Var;
    }

    @Override // defpackage.fr6
    public final void d(kr6 kr6Var) {
    }
}
