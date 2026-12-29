package defpackage;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.darkdeveloper.kawaiianimes.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class eq6 extends mq6 {
    public static final /* synthetic */ int W = 0;
    public final MediaRouter2 L;
    public final y47 M;
    public final ArrayMap N;
    public final MediaRouter2$RouteCallback O;
    public final dq6 P;
    public final yp6 Q;
    public final qf2 R;
    public boolean S;
    public ArrayList T;
    public final ArrayMap U;
    public String V;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public eq6(Context context, y47 y47Var) {
        super(context, null);
        this.N = new ArrayMap();
        this.P = new dq6(this);
        this.Q = new yp6(this);
        this.T = new ArrayList();
        this.U = new ArrayMap();
        this.L = MediaRouter2.getInstance(context);
        this.M = y47Var;
        this.R = new qf2(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.O = new cq6(this, (byte) 1);
        } else {
            this.O = new cq6(this, (byte) 0);
        }
    }

    @Override // defpackage.mq6
    public final jq6 a(String str, lq6 lq6Var) {
        Iterator it = this.N.entrySet().iterator();
        while (it.hasNext()) {
            aq6 aq6Var = (aq6) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, aq6Var.f)) {
                return aq6Var;
            }
        }
        return null;
    }

    @Override // defpackage.mq6
    public final kq6 b(String str) {
        return new bq6((String) this.U.get(str), null);
    }

    @Override // defpackage.mq6
    public final kq6 d(String str, String str2) {
        String str3 = (String) this.U.get(str);
        for (aq6 aq6Var : this.N.values()) {
            fq6 fq6Var = aq6Var.o;
            if (TextUtils.equals(str2, fq6Var != null ? fq6Var.d() : aq6Var.g.getId())) {
                return new bq6(str3, aq6Var);
            }
        }
        return new bq6(str3, null);
    }

    @Override // defpackage.mq6
    public final void e(gq6 gq6Var) {
        nq6 nq6Var;
        int i = vq6.c == null ? 0 : vq6.c().C;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.O;
        yp6 yp6Var = this.Q;
        dq6 dq6Var = this.P;
        if (i <= 0) {
            this.L.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.L.unregisterTransferCallback(dq6Var);
            this.L.unregisterControllerCallback(yp6Var);
            return;
        }
        yq6 yq6Var = vq6.c().u;
        boolean z = yq6Var == null ? false : yq6Var.d;
        if (gq6Var == null) {
            gq6Var = new gq6(nq6.c, false);
        }
        gq6Var.a();
        ArrayList<String> arrayListC = gq6Var.c.c();
        if (!z) {
            arrayListC.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!arrayListC.contains("android.media.intent.category.LIVE_AUDIO")) {
            arrayListC.add("android.media.intent.category.LIVE_AUDIO");
        }
        ArrayList<String> arrayList = null;
        if (!arrayListC.isEmpty()) {
            for (String str : arrayListC) {
                if (str == null) {
                    fi3.j("category must not be null");
                    return;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                ArrayList<String> arrayList2 = arrayList;
                if (!arrayList.contains(str)) {
                    arrayList2.add(str);
                }
                arrayList = arrayList2;
            }
        }
        if (arrayList == null) {
            nq6Var = nq6.c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            nq6Var = new nq6(bundle, arrayList);
        }
        gq6 gq6Var2 = new gq6(nq6Var, gq6Var.b());
        MediaRouter2 mediaRouter2 = this.L;
        RouteDiscoveryPreference routeDiscoveryPreferenceM = k5.m(gq6Var2);
        qf2 qf2Var = this.R;
        mediaRouter2.registerRouteCallback(qf2Var, mediaRouter2$RouteCallback, routeDiscoveryPreferenceM);
        this.L.registerTransferCallback(qf2Var, dq6Var);
        this.L.registerControllerCallback(qf2Var, yp6Var);
    }

    public final void h() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator it = this.L.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoD = xp6.d(it.next());
            if (mediaRoute2InfoD != null && !arraySet.contains(mediaRoute2InfoD) && !mediaRoute2InfoD.isSystemRoute()) {
                if (this.S) {
                    if (mediaRoute2InfoD.getId().startsWith(this.D.getPackageName() + "/")) {
                    }
                }
                arraySet.add(mediaRoute2InfoD);
                arrayList.add(mediaRoute2InfoD);
            }
        }
        if (arrayList.equals(this.T)) {
            return;
        }
        this.T = arrayList;
        ArrayMap arrayMap = this.U;
        arrayMap.clear();
        Iterator it2 = this.T.iterator();
        while (it2.hasNext()) {
            MediaRoute2Info mediaRoute2InfoD2 = xp6.d(it2.next());
            Bundle extras = mediaRoute2InfoD2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                mediaRoute2InfoD2.toString();
            } else {
                arrayMap.put(mediaRoute2InfoD2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList<fq6> arrayList2 = new ArrayList();
        Iterator it3 = this.T.iterator();
        while (it3.hasNext()) {
            fq6 fq6VarN = k5.n(xp6.d(it3.next()));
            if (fq6VarN != null) {
                arrayList2.add(fq6VarN);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList2.isEmpty()) {
            for (fq6 fq6Var : arrayList2) {
                if (fq6Var == null) {
                    fi3.j("route must not be null");
                    return;
                } else {
                    if (arrayList3.contains(fq6Var)) {
                        fi3.j("route descriptor already added");
                        return;
                    }
                    arrayList3.add(fq6Var);
                }
            }
        }
        f(new nb4(arrayList3, true));
    }

    public final void i(MediaRouter2.RoutingController routingController) {
        fk0 fk0Var;
        aq6 aq6Var = (aq6) this.N.get(routingController);
        if (aq6Var == null) {
            Objects.toString(routingController);
            return;
        }
        List selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            routingController.toString();
            return;
        }
        ArrayList arrayListE = k5.e(selectedRoutes);
        fq6 fq6VarN = k5.n(xp6.d(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.D.getString(R.string.mr_dialog_default_group_name);
        fq6 fq6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    fq6Var = new fq6(bundle, null, Collections.EMPTY_LIST);
                }
            } catch (Exception unused) {
            }
        }
        if (fq6Var == null) {
            fk0Var = new fk0(routingController.getId(), string);
            Bundle bundle2 = (Bundle) fk0Var.D;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            fk0 fk0Var2 = new fk0();
            fk0Var2.E = new ArrayList();
            fk0Var2.F = new ArrayList();
            fk0Var2.G = new HashSet();
            fk0Var2.H = new ArrayList();
            fk0Var2.D = new Bundle(fq6Var.a);
            fk0Var2.E = fq6Var.c();
            fk0Var2.F = fq6Var.b();
            fk0Var2.G = fq6Var.a();
            fk0Var2.H = fq6Var.c;
            fk0Var2.I = fq6Var.b;
            fk0Var = fk0Var2;
        }
        Bundle bundle3 = (Bundle) fk0Var.D;
        fk0Var.I = routingController.getId();
        bundle3.putInt("volume", routingController.getVolume());
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        ((ArrayList) fk0Var.F).clear();
        fk0Var.l(fq6VarN.b());
        ((ArrayList) fk0Var.E).clear();
        fk0Var.u(arrayListE);
        fq6 fq6VarW = fk0Var.w();
        ArrayList arrayListE2 = k5.e(routingController.getSelectableRoutes());
        ArrayList arrayListE3 = k5.e(routingController.getDeselectableRoutes());
        nb4 nb4Var = this.J;
        if (nb4Var == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<fq6> list = nb4Var.b;
        if (!list.isEmpty()) {
            for (fq6 fq6Var2 : list) {
                String strD = fq6Var2.d();
                int i = arrayListE.contains(strD) ? 3 : 1;
                arrayListE2.contains(strD);
                arrayListE3.contains(strD);
                arrayList.add(new iq6(fq6Var2, i));
            }
        }
        aq6Var.o = fq6VarW;
        aq6Var.j(fq6VarW, arrayList);
    }
}
