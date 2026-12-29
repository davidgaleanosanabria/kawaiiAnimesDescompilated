package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y71 implements v71 {
    public final m37 a = new m37(0, new z71[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.qo8 r8, defpackage.oj2 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.x71
            if (r0 == 0) goto L13
            r0 = r9
            x71 r0 = (defpackage.x71) r0
            int r1 = r0.J
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.J = r1
            goto L18
        L13:
            x71 r0 = new x71
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.H
            int r1 = r0.J
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2e
            int r7 = r0.G
            int r8 = r0.F
            java.lang.Object[] r1 = r0.E
            qo8 r3 = r0.D
            defpackage.jy0.F(r9)
            r9 = r3
            goto L63
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r7)
            r7 = 0
            return r7
        L35:
            defpackage.jy0.F(r9)
            m37 r7 = r7.a
            java.lang.Object[] r9 = r7.D
            int r7 = r7.F
            r1 = 0
            r6 = r9
            r9 = r8
            r8 = r1
            r1 = r6
        L43:
            if (r8 >= r7) goto L65
            r3 = r1[r8]
            z71 r3 = (defpackage.z71) r3
            cb r4 = new cb
            r5 = 29
            r4.<init>(r9, r5)
            r0.D = r9
            r0.E = r1
            r0.F = r8
            r0.G = r7
            r0.J = r2
            java.lang.Object r3 = defpackage.jy0.a(r3, r4, r0)
            il2 r4 = defpackage.il2.D
            if (r3 != r4) goto L63
            return r4
        L63:
            int r8 = r8 + r2
            goto L43
        L65:
            oab r7 = defpackage.oab.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y71.a(qo8, oj2):java.lang.Object");
    }
}
