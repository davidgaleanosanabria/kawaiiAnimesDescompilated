package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class beb implements wk2, wy8, ni2, nq2, nb5, qdc {
    public static final /* synthetic */ beb E = new beb(1);
    public static final qo8 F = new qo8(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final beb G = new beb(3);
    public static final beb H = new beb(4);
    public static final beb I = new beb(5);
    public static final beb J = new beb(6);
    public static final beb K = new beb(7);
    public static final beb L = new beb(8);
    public static final /* synthetic */ beb M = new beb(18);
    public static final /* synthetic */ beb N = new beb(19);
    public static final /* synthetic */ beb O = new beb(20);
    public static final /* synthetic */ beb P = new beb(21);
    public static final /* synthetic */ beb Q = new beb(22);
    public static final /* synthetic */ beb R = new beb(23);
    public final /* synthetic */ byte D;

    public /* synthetic */ beb(byte b) {
        this.D = b;
    }

    public static e90 b(int i) {
        Object next;
        wo3 wo3Var = e90.I;
        wo3Var.getClass();
        x1 x1Var = new x1(wo3Var, (byte) 0);
        do {
            if (!x1Var.hasNext()) {
                next = null;
                break;
            }
            next = x1Var.next();
        } while (((e90) next).D != i);
        e90 e90Var = (e90) next;
        return e90Var == null ? e90.FINISHED : e90Var;
    }

    public static int d() {
        int i = x23.d;
        x23.d = i << 1;
        return i;
    }

    @Override // defpackage.qdc
    public final Object a() {
        switch (this.D) {
            case 18:
                return new Boolean(((Boolean) a8c.a.get()).booleanValue());
            case 19:
                List list = yhc.a;
                m9c.E.get();
                return (Boolean) n9c.a.f("measurement.rb.attribution.enable_trigger_redaction", true, 5).get();
            case 20:
                List list2 = yhc.a;
                b8c.E.get();
                return (Long) c8c.a.l("measurement.sgtm.upload.min_delay_after_broadcast", 1000L, 54).get();
            case 21:
                List list3 = yhc.a;
                b8c.E.get();
                return (Long) c8c.a.l("measurement.service_client.idle_disconnect_millis", 5000L, 35).get();
            case 22:
                List list4 = yhc.a;
                b8c.E.get();
                return Integer.valueOf((int) ((Long) c8c.a.l("measurement.upload.max_bundle_size", 65536L, 71).get()).longValue());
            default:
                return new Boolean(((Boolean) r9c.b.get()).booleanValue());
        }
    }

    @Override // defpackage.ni2
    public final long c(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    @Override // defpackage.nb5
    public final Object e(Object obj) {
        v53 v53VarB = v53.b(((Integer) obj).intValue());
        return v53VarB == null ? v53.UNRECOGNIZED : v53VarB;
    }

    public final String toString() {
        switch (this.D) {
            case 16:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.nq2
    public final pq2 z() {
        return new hz3(false);
    }
}
