package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.work.OperationKt;
import androidx.work.Tracer;
import com.darkdeveloper.kawaiianimes.MainActivity;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ck3 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ Object I;

    public /* synthetic */ ck3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.D = b;
        this.E = obj;
        this.F = obj2;
        this.G = obj3;
        this.H = obj4;
        this.I = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        Object obj = this.I;
        Object obj2 = this.H;
        Object obj3 = this.G;
        Object obj4 = this.F;
        Object obj5 = this.E;
        switch (b) {
            case 0:
                kk3 kk3Var = (kk3) obj5;
                xba xbaVar = (xba) obj4;
                xba xbaVar2 = (xba) obj3;
                View view = (View) obj;
                Window window = ((MainActivity) obj2).getWindow();
                window.getClass();
                bg9 bg9Var = xbaVar.c;
                Resources resources = view.getResources();
                resources.getClass();
                bg9Var.invoke(resources);
                Boolean bool = Boolean.TRUE;
                boolean zBooleanValue = bool.booleanValue();
                bg9 bg9Var2 = xbaVar2.c;
                Resources resources2 = view.getResources();
                resources2.getClass();
                bg9Var2.invoke(resources2);
                kk3Var.b(xbaVar, xbaVar2, window, view, zBooleanValue, bool.booleanValue());
                break;
            default:
                OperationKt.launchOperation$lambda$0$0((Tracer) obj5, (String) obj4, (sd4) obj3, (c27) obj2, (fi1) obj);
                break;
        }
    }
}
