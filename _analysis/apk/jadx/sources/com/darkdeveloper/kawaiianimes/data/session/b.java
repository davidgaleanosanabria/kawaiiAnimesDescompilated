package com.darkdeveloper.kawaiianimes.data.session;

import defpackage.b49;
import defpackage.dl4;
import defpackage.f02;
import defpackage.fi3;
import defpackage.il2;
import defpackage.jy0;
import defpackage.mj2;
import defpackage.oab;
import defpackage.p58;
import defpackage.tk9;
import defpackage.u54;
import defpackage.x39;
import defpackage.zf6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements u54 {
    public final /* synthetic */ u54 D;
    public final /* synthetic */ c E;

    public b(u54 u54Var, c cVar) {
        this.D = u54Var;
        this.E = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        b49 b49Var;
        if (mj2Var instanceof b49) {
            b49Var = (b49) mj2Var;
            int i = b49Var.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                b49Var.E = i - Integer.MIN_VALUE;
            } else {
                b49Var = new b49(this, mj2Var);
            }
        } else {
            b49Var = new b49(this, mj2Var);
        }
        Object obj2 = b49Var.D;
        il2 il2Var = il2.D;
        int i2 = b49Var.E;
        if (i2 == 0) {
            jy0.F(obj2);
            u54 u54Var = this.D;
            List<StoredAccount> list = (List) obj;
            ArrayList arrayList = new ArrayList(f02.a0(list, 10));
            for (StoredAccount storedAccount : list) {
                p58 p58Var = c.h;
                arrayList.add(new x39(storedAccount.getEmail(), storedAccount.getDisplayName()));
            }
            zf6 zf6Var = this.E.c;
            String str = zf6Var.b;
            tk9 tk9Var = tk9.E;
            if (zf6Var.a.a.compareTo(tk9Var) <= 0) {
                zf6Var.b(tk9Var, str, dl4.h(arrayList.size(), "observeSavedAccounts emit: ", " cuentas"), null);
            }
            b49Var.E = 1;
            if (u54Var.emit(arrayList, b49Var) == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj2);
        }
        return oab.a;
    }
}
