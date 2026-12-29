package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y2c extends vcb {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y2c(Unsafe unsafe, byte b) {
        super(unsafe, (byte) 3);
        this.c = b;
    }

    @Override // defpackage.vcb
    public final boolean k(Object obj, long j) {
        switch (this.c) {
            case 0:
                return z2c.e ? z2c.g(obj, j) : z2c.h(obj, j);
            default:
                return z2c.e ? z2c.g(obj, j) : z2c.h(obj, j);
        }
    }

    @Override // defpackage.vcb
    public final void l(Object obj, long j, boolean z) {
        switch (this.c) {
            case 0:
                if (!z2c.e) {
                    z2c.j(obj, j, z);
                } else {
                    z2c.i(obj, j, z);
                }
                break;
            default:
                if (!z2c.e) {
                    z2c.j(obj, j, z);
                } else {
                    z2c.i(obj, j, z);
                }
                break;
        }
    }

    @Override // defpackage.vcb
    public final float m(Object obj, long j) {
        byte b = this.c;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // defpackage.vcb
    public final void n(Object obj, long j, float f) {
        byte b = this.c;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.vcb
    public final double o(Object obj, long j) {
        byte b = this.c;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // defpackage.vcb
    public final void p(Object obj, long j, double d) {
        switch (this.c) {
            case 0:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }
}
