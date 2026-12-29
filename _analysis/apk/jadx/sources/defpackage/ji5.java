package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ji5 {
    public JSONObject a;

    public final synchronized void a(String str) {
        String[] strArrSplit = str.split("\\.");
        JSONObject jSONObject = this.a;
        if (str.length() == 0) {
            return;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            if (jSONObject.has(strArrSplit[i])) {
                try {
                    jSONObject = jSONObject.getJSONObject(strArrSplit[i]);
                } catch (Exception e) {
                    e53.d("Couldn't get existing JSONObject", e);
                }
            } else {
                try {
                    jSONObject = jSONObject.put(strArrSplit[i], new JSONObject()).getJSONObject(strArrSplit[i]);
                } catch (Exception e2) {
                    e53.d("Couldn't create new JSONObject", e2);
                }
            }
        }
    }

    public final synchronized JSONObject b(String str) {
        String[] strArrSplit = str.split("\\.");
        JSONObject jSONObject = this.a;
        if (str.length() == 0) {
            return jSONObject;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!jSONObject.has(strArrSplit[i])) {
                return null;
            }
            try {
                jSONObject = jSONObject.getJSONObject(strArrSplit[i]);
            } catch (Exception e) {
                e53.d("Couldn't read JSONObject: " + strArrSplit[i], e);
                return null;
            }
        }
        return jSONObject;
    }

    public final synchronized String c(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList(Arrays.asList(str.split("\\.")));
        arrayList.remove(arrayList.size() - 1);
        return TextUtils.join(".", arrayList.toArray());
    }

    public synchronized void clearData() {
        this.a = null;
    }

    public synchronized boolean delete(String str) {
        JSONObject jSONObjectB;
        if (this.a == null) {
            e53.c("Data is NULL, readStorage probably not called");
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        return (b(c(str)) == null || (jSONObjectB = b(c(str))) == null || jSONObjectB.remove(strArrSplit[strArrSplit.length - 1]) == null) ? false : true;
    }

    public synchronized Object get(String str) {
        JSONObject jSONObjectB;
        Object obj = null;
        if (this.a == null) {
            e53.c("Data is NULL, readStorage probably not called");
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if (b(c(str)) == null || (jSONObjectB = b(c(str))) == null) {
            return null;
        }
        try {
            if (jSONObjectB.has(strArrSplit[strArrSplit.length - 1])) {
                obj = jSONObjectB.get(strArrSplit[strArrSplit.length - 1]);
            }
        } catch (Exception e) {
            e53.d("Error getting data", e);
        }
        return obj;
    }

    public synchronized JSONObject getData() {
        return this.a;
    }

    public synchronized List<String> getKeys(String str, boolean z) {
        List<String> keys;
        if (!(get(str) instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) get(str);
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (z) {
                    keys = getKeys(str + "." + next, z);
                } else {
                    keys = null;
                }
                arrayList.add(next);
                if (keys != null) {
                    Iterator<String> it = keys.iterator();
                    while (it.hasNext()) {
                        arrayList.add(next + "." + it.next());
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized boolean hasData() {
        JSONObject jSONObject = this.a;
        return jSONObject != null && jSONObject.length() > 0;
    }

    public synchronized boolean initData() {
        if (this.a != null) {
            return false;
        }
        this.a = new JSONObject();
        return true;
    }

    public synchronized boolean set(String str, Object obj) {
        if (this.a == null || str == null || str.length() == 0 || obj == null) {
            e53.c("Storage not properly initialized or incorrect parameters:" + this.a + ", " + str + ", " + obj);
            return false;
        }
        a(c(str));
        if (b(c(str)) == null) {
            e53.a("Cannot set subvalue to an object that is not JSONObject");
            return false;
        }
        JSONObject jSONObjectB = b(c(str));
        String[] strArrSplit = str.split("\\.");
        if (jSONObjectB != null) {
            try {
                jSONObjectB.put(strArrSplit[strArrSplit.length - 1], obj);
            } catch (JSONException e) {
                e53.d("Couldn't set value", e);
                return false;
            }
        }
        return true;
    }

    public synchronized void setData(JSONObject jSONObject) {
        this.a = jSONObject;
    }
}
