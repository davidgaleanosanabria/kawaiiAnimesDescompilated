package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class om9 implements hq2 {
    public final m67 a;
    public final xw2 b;
    public final Context c;
    public final String d;
    public final rba e;
    public final Set f;

    public om9(Context context, String str, Set set, m67 m67Var, xw2 xw2Var) {
        set.getClass();
        b87 b87Var = new b87(context, str, (byte) 22);
        this.a = m67Var;
        this.b = xw2Var;
        this.c = context;
        this.d = str;
        this.e = new rba(b87Var);
        this.f = set == qm9.a ? null : e02.e1(set);
    }

    @Override // defpackage.hq2
    public final void a() throws IOException {
        rba rbaVar = this.e;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) rbaVar.getValue()).edit();
        Set set = this.f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            l24.j("Unable to delete migrated keys from SharedPreferences.");
            return;
        }
        if (((SharedPreferences) rbaVar.getValue()).getAll().isEmpty()) {
            this.c.deleteSharedPreferences(this.d);
        }
        if (set != null) {
            set.clear();
        }
    }

    @Override // defpackage.hq2
    public final Object b(Object obj, sn snVar) {
        return this.b.invoke(new rm9((SharedPreferences) this.e.getValue(), this.f), obj, snVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.hq2
    public final Object c(mj2 mj2Var, Object obj) {
        nm9 nm9Var;
        if (mj2Var instanceof nm9) {
            nm9Var = (nm9) mj2Var;
            int i = nm9Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                nm9Var.F = i - Integer.MIN_VALUE;
            } else {
                nm9Var = new nm9(this, (oj2) mj2Var);
            }
        } else {
            nm9Var = new nm9(this, (oj2) mj2Var);
        }
        Object objInvoke = nm9Var.D;
        int i2 = nm9Var.F;
        boolean z = true;
        if (i2 == 0) {
            jy0.F(objInvoke);
            nm9Var.F = 1;
            objInvoke = this.a.invoke(obj, nm9Var);
            il2 il2Var = il2.D;
            if (objInvoke == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        rba rbaVar = this.e;
        Set set = this.f;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) rbaVar.getValue()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            Set set2 = set;
            SharedPreferences sharedPreferences = (SharedPreferences) rbaVar.getValue();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z = false;
            } else {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
