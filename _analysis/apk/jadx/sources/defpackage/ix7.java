package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ix7 {
    public static final ix7 d = new ix7(1.0f, 1.0f);
    public final float a;
    public final float b;
    public final int c;

    static {
        String str = iib.a;
    }

    public ix7(float f, float f2) {
        i6c.p(f > 0.0f);
        i6c.p(f2 > 0.0f);
        this.a = f;
        this.b = f2;
        this.c = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ix7.class == obj.getClass()) {
            ix7 ix7Var = (ix7) obj;
            if (this.a == ix7Var.a && this.b == ix7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.a), Float.valueOf(this.b)};
        String str = iib.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
