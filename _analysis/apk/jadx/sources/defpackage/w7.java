package defpackage;

import androidx.work.WorkRequest;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w7 {
    public static final zf6 a = new zf6(zf6.c.a, "AdBlocker");
    public static final List b = vec.H("gateway.unityads.unity3d.com", "webview.unityads.unity3d.com");
    public static final n7 c = new n7((byte) 0);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(long j, s7 s7Var, oj2 oj2Var) {
        p7 p7Var;
        if (oj2Var instanceof p7) {
            p7Var = (p7) oj2Var;
            int i = p7Var.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                p7Var.E = i - Integer.MIN_VALUE;
            } else {
                p7Var = new p7(oj2Var);
            }
        } else {
            p7Var = new p7(oj2Var);
        }
        Object objP = p7Var.D;
        int i2 = p7Var.E;
        mj2 mj2Var = null;
        byte b2 = 1;
        if (i2 == 0) {
            jy0.F(objP);
            rw9 rw9Var = new rw9(s7Var, mj2Var, b2);
            p7Var.E = 1;
            objP = y28.P(j, rw9Var, p7Var);
            il2 il2Var = il2.D;
            if (objP == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objP);
        }
        Boolean bool = (Boolean) objP;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(mj2 mj2Var) {
        r7 r7Var;
        if (mj2Var instanceof r7) {
            r7Var = (r7) mj2Var;
            int i = r7Var.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                r7Var.E = i - Integer.MIN_VALUE;
            } else {
                r7Var = new r7(mj2Var);
            }
        } else {
            r7Var = new r7(mj2Var);
        }
        Object objP = r7Var.D;
        int i2 = r7Var.E;
        mj2 mj2Var2 = null;
        if (i2 == 0) {
            jy0.F(objP);
            t7 t7Var = new t7(2, mj2Var2);
            r7Var.E = 1;
            objP = y28.P(WorkRequest.MIN_BACKOFF_MILLIS, t7Var, r7Var);
            il2 il2Var = il2.D;
            if (objP == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objP);
        }
        Boolean bool = (Boolean) objP;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
