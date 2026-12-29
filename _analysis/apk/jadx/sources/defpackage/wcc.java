package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wcc extends oq6 {
    public static final wf6 f = new wf6("MRDiscoveryCallback", null);
    public final aca e;
    public final Map c = Collections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = Collections.synchronizedSet(new LinkedHashSet());
    public final ucc a = new ucc(this);

    public wcc(Context context) {
        this.e = new aca(context, (byte) 15);
    }

    @Override // defpackage.oq6
    public final void a(vq6 vq6Var, tq6 tq6Var) {
        f.a("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        h(tq6Var, true);
    }

    @Override // defpackage.oq6
    public final void b(vq6 vq6Var, tq6 tq6Var) {
        f.a("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        h(tq6Var, true);
    }

    @Override // defpackage.oq6
    public final void e(vq6 vq6Var, tq6 tq6Var) {
        f.a("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        h(tq6Var, false);
    }

    public final void h(tq6 tq6Var, boolean z) {
        boolean z2;
        Set setA;
        boolean zRemove;
        wf6 wf6Var = f;
        wf6Var.a("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), tq6Var);
        Map map = this.c;
        synchronized (map) {
            String strValueOf = String.valueOf(map.keySet());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 45);
            sb.append("appIdToRouteInfo has these appId route keys: ");
            sb.append(strValueOf);
            wf6Var.a(sb.toString(), new Object[0]);
            z2 = false;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                qcc qccVar = (qcc) entry.getValue();
                if (tq6Var.e(qccVar.b)) {
                    if (z) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32);
                        sb2.append("Adding/updating route for appId ");
                        sb2.append(str);
                        wf6Var.a(sb2.toString(), new Object[0]);
                        zRemove = qccVar.a.add(tq6Var);
                        if (!zRemove) {
                            String strValueOf2 = String.valueOf(tq6Var);
                            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 32 + String.valueOf(str).length());
                            sb3.append("Route ");
                            sb3.append(strValueOf2);
                            sb3.append(" already exists for appId ");
                            sb3.append(str);
                            wf6Var.c(sb3.toString(), new Object[0]);
                        }
                    } else {
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 25);
                        sb4.append("Removing route for appId ");
                        sb4.append(str);
                        wf6Var.a(sb4.toString(), new Object[0]);
                        zRemove = qccVar.a.remove(tq6Var);
                        if (!zRemove) {
                            String strValueOf3 = String.valueOf(tq6Var);
                            StringBuilder sb5 = new StringBuilder(strValueOf3.length() + 34 + String.valueOf(str).length());
                            sb5.append("Route ");
                            sb5.append(strValueOf3);
                            sb5.append(" already removed from appId ");
                            sb5.append(str);
                            wf6Var.c(sb5.toString(), new Object[0]);
                        }
                    }
                    z2 = zRemove;
                }
            }
        }
        if (z2) {
            f.a("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.b) {
                HashMap map2 = new HashMap();
                Map map3 = this.c;
                synchronized (map3) {
                    try {
                        for (String str2 : map3.keySet()) {
                            qcc qccVar2 = (qcc) map3.get(w57.I(str2));
                            if (qccVar2 == null) {
                                int i = fkc.I;
                                setA = tkc.P;
                            } else {
                                LinkedHashSet linkedHashSet = qccVar2.a;
                                int i2 = fkc.I;
                                Object[] array = linkedHashSet.toArray();
                                setA = fkc.A(array.length, array);
                            }
                            if (!setA.isEmpty()) {
                                map2.put(str2, setA);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                qkc.a(map2.entrySet());
                Iterator it = this.b.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
        }
    }

    public final void i() {
        int size = this.d.size();
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 33);
        sb.append("Starting RouteDiscovery with ");
        sb.append(size);
        sb.append(" IDs");
        byte b = 0;
        wf6 wf6Var = f;
        wf6Var.a(sb.toString(), new Object[0]);
        wf6Var.a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            j();
        } else {
            new kr8(Looper.getMainLooper(), (byte) 4).post(new vcc(this, b));
        }
    }

    public final void j() {
        aca acaVar = this.e;
        vq6 vq6VarD = (vq6) acaVar.F;
        if (vq6VarD == null) {
            vq6VarD = vq6.d((Context) acaVar.E);
            acaVar.F = vq6VarD;
        }
        vq6VarD.e(this);
        LinkedHashSet<String> linkedHashSet = this.d;
        synchronized (linkedHashSet) {
            for (String str : linkedHashSet) {
                String strC = nn0.c(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(strC)) {
                    arrayList.add(strC);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                nq6 nq6Var = new nq6(bundle, arrayList);
                Map map = this.c;
                if (((qcc) map.get(str)) == null) {
                    map.put(str, new qcc(nq6Var));
                }
                wf6 wf6Var = f;
                String strC2 = nn0.c(str);
                StringBuilder sb = new StringBuilder(strC2.length() + 49);
                sb.append("Adding mediaRouter callback for control category ");
                sb.append(strC2);
                wf6Var.a(sb.toString(), new Object[0]);
                vq6 vq6VarD2 = (vq6) acaVar.F;
                if (vq6VarD2 == null) {
                    vq6VarD2 = vq6.d((Context) acaVar.E);
                    acaVar.F = vq6VarD2;
                }
                vq6VarD2.a(nq6Var, this, 4);
            }
        }
        Map map2 = this.c;
        f.a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
    }
}
