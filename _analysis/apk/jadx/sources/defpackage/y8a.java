package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y8a {
    public static final x8a Companion = new x8a();
    private static final String TAG = "SupportSQLite";
    public final int version;

    public y8a(int i) {
        this.version = i;
    }

    public static void a(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = vc5.f(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() != 0) {
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }
    }

    public void onConfigure(w8a w8aVar) {
        w8aVar.getClass();
    }

    public void onCorruption(w8a w8aVar) {
        w8aVar.getClass();
        w8aVar.toString();
        if (!w8aVar.isOpen()) {
            String path = w8aVar.getPath();
            if (path != null) {
                a(path);
                return;
            }
            return;
        }
        List attachedDbs = null;
        try {
            try {
                attachedDbs = w8aVar.getAttachedDbs();
            } catch (SQLiteException unused) {
            }
            try {
                w8aVar.close();
            } catch (IOException unused2) {
            }
            if (attachedDbs != null) {
                return;
            }
        } finally {
            if (attachedDbs != null) {
                Iterator it = attachedDbs.iterator();
                while (it.hasNext()) {
                    Object obj = ((Pair) it.next()).second;
                    obj.getClass();
                    a((String) obj);
                }
            } else {
                String path2 = w8aVar.getPath();
                if (path2 != null) {
                    a(path2);
                }
            }
        }
    }

    public abstract void onCreate(w8a w8aVar);

    public void onDowngrade(w8a w8aVar, int i, int i2) {
        w8aVar.getClass();
        throw new SQLiteException(ll7.i(i, i2, "Can't downgrade database from version ", " to "));
    }

    public abstract void onOpen(w8a w8aVar);

    public abstract void onUpgrade(w8a w8aVar, int i, int i2);
}
