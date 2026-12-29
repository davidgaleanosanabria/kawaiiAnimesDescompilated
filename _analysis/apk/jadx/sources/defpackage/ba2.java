package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ba2 implements ke4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ ba2(byte b) {
        this.D = b;
    }

    @Override // defpackage.ke4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        switch (this.D) {
            case 0:
                return ca2.lambda_129995601$lambda$0((pfa) obj, (yea) obj2, (sd4) obj3, (ae2) obj4, ((Integer) obj5).intValue());
            case 1:
                return ca2.lambda_636288403$lambda$0((pfa) obj, (yea) obj2, (sd4) obj3, (ae2) obj4, ((Integer) obj5).intValue());
            case 2:
                return ca2.lambda__1357803046$lambda$0((pfa) obj, (yea) obj2, (sd4) obj3, (ae2) obj4, ((Integer) obj5).intValue());
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ola olaVar = (ola) obj5;
                String string = ((CharSequence) obj4).subSequence(ola.g(olaVar.a), ola.f(olaVar.a)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                return oab.a;
        }
    }
}
