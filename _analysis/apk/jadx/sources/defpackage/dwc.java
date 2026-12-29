package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dwc extends n4c {
    public final AtomicReference d;
    public final kr8 e;

    public dwc(vwc vwcVar) {
        super((byte) 1);
        this.d = new AtomicReference(vwcVar);
        this.e = new kr8(vwcVar.d, (byte) 4);
    }

    @Override // defpackage.n4c
    public final void F(int i) {
        vwc vwcVar = null;
        vwc vwcVar2 = (vwc) this.d.getAndSet(null);
        if (vwcVar2 != null) {
            vwcVar2.O = -1;
            vwcVar2.P = -1;
            vwcVar2.C = null;
            vwcVar2.I = null;
            vwcVar2.M = 0.0d;
            vwcVar2.z();
            vwcVar2.J = false;
            vwcVar2.N = null;
            vwcVar = vwcVar2;
        }
        if (vwcVar != null) {
            vwc.U.a("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = vwcVar.x.get();
                ybc ybcVar = vwcVar.g;
                ybcVar.sendMessage(ybcVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // defpackage.n4c
    public final void I(th0 th0Var, String str, String str2, boolean z) {
        vwc vwcVar = (vwc) this.d.get();
        if (vwcVar == null) {
            return;
        }
        vwcVar.C = th0Var;
        vwcVar.Q = th0Var.D;
        vwcVar.R = str2;
        vwcVar.I = str;
        synchronized (vwc.V) {
        }
    }

    @Override // defpackage.n4c
    public final void J(int i) {
        if (((vwc) this.d.get()) == null) {
            return;
        }
        synchronized (vwc.V) {
        }
    }

    @Override // defpackage.n4c
    public final void K(int i) {
        if (((vwc) this.d.get()) == null) {
            return;
        }
        synchronized (vwc.W) {
        }
    }

    @Override // defpackage.n4c
    public final void L(int i) {
        if (((vwc) this.d.get()) == null) {
            return;
        }
        synchronized (vwc.W) {
        }
    }

    @Override // defpackage.n4c
    public final void M(int i) {
        vwc vwcVar = (vwc) this.d.get();
        if (vwcVar != null) {
            vwcVar.Q = null;
            vwcVar.R = null;
            synchronized (vwc.W) {
            }
            if (vwcVar.E != null) {
                this.e.post(new rzb(this, vwcVar, i));
            }
        }
    }

    @Override // defpackage.n4c
    public final void N() {
        vwc.U.a("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // defpackage.n4c
    public final void O(s1c s1cVar) {
        vwc vwcVar = (vwc) this.d.get();
        if (vwcVar == null) {
            return;
        }
        vwc.U.a("onDeviceStatusChanged", new Object[0]);
        this.e.post(new roc((Object) this, (Object) vwcVar, (Object) s1cVar, (byte) 9));
    }

    @Override // defpackage.n4c
    public final void P(k1c k1cVar) {
        vwc vwcVar = (vwc) this.d.get();
        if (vwcVar == null) {
            return;
        }
        vwc.U.a("onApplicationStatusChanged", new Object[0]);
        this.e.post(new roc((Object) this, (Object) vwcVar, (Object) k1cVar, (byte) 11));
    }

    @Override // defpackage.n4c
    public final void Q(String str, String str2) {
        vwc vwcVar = (vwc) this.d.get();
        if (vwcVar == null) {
            return;
        }
        vwc.U.a("Receive (type=text, ns=%s) %s", str, str2);
        this.e.post(new fu8(this, vwcVar, str, str2));
    }

    @Override // defpackage.n4c
    public final void R(String str, byte[] bArr) {
        if (((vwc) this.d.get()) == null) {
            return;
        }
        wf6 wf6Var = vwc.U;
        vwc.U.a("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // defpackage.n4c
    public final void S(int i, long j) {
        vwc vwcVar = (vwc) this.d.get();
        if (vwcVar == null) {
            return;
        }
        vwcVar.B(j);
    }

    @Override // defpackage.n4c
    public final void T(long j) {
        vwc vwcVar = (vwc) this.d.get();
        if (vwcVar == null) {
            return;
        }
        vwcVar.B(j);
    }
}
