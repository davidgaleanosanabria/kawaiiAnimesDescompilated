package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface ar7 {
    static void a(ar7 ar7Var, qo8 qo8Var) {
        kw kwVar = (kw) ar7Var;
        float f = qo8Var.a;
        float f2 = qo8Var.d;
        float f3 = qo8Var.c;
        float f4 = qo8Var.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            nw.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = kwVar.b;
        if (rectF == null) {
            rectF = new RectF();
            kwVar.b = rectF;
        }
        rectF.set(f, f4, f3, f2);
        Path path = kwVar.a;
        RectF rectF2 = kwVar.b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
    }

    static void b(ar7 ar7Var, qz8 qz8Var) {
        kw kwVar = (kw) ar7Var;
        RectF rectF = kwVar.b;
        if (rectF == null) {
            rectF = new RectF();
            kwVar.b = rectF;
        }
        float f = qz8Var.a;
        long j = qz8Var.h;
        long j2 = qz8Var.g;
        long j3 = qz8Var.f;
        long j4 = qz8Var.e;
        rectF.set(f, qz8Var.b, qz8Var.c, qz8Var.d);
        float[] fArr = kwVar.c;
        if (fArr == null) {
            fArr = new float[8];
            kwVar.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = kwVar.a;
        RectF rectF2 = kwVar.b;
        rectF2.getClass();
        float[] fArr2 = kwVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    static void c(kw kwVar, kw kwVar2) {
        Path path = kwVar.a;
        if (kwVar2 != null) {
            path.addPath(kwVar2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            rj6.u("Unable to obtain android.graphics.Path");
        }
    }
}
