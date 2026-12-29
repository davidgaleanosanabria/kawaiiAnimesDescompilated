package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jo4 extends sw8 implements ge4 {
    public Iterator D;
    public int[] E;
    public int F;
    public int G;
    public boolean H;
    public /* synthetic */ Object I;
    public final /* synthetic */ ko4 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo4(ko4 ko4Var, mj2 mj2Var) {
        super(2, mj2Var);
        this.J = ko4Var;
    }

    @Override // defpackage.wz0
    public final mj2 create(Object obj, mj2 mj2Var) {
        jo4 jo4Var = new jo4(this.J, mj2Var);
        jo4Var.I = obj;
        return jo4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        return ((jo4) create((ze9) obj, (mj2) obj2)).invokeSuspend(oab.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0032 -> B:12:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.wz0
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.I
            ze9 r0 = (defpackage.ze9) r0
            boolean r1 = r9.H
            ko4 r2 = r9.J
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 != r4) goto L1b
            int r1 = r9.G
            int r5 = r9.F
            int[] r6 = r9.E
            java.util.Iterator r7 = r9.D
            defpackage.jy0.F(r10)
            r10 = r7
            goto L5c
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r9)
            r9 = 0
            return r9
        L22:
            defpackage.jy0.F(r10)
            java.util.ArrayList r10 = r2.a
            java.util.Iterator r10 = r10.iterator()
            r1 = r3
        L2c:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L63
            java.lang.Object r5 = r10.next()
            int[] r5 = (int[]) r5
            r6 = r5
            r5 = r1
            r1 = r3
        L3b:
            int r7 = r6.length
            if (r1 >= r7) goto L61
            int r7 = r2.a(r5)
            r8 = -1
            if (r7 == r8) goto L5c
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r5)
            r9.I = r0
            r9.D = r10
            r9.E = r6
            r9.F = r5
            r9.G = r1
            r9.H = r4
            r0.c(r9, r2)
            il2 r9 = defpackage.il2.D
            return r9
        L5c:
            int r1 = r1 + 6
            int r5 = r5 + 6
            goto L3b
        L61:
            r1 = r5
            goto L2c
        L63:
            oab r9 = defpackage.oab.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
