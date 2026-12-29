package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uzc implements Cloneable {
    public final vzc D;
    public vzc E;

    public uzc(vzc vzcVar) {
        this.D = vzcVar;
        if (vzcVar.i()) {
            fi3.j("Default instance must be immutable.");
            throw null;
        }
        this.E = (vzc) vzcVar.h(4, null);
    }

    public final void a() {
        if (this.E.i()) {
            return;
        }
        vzc vzcVar = (vzc) this.D.h(4, null);
        f2c.b.a(vzcVar.getClass()).b(vzcVar, this.E);
        this.E = vzcVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    public final vzc b() {
        boolean zI = this.E.i();
        vzc vzcVar = this.E;
        if (zI) {
            vzcVar.getClass();
            f2c.b.a(vzcVar.getClass()).g(vzcVar);
            vzcVar.j();
            vzcVar = this.E;
        }
        vzcVar.getClass();
        boolean z = true;
        Object objH = vzcVar.h(1, null);
        if (objH != null) {
            if (objH instanceof Byte) {
                byte bByteValue = ((Byte) objH).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        z = false;
                    } else {
                        boolean zF = f2c.b.a(vzcVar.getClass()).f(vzcVar);
                        vzcVar.h(2, true == zF ? vzcVar : null);
                        z = zF;
                    }
                }
            } else {
                boolean zF2 = f2c.b.a(vzcVar.getClass()).f(vzcVar);
                vzcVar.h(2, true == zF2 ? vzcVar : null);
                z = zF2;
            }
        }
        if (z) {
            return vzcVar;
        }
        throw new b72("Message was missing required fields.  (Lite runtime could not determine which fields were missing).", (byte) 12);
    }

    public final void c(vzc vzcVar) {
        vzc vzcVar2 = this.D;
        if (vzcVar != null && !vzcVar2.getClass().isInstance(vzcVar)) {
            fi3.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        } else {
            if (vzcVar2.equals(vzcVar)) {
                return;
            }
            a();
            vzc vzcVar3 = this.E;
            f2c.b.a(vzcVar3.getClass()).b(vzcVar3, vzcVar);
        }
    }

    public final Object clone() {
        uzc uzcVar = (uzc) this.D.h(5, null);
        boolean zI = this.E.i();
        vzc vzcVar = this.E;
        if (zI) {
            vzcVar.getClass();
            f2c.b.a(vzcVar.getClass()).g(vzcVar);
            vzcVar.j();
            vzcVar = this.E;
        }
        uzcVar.E = vzcVar;
        return uzcVar;
    }
}
