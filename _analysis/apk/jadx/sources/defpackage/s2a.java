package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class s2a extends ji5 {
    public static final b1a d = zzc.a(im3.D);
    public final String b;
    public final w2a c;

    public s2a(String str, w2a w2aVar) {
        str.getClass();
        this.b = str;
        this.c = w2aVar;
    }

    public synchronized boolean d() {
        clearData();
        return new File(this.b).delete();
    }

    public final synchronized void e() {
        f();
        initData();
    }

    public synchronized boolean f() {
        boolean z = false;
        try {
            try {
                byte[] bArrP = i6c.P(new File(this.b));
                if (bArrP == null) {
                    return false;
                }
                setData(new JSONObject(new String(bArrP, kr1.a)));
                z = true;
            } catch (FileNotFoundException e) {
                e53.b("Storage JSON file not found in local cache:", e);
            }
        } catch (Exception e2) {
            e53.b("Failed to read storage JSON file:", e2);
        }
        return z;
    }

    public final synchronized void g(Object obj) {
        List list = (List) d.getValue();
        if (list.isEmpty()) {
            return;
        }
        v2a v2aVar = new v2a(this.c, obj);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((vd4) it.next()).invoke(v2aVar);
        }
    }

    public synchronized boolean h() {
        File file = new File(this.b);
        if (getData() == null) {
            return false;
        }
        return i6c.Y(file, getData().toString());
    }
}
