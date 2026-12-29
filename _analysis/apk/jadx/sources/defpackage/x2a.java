package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x2a {
    public static final Map a = Collections.synchronizedMap(new HashMap());
    public static final List b = Collections.synchronizedList(new ArrayList());

    public static s2a a(w2a w2aVar) {
        List<s2a> list = b;
        if (list == null) {
            return null;
        }
        synchronized (list) {
            for (s2a s2aVar : list) {
                if (s2aVar.c.equals(w2aVar)) {
                    return s2aVar;
                }
            }
            return null;
        }
    }

    public static boolean b(w2a w2aVar) {
        List list = b;
        if (list == null) {
            return false;
        }
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((s2a) it.next()).c.equals(w2aVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean c(Context context) {
        File filesDir;
        Map map;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return false;
        }
        w2a w2aVar = w2a.E;
        String str = r89.a;
        String str2 = filesDir + "/UnityAdsStorage-public-data.json";
        synchronized (x2a.class) {
            map = a;
            if (!map.containsKey(w2aVar)) {
                map.put(w2aVar, str2);
            }
        }
        if (!d(w2aVar)) {
            return false;
        }
        w2a w2aVar2 = w2a.D;
        String str3 = filesDir + "/UnityAdsStorage-private-data.json";
        synchronized (x2a.class) {
            if (!map.containsKey(w2aVar2)) {
                map.put(w2aVar2, str3);
            }
        }
        if (d(w2aVar2)) {
            return d(w2a.F);
        }
        return false;
    }

    public static boolean d(w2a w2aVar) {
        boolean zExists;
        if (b(w2aVar)) {
            return true;
        }
        List list = b;
        if (b(w2aVar)) {
            s2a s2aVarA = a(w2aVar);
            if (s2aVarA != null) {
                s2aVarA.e();
            }
        } else {
            Map map = a;
            if (map.containsKey(w2aVar)) {
                s2a s2aVar = new s2a((String) map.get(w2aVar), w2aVar);
                s2aVar.e();
                list.add(s2aVar);
            } else {
                w2a w2aVar2 = w2a.F;
                if (w2aVar.equals(w2aVar2)) {
                    q45 q45Var = new q45("", w2aVar2);
                    q45Var.e();
                    list.add(q45Var);
                }
            }
        }
        s2a s2aVarA2 = a(w2aVar);
        if (s2aVarA2 != null) {
            synchronized (s2aVarA2) {
                zExists = new File(s2aVarA2.b).exists();
            }
            if (!zExists) {
                s2aVarA2.h();
            }
        }
        return s2aVarA2 != null;
    }
}
