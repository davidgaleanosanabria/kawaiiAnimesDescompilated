package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q24 {
    public static final q24 a = new q24();
    public static final Map b = Collections.synchronizedMap(new LinkedHashMap());

    public static o24 a(ij9 ij9Var) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ij9Var);
        if (obj != null) {
            return (o24) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + ij9Var + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0098 -> B:21:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.mj2 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.p24
            if (r0 == 0) goto L13
            r0 = r9
            p24 r0 = (defpackage.p24) r0
            int r1 = r0.K
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.K = r1
            goto L18
        L13:
            p24 r0 = new p24
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r8 = r0.I
            int r9 = r0.K
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L36
            if (r9 != r2) goto L30
            java.lang.Object r9 = r0.H
            java.util.LinkedHashMap r3 = r0.G
            ij9 r4 = r0.F
            java.util.Iterator r5 = r0.E
            java.util.LinkedHashMap r6 = r0.D
            defpackage.jy0.F(r8)
            goto L99
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r8)
            return r1
        L36:
            defpackage.jy0.F(r8)
            java.util.Map r8 = defpackage.q24.b
            r8.getClass()
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            int r3 = r8.size()
            int r3 = defpackage.ql6.p0(r3)
            r9.<init>(r3)
            java.util.Set r8 = r8.entrySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
            r3 = r9
        L57:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto Lc2
            java.lang.Object r8 = r5.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            java.lang.Object r4 = r8.getKey()
            ij9 r4 = (defpackage.ij9) r4
            java.lang.Object r8 = r8.getValue()
            o24 r8 = (defpackage.o24) r8
            fe1 r6 = new fe1
            r7 = 26
            r6.<init>(r8, r7)
            r0.D = r3
            r0.E = r5
            r0.F = r4
            r0.G = r3
            r0.H = r9
            r0.K = r2
            qb r8 = new qb
            r7 = 28
            r8.<init>(r6, r1, r7)
            fm3 r6 = defpackage.fm3.D
            java.lang.Object r8 = defpackage.q61.e0(r6, r8, r0)
            il2 r6 = defpackage.il2.D
            if (r8 != r6) goto L98
            return r6
        L98:
            r6 = r3
        L99:
            r4.getClass()
            o24 r8 = a(r4)
            wl2 r8 = r8.b
            if (r8 == 0) goto La9
            r3.put(r9, r8)
            r3 = r6
            goto L57
        La9:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Subscriber "
            r9.<init>(r0)
            r9.append(r4)
            java.lang.String r0 = " has not been registered."
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        Lc2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q24.b(mj2):java.lang.Object");
    }
}
