package defpackage;

import android.content.SharedPreferences;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yv extends jaa implements ge4 {
    public final /* synthetic */ byte D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yv(int i, mj2 mj2Var, byte b) {
        super(i, mj2Var);
        this.D = b;
    }

    @Override // defpackage.wz0
    public final mj2 create(Object obj, mj2 mj2Var) {
        switch (this.D) {
            case 0:
                return new yv(2, mj2Var, (byte) 0);
            case 1:
                return new yv(2, mj2Var, (byte) 1);
            case 2:
                return new yv(2, mj2Var, (byte) 2);
            case 3:
                return new yv(2, mj2Var, (byte) 3);
            case 4:
                return new yv(2, mj2Var, (byte) 4);
            case 5:
                return new yv(2, mj2Var, (byte) 5);
            default:
                return new yv(2, mj2Var, (byte) 6);
        }
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                return ((yv) create((hl2) obj, (mj2) obj2)).invokeSuspend(oabVar);
            case 1:
                ((yv) create((hl2) obj, (mj2) obj2)).invokeSuspend(oabVar);
                return oabVar;
            case 2:
                return ((yv) create((hl2) obj, (mj2) obj2)).invokeSuspend(oabVar);
            case 3:
                ((yv) create((t54) obj, (mj2) obj2)).invokeSuspend(oabVar);
                return oabVar;
            case 4:
                ((yv) create((uy4) obj, (mj2) obj2)).invokeSuspend(oabVar);
                return oabVar;
            case 5:
                ((yv) create((u54) obj, (mj2) obj2)).invokeSuspend(oabVar);
                return oabVar;
            default:
                ((yv) create((hl2) obj, (mj2) obj2)).invokeSuspend(oabVar);
                return oabVar;
        }
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                jy0.F(obj);
                return zab.o("unityads-optimistic-init", "last_init_success");
            case 1:
                jy0.F(obj);
                SharedPreferences sharedPreferences = by1.b.getSharedPreferences("unityads-optimistic-init", 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.remove("last_init_success");
                    editorEdit.commit();
                }
                return oabVar;
            case 2:
                jy0.F(obj);
                return Choreographer.getInstance();
            case 3:
                jy0.F(obj);
                return oabVar;
            case 4:
                jy0.F(obj);
                return oabVar;
            case 5:
                jy0.F(obj);
                return oabVar;
            default:
                jy0.F(obj);
                r89.b();
                return oabVar;
        }
    }
}
