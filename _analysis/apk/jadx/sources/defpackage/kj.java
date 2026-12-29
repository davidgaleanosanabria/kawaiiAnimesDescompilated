package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kj implements vj1 {
    public Canvas a = lj.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.vj1
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.vj1
    public final void b(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.vj1
    public final void c(float f, long j, cw cwVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, cwVar.a);
    }

    @Override // defpackage.vj1
    public final void d(ar7 ar7Var, int i) {
        Canvas canvas = this.a;
        if (ar7Var instanceof kw) {
            canvas.clipPath(((kw) ar7Var).a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
        } else {
            rj6.u("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.vj1
    public final void e(ar7 ar7Var, cw cwVar) {
        Canvas canvas = this.a;
        if (ar7Var instanceof kw) {
            canvas.drawPath(((kw) ar7Var).a, m8b.t(cwVar));
        } else {
            rj6.u("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.vj1
    public final void f(w15 w15Var, long j, cw cwVar) {
        this.a.drawBitmap(ql6.c(w15Var), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), cwVar.a);
    }

    @Override // defpackage.vj1
    public final void g(float f, float f2, float f3, float f4, cw cwVar) {
        this.a.drawOval(f, f2, f3, f4, cwVar.a);
    }

    @Override // defpackage.vj1
    public final void h(float f, float f2, float f3, float f4, float f5, float f6, cw cwVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, m8b.t(cwVar));
    }

    @Override // defpackage.vj1
    public final void i() {
        this.a.save();
    }

    @Override // defpackage.vj1
    public final void j(long j, long j2, cw cwVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), cwVar.a);
    }

    @Override // defpackage.vj1
    public final void k() {
        vec.v(this.a, false);
    }

    @Override // defpackage.vj1
    public final void l(float f, float f2, float f3, float f4, cw cwVar) {
        this.a.drawRect(f, f2, f3, f4, m8b.t(cwVar));
    }

    @Override // defpackage.vj1
    public final void m(float[] fArr) {
        if (zab.p(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        d3b.T(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.vj1
    public final void n(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.vj1
    public final void o(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.vj1
    public final void p() {
        this.a.restore();
    }

    @Override // defpackage.vj1
    public final void r(w15 w15Var, long j, long j2, long j3, cw cwVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapC = ql6.c(w15Var);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapC, rect, rect2, cwVar.a);
    }

    @Override // defpackage.vj1
    public final void s(qo8 qo8Var, cw cwVar) {
        this.a.saveLayer(qo8Var.a, qo8Var.b, qo8Var.c, qo8Var.d, m8b.t(cwVar), 31);
    }

    @Override // defpackage.vj1
    public final void t() {
        vec.v(this.a, true);
    }

    @Override // defpackage.vj1
    public final void u(float f, float f2, float f3, float f4, float f5, float f6, cw cwVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, cwVar.a);
    }
}
