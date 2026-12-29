package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s4 {
    public final ph0 a;
    public final dj9 b;
    public final yab c;
    public final sd4 d;
    public final sd4 e;
    public final AtomicBoolean f;
    public volatile Handler g;
    public int h;
    public final ArrayDeque i;
    public long j;
    public Long k;
    public final r4 l;

    public s4(ph0 ph0Var, dj9 dj9Var, yab yabVar) {
        q4 q4Var = new q4((byte) 0);
        q4 q4Var2 = new q4((byte) 1);
        ph0Var.getClass();
        dj9Var.getClass();
        yabVar.getClass();
        this.a = ph0Var;
        this.b = dj9Var;
        this.c = yabVar;
        this.d = q4Var;
        this.e = q4Var2;
        this.f = new AtomicBoolean(false);
        this.h = 50;
        this.i = new ArrayDeque(50);
        this.j = 100000000L;
        this.l = new r4(this);
    }

    public final Integer a() {
        i57 i57VarK;
        l57 l57VarD = ((Boolean) ((u00) this.b).g.getValue()).booleanValue() ? ((u00) this.b).d() : null;
        if (l57VarD == null || (i57VarK = l57VarD.K()) == null || !i57VarK.x()) {
            return null;
        }
        z47 z47VarX = l57VarD.x();
        int iZ = z47VarX.z();
        Integer numValueOf = Integer.valueOf(iZ);
        if (iZ <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 100;
        int iY = z47VarX.y();
        Integer numValueOf2 = iY > 0 ? Integer.valueOf(iY) : null;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 50;
        synchronized (this.i) {
            this.h = iIntValue2;
            this.j = ((long) iIntValue) * 1000000;
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    public final boolean b(int i) {
        boolean z;
        Looper looper;
        boolean zRegisterListener;
        this.a.getClass();
        Context context = by1.b;
        Handler handler = null;
        Object systemService = context != null ? context.getSystemService("sensor") : null;
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
        if (sensorManager == null || defaultSensor == null) {
            this.c.a(2);
            return false;
        }
        int i2 = i * 1000;
        try {
            handler = (Handler) this.d.invoke();
        } catch (Throwable unused) {
            yab yabVar = this.c;
            yabVar.getClass();
            yabVar.a(2);
        }
        if (handler != null) {
            yab yabVar2 = this.c;
            try {
                zRegisterListener = sensorManager.registerListener(this.l, defaultSensor, i2, handler);
                if (!zRegisterListener) {
                    yabVar2.a(2);
                }
            } catch (Exception unused2) {
                yabVar2.getClass();
                yabVar2.a(2);
                zRegisterListener = false;
            }
            z = zRegisterListener;
        }
        if (z) {
            this.g = handler;
        } else if (handler != null && (looper = handler.getLooper()) != null) {
            looper.quitSafely();
        }
        return z;
    }
}
