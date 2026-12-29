package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nk0 implements x0a {
    public final List D;
    public final e8b E;
    public final vd4 F;
    public final sp7 G;
    public boolean H = true;

    public nk0(List list, Object obj, e8b e8bVar, jr6 jr6Var, vd4 vd4Var, y47 y47Var) {
        this.D = list;
        this.E = e8bVar;
        this.F = vd4Var;
        this.G = bw9.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092 A[Catch: all -> 0x00b3, TRY_LEAVE, TryCatch #0 {all -> 0x00b3, blocks: (B:14:0x0032, B:33:0x0092, B:19:0x0044, B:21:0x0049, B:25:0x006f, B:31:0x0088), top: B:39:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0092 -> B:34:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.oj2 r13) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk0.b(oj2):java.lang.Object");
    }

    @Override // defpackage.x0a
    public final Object getValue() {
        return this.G.getValue();
    }
}
