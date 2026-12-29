package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v75 {
    public final /* synthetic */ byte a;
    public final ft4 b;
    public final ft4 c;
    public final ft4 d;
    public final ft4 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public v75(v75[] v75VarArr) {
        final byte b = 0;
        this.a = (byte) 0;
        this.f = v75VarArr;
        int length = v75VarArr.length;
        final ft4[] ft4VarArr = new ft4[length];
        for (int i = 0; i < length; i++) {
            ft4VarArr[i] = ((v75[]) this.f)[i].b();
        }
        final byte b2 = 1;
        this.b = new ft4(new ge4() { // from class: nlb
            @Override // defpackage.ge4
            public final Object invoke(Object obj, Object obj2) {
                float fE;
                byte b3 = b2;
                ft4[] ft4VarArr2 = ft4VarArr;
                eu7 eu7Var = (eu7) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fE = fm5.E(eu7Var, false, ft4VarArr2, fFloatValue);
                        break;
                    default:
                        fE = fm5.E(eu7Var, true, ft4VarArr2, fFloatValue);
                        break;
                }
                return Float.valueOf(fE);
            }
        }, (byte) 1);
        int length2 = ((v75[]) this.f).length;
        final ft4[] ft4VarArr2 = new ft4[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            ft4VarArr2[i2] = ((v75[]) this.f)[i2].d();
        }
        this.c = new ft4(new ge4() { // from class: et4
            @Override // defpackage.ge4
            public final Object invoke(Object obj, Object obj2) {
                float fE;
                byte b3 = b2;
                ft4[] ft4VarArr3 = ft4VarArr2;
                eu7 eu7Var = (eu7) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fE = fm5.E(eu7Var, false, ft4VarArr3, fFloatValue);
                        break;
                    default:
                        fE = fm5.E(eu7Var, true, ft4VarArr3, fFloatValue);
                        break;
                }
                return Float.valueOf(fE);
            }
        }, (byte) 0);
        int length3 = ((v75[]) this.f).length;
        final ft4[] ft4VarArr3 = new ft4[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            ft4VarArr3[i3] = ((v75[]) this.f)[i3].c();
        }
        this.d = new ft4(new ge4() { // from class: nlb
            @Override // defpackage.ge4
            public final Object invoke(Object obj, Object obj2) {
                float fE;
                byte b3 = b;
                ft4[] ft4VarArr4 = ft4VarArr3;
                eu7 eu7Var = (eu7) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fE = fm5.E(eu7Var, false, ft4VarArr4, fFloatValue);
                        break;
                    default:
                        fE = fm5.E(eu7Var, true, ft4VarArr4, fFloatValue);
                        break;
                }
                return Float.valueOf(fE);
            }
        }, (byte) 1);
        int length4 = ((v75[]) this.f).length;
        final ft4[] ft4VarArr4 = new ft4[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            ft4VarArr4[i4] = ((v75[]) this.f)[i4].a();
        }
        this.e = new ft4(new ge4() { // from class: et4
            @Override // defpackage.ge4
            public final Object invoke(Object obj, Object obj2) {
                float fE;
                byte b3 = b;
                ft4[] ft4VarArr5 = ft4VarArr4;
                eu7 eu7Var = (eu7) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fE = fm5.E(eu7Var, false, ft4VarArr5, fFloatValue);
                        break;
                    default:
                        fE = fm5.E(eu7Var, true, ft4VarArr5, fFloatValue);
                        break;
                }
                return Float.valueOf(fE);
            }
        }, (byte) 0);
    }

    public final ft4 a() {
        byte b = this.a;
        return this.e;
    }

    public final ft4 b() {
        byte b = this.a;
        return this.b;
    }

    public final ft4 c() {
        byte b = this.a;
        return this.d;
    }

    public final ft4 d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                return oj0.r0((v75[]) obj, null, "innermostOf(", ")", null, 57);
            default:
                String str = (String) obj;
                return str != null ? dl4.n("RectRulers(", str, ")") : super.toString();
        }
    }

    public v75(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new ft4(null, (byte) 1);
        this.c = new ft4(null, (byte) 0);
        this.d = new ft4(null, (byte) 1);
        this.e = new ft4(null, (byte) 0);
    }
}
