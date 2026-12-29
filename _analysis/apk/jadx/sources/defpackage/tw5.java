package defpackage;

import java.nio.charset.Charset;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class tw5 implements u54 {
    public int D;
    public final /* synthetic */ yd1 E;
    public final /* synthetic */ ng5 F;
    public final /* synthetic */ vw5 G;
    public final /* synthetic */ KSerializer H;
    public final /* synthetic */ Charset I;

    public tw5(yd1 yd1Var, ng5 ng5Var, vw5 vw5Var, KSerializer kSerializer, Charset charset) {
        this.E = yd1Var;
        this.F = ng5Var;
        this.G = vw5Var;
        this.H = kSerializer;
        this.I = charset;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
    
        if (r3.d(r0) == r8) goto L28;
     */
    @Override // defpackage.u54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r10, defpackage.mj2 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.sw5
            if (r0 == 0) goto L13
            r0 = r11
            sw5 r0 = (defpackage.sw5) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            sw5 r0 = new sw5
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.D
            int r1 = r0.E
            r2 = 0
            yd1 r3 = r9.E
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            il2 r8 = defpackage.il2.D
            if (r1 == 0) goto L47
            if (r1 == r6) goto L3d
            if (r1 == r5) goto L37
            if (r1 != r4) goto L31
            defpackage.jy0.F(r11)
            goto L92
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r9)
            return r7
        L37:
            int r9 = r0.H
            defpackage.jy0.F(r11)
            goto L85
        L3d:
            int r10 = r0.H
            java.lang.Object r1 = r0.G
            defpackage.jy0.F(r11)
            r11 = r10
            r10 = r1
            goto L65
        L47:
            defpackage.jy0.F(r11)
            int r11 = r9.D
            int r1 = r11 + 1
            r9.D = r1
            if (r11 < 0) goto L95
            if (r11 <= 0) goto L65
            ng5 r1 = r9.F
            byte[] r1 = r1.c
            r0.G = r10
            r0.H = r11
            r0.E = r6
            int r6 = r1.length
            java.lang.Object r1 = defpackage.s27.P(r3, r1, r2, r6, r0)
            if (r1 == r8) goto L91
        L65:
            vw5 r1 = r9.G
            jg5 r1 = r1.a
            kotlinx.serialization.KSerializer r6 = r9.H
            yf9 r6 = (defpackage.yf9) r6
            java.lang.String r10 = r1.encodeToString(r6, r10)
            java.nio.charset.Charset r9 = r9.I
            byte[] r9 = defpackage.kp7.N(r10, r9)
            r0.G = r7
            r0.H = r11
            r0.E = r5
            int r10 = r9.length
            java.lang.Object r9 = defpackage.s27.P(r3, r9, r2, r10, r0)
            if (r9 == r8) goto L91
            r9 = r11
        L85:
            r0.G = r7
            r0.H = r9
            r0.E = r4
            java.lang.Object r9 = r3.d(r0)
            if (r9 != r8) goto L92
        L91:
            return r8
        L92:
            oab r9 = defpackage.oab.a
            return r9
        L95:
            java.lang.ArithmeticException r9 = new java.lang.ArithmeticException
            java.lang.String r10 = "Index overflow has happened"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw5.emit(java.lang.Object, mj2):java.lang.Object");
    }
}
