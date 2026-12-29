package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a41 extends aq9 {
    public final Context n;
    public final int o;

    public a41(Context context) {
        super(new gt2[1], new z31[1]);
        this.n = context;
        this.o = -1;
    }

    @Override // defpackage.aq9
    public final ht2 g() {
        return new z31(this);
    }

    @Override // defpackage.aq9
    public final et2 i(gt2 gt2Var, ht2 ht2Var, boolean z) {
        z31 z31Var = (z31) ht2Var;
        ByteBuffer byteBuffer = gt2Var.H;
        byteBuffer.getClass();
        i6c.z(byteBuffer.hasArray());
        i6c.p(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.o;
            if (iMax == -1) {
                Context context = this.n;
                if (context != null) {
                    Point pointV = iib.v(context);
                    int i = pointV.x;
                    int i2 = pointV.y;
                    wb4 wb4Var = gt2Var.F;
                    if (wb4Var != null) {
                        int i3 = wb4Var.R;
                        if (i3 != -1) {
                            i *= i3;
                        }
                        int i4 = wb4Var.S;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                    }
                    iMax = (Math.max(i, i2) << 1) - 1;
                } else {
                    iMax = 4096;
                }
            }
            z31Var.H = sbc.n(byteBuffer.array(), byteBuffer.remaining(), iMax);
            z31Var.F = gt2Var.J;
            return null;
        } catch (gq7 e) {
            return new a25("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new a25(e2);
        }
    }
}
