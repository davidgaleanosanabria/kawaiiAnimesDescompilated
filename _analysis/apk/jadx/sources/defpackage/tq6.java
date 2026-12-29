package defpackage;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class tq6 {
    public final sq6 a;
    public final String b;
    public final String c;
    public String d;
    public String e;
    public Uri f;
    public boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Bundle s;
    public IntentSender t;
    public fq6 u;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public tq6(sq6 sq6Var, String str, String str2, boolean z) {
        this.a = sq6Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public final mq6 a() {
        vq6.b();
        return this.a.a;
    }

    public final int b() {
        Bundle bundle;
        if (!this.v.isEmpty()) {
            if (vq6.c == null) {
                return 0;
            }
            if (vq6.c().u != null && (bundle = Bundle.EMPTY) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
                return 0;
            }
        }
        return this.o;
    }

    public final boolean c() {
        vq6.b();
        tq6 tq6Var = vq6.c().v;
        if (tq6Var == null) {
            fi3.n("There is no default route.  The media router has not yet been fully initialized.");
            return false;
        }
        if (tq6Var == this || this.n == 3) {
            return true;
        }
        return TextUtils.equals(((ComponentName) a().E.E).getPackageName(), "android") && h("android.media.intent.category.LIVE_AUDIO") && !h("android.media.intent.category.LIVE_VIDEO");
    }

    public final boolean d() {
        return this.u != null && this.g;
    }

    public final boolean e(nq6 nq6Var) {
        if (nq6Var == null) {
            fi3.j("selector must not be null");
            return false;
        }
        vq6.b();
        nq6Var.a();
        if (!nq6Var.b.isEmpty()) {
            for (IntentFilter intentFilter : this.k) {
                if (intentFilter != null) {
                    Iterator it = nq6Var.b.iterator();
                    while (it.hasNext()) {
                        if (intentFilter.hasCategory((String) it.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int f(fq6 fq6Var) {
        int i;
        tq6 tq6Var;
        int iCountActions;
        if (this.u != fq6Var) {
            this.u = fq6Var;
            if (fq6Var != null) {
                Bundle bundle = fq6Var.a;
                if (Objects.equals(this.d, bundle.getString(MediationMetaData.KEY_NAME))) {
                    i = 0;
                } else {
                    this.d = bundle.getString(MediationMetaData.KEY_NAME);
                    i = 1;
                }
                if (!Objects.equals(this.e, bundle.getString("status"))) {
                    this.e = bundle.getString("status");
                    i = 1;
                }
                Uri uri = this.f;
                String string = bundle.getString("iconUri");
                if (!Objects.equals(uri, string == null ? null : Uri.parse(string))) {
                    String string2 = bundle.getString("iconUri");
                    this.f = string2 == null ? null : Uri.parse(string2);
                    i = 1;
                }
                if (this.g != bundle.getBoolean("enabled", true)) {
                    this.g = bundle.getBoolean("enabled", true);
                    i = 1;
                }
                if (this.i != bundle.getInt("connectionState", 0)) {
                    this.i = bundle.getInt("connectionState", 0);
                    i = 1;
                }
                ArrayList arrayListB = fq6Var.b();
                ArrayList arrayList = this.k;
                if (arrayList != arrayListB) {
                    ListIterator listIterator = arrayList.listIterator();
                    ListIterator listIterator2 = arrayListB.listIterator();
                    while (true) {
                        if (listIterator.hasNext() && listIterator2.hasNext()) {
                            IntentFilter intentFilter = (IntentFilter) listIterator.next();
                            IntentFilter intentFilter2 = (IntentFilter) listIterator2.next();
                            if (intentFilter != intentFilter2) {
                                if (intentFilter != null && intentFilter2 != null && (iCountActions = intentFilter.countActions()) == intentFilter2.countActions()) {
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= iCountActions) {
                                            int iCountCategories = intentFilter.countCategories();
                                            if (iCountCategories == intentFilter2.countCategories()) {
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 >= iCountCategories) {
                                                        continue;
                                                    } else if (intentFilter.getCategory(i3).equals(intentFilter2.getCategory(i3))) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                        } else if (intentFilter.getAction(i2).equals(intentFilter2.getAction(i2))) {
                                            i2++;
                                        }
                                    }
                                }
                            }
                        } else if (listIterator.hasNext() || listIterator2.hasNext()) {
                        }
                        arrayList.clear();
                        arrayList.addAll(fq6Var.b());
                        i = 1;
                    }
                }
                if (this.l != bundle.getInt("playbackType", 1)) {
                    this.l = bundle.getInt("playbackType", 1);
                    i = 1;
                }
                if (this.m != bundle.getInt("playbackStream", -1)) {
                    this.m = bundle.getInt("playbackStream", -1);
                    i = 1;
                }
                if (this.n != bundle.getInt("deviceType")) {
                    this.n = bundle.getInt("deviceType");
                    i = 1;
                }
                int i4 = 3;
                if (this.o != bundle.getInt("volumeHandling", 0)) {
                    this.o = bundle.getInt("volumeHandling", 0);
                    i = 3;
                }
                if (this.p != bundle.getInt("volume")) {
                    this.p = bundle.getInt("volume");
                    i = 3;
                }
                if (this.q != bundle.getInt("volumeMax")) {
                    this.q = bundle.getInt("volumeMax");
                } else {
                    i4 = i;
                }
                if (this.r != bundle.getInt("presentationDisplayId", -1)) {
                    this.r = bundle.getInt("presentationDisplayId", -1);
                    i4 |= 5;
                }
                if (!Objects.equals(this.s, bundle.getBundle("extras"))) {
                    this.s = bundle.getBundle("extras");
                    i4 |= 1;
                }
                if (!Objects.equals(this.t, (IntentSender) eq2.j(bundle, "settingsIntent", IntentSender.class))) {
                    this.t = (IntentSender) eq2.j(bundle, "settingsIntent", IntentSender.class);
                    i4 |= 1;
                }
                if (this.j != bundle.getBoolean("canDisconnect", false)) {
                    this.j = bundle.getBoolean("canDisconnect", false);
                    i4 |= 5;
                }
                ArrayList<String> arrayListC = fq6Var.c();
                ArrayList arrayList2 = new ArrayList();
                boolean z = arrayListC.size() != this.v.size();
                if (!arrayListC.isEmpty()) {
                    ak4 ak4VarC = vq6.c();
                    for (String str : arrayListC) {
                        ak4VarC.getClass();
                        String str2 = (String) ak4VarC.k.get(new oo7(((ComponentName) this.a.d.E).flattenToShortString(), str));
                        Iterator it = ak4VarC.i.iterator();
                        do {
                            if (!it.hasNext()) {
                                tq6Var = null;
                                break;
                            }
                            tq6Var = (tq6) it.next();
                        } while (!tq6Var.c.equals(str2));
                        if (tq6Var != null) {
                            arrayList2.add(tq6Var);
                            if (!z && !this.v.contains(tq6Var)) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    return i4;
                }
                this.v = arrayList2;
                return i4 | 1;
            }
        }
        return 0;
    }

    public final void g(boolean z) {
        vq6.b();
        vq6.c().j(this, 3, 1, z);
    }

    public final boolean h(String str) {
        vq6.b();
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            if (((IntentFilter) it.next()).hasCategory(str)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", iconUri=");
        sb.append(this.f);
        sb.append(", enabled=");
        sb.append(this.g);
        sb.append(", isSystemRoute=");
        sb.append(this.h);
        sb.append(", connectionState=");
        sb.append(this.i);
        sb.append(", canDisconnect=");
        sb.append(this.j);
        sb.append(", playbackType=");
        sb.append(this.l);
        sb.append(", playbackStream=");
        sb.append(this.m);
        sb.append(", deviceType=");
        sb.append(this.n);
        sb.append(", volumeHandling=");
        sb.append(this.o);
        sb.append(", volume=");
        sb.append(this.p);
        sb.append(", volumeMax=");
        sb.append(this.q);
        sb.append(", presentationDisplayId=");
        sb.append(this.r);
        sb.append(", extras=");
        sb.append(this.s);
        sb.append(", settingsIntent=");
        sb.append(this.t);
        sb.append(", providerPackageName=");
        sb.append(((ComponentName) this.a.d.E).getPackageName());
        if (!this.v.isEmpty()) {
            sb.append(", members=[");
            int size = this.v.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                if (this.v.get(i) != this) {
                    sb.append(((tq6) this.v.get(i)).c);
                }
            }
            sb.append(s1.END_LIST);
        }
        sb.append(" }");
        return sb.toString();
    }
}
