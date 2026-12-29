package defpackage;

import android.graphics.ImageDecoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d2a implements bt2 {
    public final ImageDecoder.Source a;
    public final AutoCloseable b;
    public final ol7 c;
    public final le9 d;

    public d2a(ImageDecoder.Source source, AutoCloseable autoCloseable, ol7 ol7Var, le9 le9Var) {
        this.a = source;
        this.b = autoCloseable;
        this.c = ol7Var;
        this.d = le9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.bt2
    public final Object a(oj2 oj2Var) {
        b2a b2aVar;
        le9 le9Var;
        if (oj2Var instanceof b2a) {
            b2aVar = (b2a) oj2Var;
            int i = b2aVar.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                b2aVar.G = i - Integer.MIN_VALUE;
            } else {
                b2aVar = new b2a(this, oj2Var);
            }
        } else {
            b2aVar = new b2a(this, oj2Var);
        }
        Object obj = b2aVar.E;
        int i2 = b2aVar.G;
        if (i2 == 0) {
            jy0.F(obj);
            le9 le9Var2 = this.d;
            b2aVar.D = le9Var2;
            b2aVar.G = 1;
            Object objA = le9Var2.a(b2aVar);
            il2 il2Var = il2.D;
            if (objA == il2Var) {
                return il2Var;
            }
            le9Var = le9Var2;
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            le9Var = b2aVar.D;
            jy0.F(obj);
        }
        try {
            AutoCloseable autoCloseable = this.b;
            try {
                to8 to8Var = new to8();
                ys2 ys2Var = new ys2(new c41(ImageDecoder.decodeBitmap(this.a, new c2a(this, to8Var))), to8Var.D);
                ql6.s(autoCloseable, null);
                le9Var.c();
                return ys2Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ql6.s(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            le9Var.c();
            throw th3;
        }
    }
}
