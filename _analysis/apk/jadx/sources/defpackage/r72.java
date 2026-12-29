package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.UnityAdsError;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r72 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ int F;
    public final /* synthetic */ Object G;

    public /* synthetic */ r72(Object obj, int i, Object obj2, byte b) {
        this.D = b;
        this.E = obj;
        this.F = i;
        this.G = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        Object obj = this.G;
        int i = this.F;
        Object obj2 = this.E;
        switch (b) {
            case 0:
                s72 s72Var = (s72) obj2;
                Object obj3 = ((n6) obj).a;
                String str = (String) s72Var.a.get(Integer.valueOf(i));
                if (str != null) {
                    x6 x6Var = (x6) s72Var.e.get(str);
                    if ((x6Var != null ? x6Var.a : null) == null) {
                        s72Var.g.remove(str);
                        s72Var.f.put(str, obj3);
                    } else {
                        m6 m6Var = x6Var.a;
                        if (s72Var.d.remove(str)) {
                            m6Var.b(obj3);
                        }
                    }
                }
                break;
            case 1:
                ((s72) obj2).a(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 2:
                qb6 qb6Var = (qb6) obj;
                for (sb6 sb6Var : (CopyOnWriteArraySet) obj2) {
                    if (!sb6Var.d) {
                        if (i != -1) {
                            sb6Var.b.a(i);
                        }
                        sb6Var.c = true;
                        qb6Var.invoke(sb6Var.a);
                    }
                }
                break;
            default:
                ((InitializationListener) obj2).onInitializationComplete(new UnityAdsError(i, (String) obj));
                break;
        }
    }
}
