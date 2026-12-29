package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ftc implements ServiceConnection, ewc {
    public boolean G;
    public IBinder H;
    public final gqc I;
    public ComponentName J;
    public krc K;
    public final /* synthetic */ jvc L;
    public int E = 0;
    public final HashMap D = new HashMap();
    public byte F = 2;

    public ftc(jvc jvcVar, gqc gqcVar) {
        this.L = jvcVar;
        this.I = gqcVar;
    }

    public final bg2 a(String str, Executor executor) {
        try {
            Intent intentA = fac.a(this.L.b, this.I);
            this.F = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(wec.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                jvc jvcVar = this.L;
                y47 y47Var = jvcVar.d;
                Context context = jvcVar.b;
                gqc gqcVar = this.I;
                boolean zQ = y47Var.Q(context, str, intentA, this, 4225, executor);
                this.G = zQ;
                if (!zQ) {
                    this.F = (byte) 2;
                    try {
                        jvcVar.d.M(jvcVar.b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    return new bg2(16, null, null);
                }
                this.K = new krc(gqcVar, this);
                jvcVar.c.sendMessageDelayed(jvcVar.c.obtainMessage(1, this.K), jvcVar.f);
                return bg2.J;
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (e9c e) {
            return e.D;
        }
    }

    public final /* synthetic */ void b() {
        jvc jvcVar = this.L;
        synchronized (jvcVar.a) {
            jvcVar.e(this);
        }
        try {
            jvc jvcVar2 = this.L;
            jvcVar2.d.M(jvcVar2.b, this);
        } finally {
            this.G = false;
            this.F = (byte) 2;
        }
    }

    public final void c(ArrayList arrayList, int i, ComponentName componentName) {
        Object obj;
        Object value;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            synchronized (this.L.a) {
                if (this.E != i) {
                    return;
                }
                obj = this.D.get(entry.getKey());
                value = entry.getValue();
            }
            if (obj == value) {
                ((ServiceConnection) entry.getValue()).onServiceDisconnected(componentName);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        ArrayList arrayList;
        Object obj;
        Object value;
        jvc jvcVar = this.L;
        synchronized (jvcVar.a) {
            jvcVar.e(this);
            this.H = iBinder;
            this.J = componentName;
            this.F = (byte) 1;
            i = this.E + 1;
            this.E = i;
            HashMap map = this.D;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry((ServiceConnection) entry.getKey(), (ServiceConnection) entry.getValue()));
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry entry2 = (Map.Entry) arrayList.get(i2);
            synchronized (this.L.a) {
                if (this.E != i) {
                    return;
                }
                obj = this.D.get(entry2.getKey());
                value = entry2.getValue();
            }
            if (obj == value) {
                ((ServiceConnection) entry2.getValue()).onServiceConnected(componentName, iBinder);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i;
        ArrayList arrayList;
        jvc jvcVar = this.L;
        synchronized (jvcVar.a) {
            jvcVar.e(this);
            this.H = null;
            this.J = componentName;
            this.F = (byte) 2;
            i = this.E + 1;
            this.E = i;
            HashMap map = this.D;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry((ServiceConnection) entry.getKey(), (ServiceConnection) entry.getValue()));
            }
        }
        c(arrayList, i, componentName);
    }
}
