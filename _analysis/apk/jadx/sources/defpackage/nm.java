package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class nm {
    public final l10 a;
    public final ep b;
    public final wy c;
    public final dj9 d;
    public final b1a e;
    public final String f;
    public final ei1 g;

    public nm(l10 l10Var, ep epVar, wy wyVar, dj9 dj9Var) {
        l10Var.getClass();
        epVar.getClass();
        wyVar.getClass();
        dj9Var.getClass();
        this.a = l10Var;
        this.b = epVar;
        this.c = wyVar;
        this.d = dj9Var;
        this.e = zzc.a(yf.y());
        l10Var.c.getClass();
        StringBuilder sb = new StringBuilder();
        Context context = by1.b;
        sb.append(context == null ? "" : context.getPackageName());
        sb.append(".v2.playerprefs");
        this.f = zab.o(sb.toString(), "unity.cloud_userid");
        this.g = epVar.i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(oj2 oj2Var) {
        mm mmVar;
        if (oj2Var instanceof mm) {
            mmVar = (mm) oj2Var;
            int i = mmVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                mmVar.F = i - Integer.MIN_VALUE;
            } else {
                mmVar = new mm(this, oj2Var);
            }
        } else {
            mmVar = new mm(this, oj2Var);
        }
        Object obj = mmVar.D;
        int i2 = mmVar.F;
        if (i2 == 0) {
            jy0.F(obj);
            mmVar.F = 1;
            this.a.getClass();
            String strO = zab.o("supersonic_shared_preferen", "auid");
            obj = strO == null ? null : strO;
            il2 il2Var = il2.D;
            if (obj == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        String str = (String) obj;
        if (str != null) {
            try {
                UUID uuidFromString = UUID.fromString(str);
                uuidFromString.getClass();
                return kg2.J(uuidFromString);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final nj3 b() {
        return this.b.a(false);
    }

    public final ot7 c() {
        String str;
        String strInvoke;
        wy wyVar = this.c;
        yf yfVar = (yf) this.e.getValue();
        wyVar.getClass();
        yfVar.getClass();
        wyVar.a();
        nt7 nt7VarZ = ot7.z();
        nt7VarZ.getClass();
        mt7 mt7Var = new mt7(nt7VarZ);
        if (yfVar.A()) {
            String str2 = xb.a().a;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() > 0) {
                UUID uuidFromString = UUID.fromString(str2);
                uuidFromString.getClass();
                nd1 nd1VarJ = kg2.J(uuidFromString);
                nt7VarZ.d();
                ((ot7) nt7VarZ.E).A(nd1VarJ);
            }
            String str3 = lj7.a().a;
            String str4 = str3 != null ? str3 : "";
            if (str4.length() > 0) {
                UUID uuidFromString2 = UUID.fromString(str4);
                uuidFromString2.getClass();
                nd1 nd1VarJ2 = kg2.J(uuidFromString2);
                nt7VarZ.d();
                ((ot7) nt7VarZ.E).D(nd1VarJ2);
            }
        }
        if (yfVar.z() && (strInvoke = wyVar.b.invoke()) != null) {
            String str5 = strInvoke.length() > 0 ? strInvoke : null;
            if (str5 != null) {
                new zq(mt7Var, mt7.class, "fid", "getFid()Ljava/lang/String;", 0, (byte) 4).c(str5);
            }
        }
        if (yfVar.x() && (str = (String) wyVar.c.c.getValue()) != null) {
            String str6 = str.length() > 0 ? str : null;
            if (str6 != null) {
                new zq(mt7Var, mt7.class, "appsetId", "getAppsetId()Ljava/lang/String;", 0, (byte) 5).c(str6);
            }
        }
        return (ot7) nt7VarZ.b();
    }

    public final Object d(mj2 mj2Var) {
        qb5 qb5VarA = ((u00) this.d).d().A();
        qb5VarA.getClass();
        return this.a.a(qb5VarA, mj2Var);
    }
}
