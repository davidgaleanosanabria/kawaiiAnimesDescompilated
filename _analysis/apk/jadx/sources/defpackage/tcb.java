package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tcb extends vcb {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tcb(Unsafe unsafe, byte b) {
        super(unsafe, (byte) 1);
        this.c = b;
    }

    @Override // defpackage.vcb
    public final boolean a(Object obj, long j) {
        switch (this.c) {
            case 0:
                if (xcb.g) {
                    if (xcb.d(obj, j) == 0) {
                        return false;
                    }
                } else if (xcb.e(obj, j) == 0) {
                    return false;
                }
                return true;
            default:
                if (xcb.g) {
                    if (xcb.d(obj, j) == 0) {
                        return false;
                    }
                } else if (xcb.e(obj, j) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // defpackage.vcb
    public final double c(Object obj, long j) {
        switch (this.c) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    @Override // defpackage.vcb
    public final float d(Object obj, long j) {
        switch (this.c) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    @Override // defpackage.vcb
    public final void e(Object obj, long j, boolean z) {
        switch (this.c) {
            case 0:
                if (!xcb.g) {
                    xcb.l(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    xcb.k(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!xcb.g) {
                    xcb.l(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    xcb.k(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.vcb
    public final void f(long j, Object obj, byte b) {
        switch (this.c) {
            case 0:
                if (!xcb.g) {
                    xcb.l(j, obj, b);
                } else {
                    xcb.k(j, obj, b);
                }
                break;
            default:
                if (!xcb.g) {
                    xcb.l(j, obj, b);
                } else {
                    xcb.k(j, obj, b);
                }
                break;
        }
    }

    @Override // defpackage.vcb
    public final void g(Object obj, long j, double d) {
        switch (this.c) {
            case 0:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.vcb
    public final void h(Object obj, long j, float f) {
        switch (this.c) {
            case 0:
                this.b.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.b.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.vcb
    public final boolean j() {
        byte b = this.c;
        return false;
    }
}
