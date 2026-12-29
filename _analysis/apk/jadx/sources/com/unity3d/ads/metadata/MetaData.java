package com.unity3d.ads.metadata;

import android.content.Context;
import defpackage.e53;
import defpackage.i6c;
import defpackage.ji5;
import defpackage.s2a;
import defpackage.w2a;
import defpackage.x2a;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MetaData extends ji5 {
    public final Context b;
    public String c;

    public MetaData(Context context) {
        this.b = context.getApplicationContext();
    }

    public void commit() {
        if (!x2a.c(this.b)) {
            e53.c("Unity Ads could not commit metadata due to storage error");
            return;
        }
        s2a s2aVarA = x2a.a(getStorageType());
        if (getData() == null || s2aVarA == null) {
            return;
        }
        Iterator<String> itKeys = getData().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objM = get(next);
            if (s2aVarA.get(next) != null && (s2aVarA.get(next) instanceof JSONObject) && (get(next) instanceof JSONObject)) {
                try {
                    objM = i6c.M((JSONObject) objM, (JSONObject) s2aVarA.get(next));
                } catch (Exception e) {
                    e53.d("Exception merging JSONs", e);
                }
            }
            s2aVarA.set(next, objM);
        }
        s2aVarA.h();
        s2aVarA.g(getData());
    }

    public final String d(String str) {
        if (getCategory() == null) {
            return str;
        }
        return getCategory() + "." + str;
    }

    public final synchronized boolean e(Object obj, String str) {
        initData();
        return super.set(d(str), obj);
    }

    public String getCategory() {
        return this.c;
    }

    public w2a getStorageType() {
        return w2a.E;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0044  */
    @Override // defpackage.ji5
    public synchronized boolean set(String str, Object obj) {
        boolean z;
        initData();
        if (super.set(d(str) + ".value", obj)) {
            if (super.set(d(str) + ".ts", Long.valueOf(System.currentTimeMillis()))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    public void setCategory(String str) {
        this.c = str;
    }

    private synchronized boolean set(String str, int i) {
        return set(str, Integer.valueOf(i));
    }

    private synchronized boolean set(String str, long j) {
        return set(str, Long.valueOf(j));
    }

    private synchronized boolean set(String str, boolean z) {
        return set(str, Boolean.valueOf(z));
    }
}
