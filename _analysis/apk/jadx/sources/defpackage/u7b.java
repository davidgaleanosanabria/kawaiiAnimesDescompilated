package defpackage;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u7b {
    public static final is2 a;
    public static Paint b;

    static {
        Trace.beginSection("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new a8b();
        } else if (i >= 29) {
            a = new z7b();
        } else if (i >= 28) {
            a = new y7b();
        } else if (i >= 26) {
            a = new x7b();
        } else if (w7b.j != null) {
            a = new w7b();
        } else {
            a = new v7b();
        }
        new zu1((byte) 1);
        b = null;
        Trace.endSection();
    }

    public static Font a(Typeface typeface) {
        Paint paint = b;
        if (paint == null) {
            paint = new Paint();
            b = paint;
        }
        paint.setTextSize(10.0f);
        b.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, b);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
