package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ko3 implements sd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ ko3(byte b) {
        this.D = b;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        Class<?> returnType;
        byte b = this.D;
        byte b2 = 1;
        byte b3 = 0;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                return null;
            case 1:
                return new char[2];
            case 2:
                return bw9.a(Boolean.FALSE);
            case 3:
                try {
                    Class.forName("java.nio.file.Files");
                    return new pob((byte) 14);
                } catch (ClassNotFoundException unused) {
                    return new pob((byte) 12);
                }
            case 4:
                return new ab4("font:rubik_bold", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/font/rubik_bold.ttf"));
            case 5:
                return new ab4("font:rubik_extrabold", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/font/rubik_extrabold.ttf"));
            case 6:
                return new ab4("font:rubik_light", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/font/rubik_light.ttf"));
            case 7:
                return new ab4("font:rubik_medium", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/font/rubik_medium.ttf"));
            case 8:
                return new ab4("font:rubik_regular", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/font/rubik_regular.ttf"));
            case 9:
                return new ab4("font:rubik_semibold", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/font/rubik_semibold.ttf"));
            case 10:
            case 11:
            case 12:
            case 13:
                return oabVar;
            case 14:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused2) {
                    return null;
                }
            case 15:
                try {
                    Method method = (Method) wc4.G.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused3) {
                    return null;
                }
            case 16:
                trb[] trbVarArrValues = trb.values();
                trbVarArrValues.getClass();
                return new j37("io.ktor.util.date.WeekDay", trbVarArrValues);
            case 17:
                wx6[] wx6VarArrValues = wx6.values();
                wx6VarArrValues.getClass();
                return new j37("io.ktor.util.date.Month", wx6VarArrValues);
            case 18:
                return e22.J;
            case 19:
                jh9 jh9Var = jh9.a;
                nm nmVar = (nm) jh9.b.a(pq8.a.b(nm.class), "");
                nmVar.getClass();
                return new l22(nmVar, b2);
            case 20:
                jh9 jh9Var2 = jh9.a;
                dj9 dj9Var = (dj9) jh9.b.a(pq8.a.b(dj9.class), "");
                dj9Var.getClass();
                return new n22(dj9Var, (byte) 1);
            case 21:
                jh9 jh9Var3 = jh9.a;
                dj9 dj9Var2 = (dj9) jh9.b.a(pq8.a.b(dj9.class), "");
                dj9Var2.getClass();
                return new n22(dj9Var2, (byte) 8);
            case 22:
                jh9 jh9Var4 = jh9.a;
                dj9 dj9Var3 = (dj9) jh9.b.a(pq8.a.b(dj9.class), "");
                dj9Var3.getClass();
                return new n22(dj9Var3, (byte) 0);
            case 23:
                jh9 jh9Var5 = jh9.a;
                dj9 dj9Var4 = (dj9) jh9.b.a(pq8.a.b(dj9.class), "");
                dj9Var4.getClass();
                return new n22(dj9Var4, (byte) 7);
            case 24:
                jh9 jh9Var6 = jh9.a;
                nm nmVar2 = (nm) jh9.b.a(pq8.a.b(nm.class), "");
                nmVar2.getClass();
                return new l22(nmVar2, b3);
            case 25:
                jh9 jh9Var7 = jh9.a;
                nm nmVar3 = (nm) jh9.b.a(pq8.a.b(nm.class), "");
                nmVar3.getClass();
                return new l22(nmVar3, (byte) 6);
            case 26:
                jh9 jh9Var8 = jh9.a;
                dj9 dj9Var5 = (dj9) jh9.b.a(pq8.a.b(dj9.class), "");
                dj9Var5.getClass();
                return new n22(dj9Var5, (byte) 2);
            case 27:
                jh9 jh9Var9 = jh9.a;
                jj jjVar = (jj) jh9.b.a(pq8.a.b(jj.class), "");
                jjVar.getClass();
                return new c22(jjVar, b3);
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                jh9 jh9Var10 = jh9.a;
                nm nmVar4 = (nm) jh9.b.a(pq8.a.b(nm.class), "");
                nmVar4.getClass();
                return new l22(nmVar4, (byte) 3);
            default:
                jh9 jh9Var11 = jh9.a;
                ve9 ve9Var = (ve9) jh9.b.a(pq8.a.b(ve9.class), "");
                ve9Var.getClass();
                return new c22(ve9Var, (byte) 5);
        }
    }
}
