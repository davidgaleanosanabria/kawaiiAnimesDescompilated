package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vq6 {
    public static ak4 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public vq6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fi3.n("The media router service must only be accessed on the application's main thread.");
    }

    public static ak4 c() {
        ak4 ak4Var = c;
        if (ak4Var != null) {
            return ak4Var;
        }
        fi3.n("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static vq6 d(Context context) {
        if (context == null) {
            fi3.j("context must not be null");
            return null;
        }
        b();
        ak4 ak4Var = c;
        if (ak4Var == null) {
            ak4Var = new ak4(context.getApplicationContext());
            c = ak4Var;
        }
        ArrayList arrayList = ak4Var.h;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                vq6 vq6Var = new vq6(context);
                arrayList.add(new WeakReference(vq6Var));
                return vq6Var;
            }
            vq6 vq6Var2 = (vq6) ((WeakReference) arrayList.get(size)).get();
            if (vq6Var2 == null) {
                arrayList.remove(size);
            } else if (vq6Var2.a == context) {
                return vq6Var2;
            }
        }
    }

    public static void f(zz8 zz8Var) {
        b();
        eq6 eq6Var = c().r;
        if (eq6Var == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        x4.k(eq6Var.L, zz8Var != null ? x4.l(zz8Var) : null);
    }

    public static void g(int i) {
        if (i < 0 || i > 3) {
            fi3.j("Unsupported reason to unselect route");
            return;
        }
        b();
        ak4 ak4VarC = c();
        tq6 tq6VarC = ak4VarC.c();
        if (ak4VarC.g() != tq6VarC) {
            ak4VarC.j(tq6VarC, i, 1, true);
        }
    }

    public final void a(nq6 nq6Var, oq6 oq6Var, int i) {
        pq6 pq6Var;
        nq6 nq6Var2;
        if (oq6Var == null) {
            fi3.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((pq6) arrayList.get(i2)).b == oq6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            pq6Var = new pq6(this, oq6Var);
            arrayList.add(pq6Var);
        } else {
            pq6Var = (pq6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != pq6Var.d) {
            pq6Var.d = i;
            z = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        pq6Var.e = jElapsedRealtime;
        nq6 nq6Var3 = pq6Var.c;
        nq6Var3.a();
        nq6Var.a();
        if (nq6Var3.b.containsAll(nq6Var.b)) {
            z2 = z;
        } else {
            nq6 nq6Var4 = pq6Var.c;
            if (nq6Var4 == null) {
                fi3.j("selector must not be null");
                return;
            }
            nq6Var4.a();
            ArrayList<String> arrayList2 = !nq6Var4.b.isEmpty() ? new ArrayList<>(nq6Var4.b) : null;
            ArrayList<String> arrayListC = nq6Var.c();
            if (!arrayListC.isEmpty()) {
                for (String str : arrayListC) {
                    if (str == null) {
                        fi3.j("category must not be null");
                        return;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<String> arrayList3 = arrayList2;
                    if (!arrayList2.contains(str)) {
                        arrayList3.add(str);
                    }
                    arrayList2 = arrayList3;
                }
            }
            if (arrayList2 == null) {
                nq6Var2 = nq6.c;
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList2);
                nq6Var2 = new nq6(bundle, arrayList2);
            }
            pq6Var.c = nq6Var2;
        }
        if (z2) {
            c().l();
        }
    }

    public final void e(oq6 oq6Var) {
        if (oq6Var == null) {
            fi3.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((pq6) arrayList.get(i)).b == oq6Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            c().l();
        }
    }
}
