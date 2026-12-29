package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z6 extends u6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s72 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ o6 d;

    public /* synthetic */ z6(s72 s72Var, String str, o6 o6Var, byte b) {
        this.a = b;
        this.b = s72Var;
        this.c = str;
        this.d = o6Var;
    }

    @Override // defpackage.u6
    public final void a(Object obj) throws Exception {
        byte b = this.a;
        o6 o6Var = this.d;
        String str = this.c;
        s72 s72Var = this.b;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = s72Var.b;
                ArrayList arrayList = s72Var.d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    rj6.q("Attempting to launch an unregistered ActivityResultLauncher with contract ", o6Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    s72Var.b(iIntValue, o6Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                LinkedHashMap linkedHashMap2 = s72Var.b;
                ArrayList arrayList2 = s72Var.d;
                Object obj3 = linkedHashMap2.get(str);
                if (obj3 == null) {
                    rj6.q("Attempting to launch an unregistered ActivityResultLauncher with contract ", o6Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    s72Var.b(iIntValue2, o6Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    @Override // defpackage.u6
    public final void b() {
        byte b = this.a;
        String str = this.c;
        s72 s72Var = this.b;
        switch (b) {
            case 0:
                s72Var.e(str);
                break;
            default:
                s72Var.e(str);
                break;
        }
    }
}
