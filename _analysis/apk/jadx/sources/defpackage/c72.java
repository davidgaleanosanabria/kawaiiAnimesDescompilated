package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c72 implements jw9 {
    public final /* synthetic */ byte D;
    public int E;
    public Object F;

    public c72(byte b) {
        this.D = b;
        switch (b) {
            case 8:
                this.F = new yp7(8);
                break;
            default:
                this.F = new LinkedHashMap();
                break;
        }
    }

    public static c72 b(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Object radialGradient;
        Shader.TileMode tileMode2;
        int i2;
        TypedArray typedArrayObtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                String name = xml.getName();
                name.getClass();
                byte b = 0;
                Object obj = null;
                if (!name.equals("gradient")) {
                    if (name.equals("selector")) {
                        return new c72(obj, b12.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                int[] iArr = pk8.b;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
                float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayObtainAttributes.getFloat(8, 0.0f) : 0.0f;
                float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayObtainAttributes.getFloat(9, 0.0f) : 0.0f;
                float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayObtainAttributes.getFloat(10, 0.0f) : 0.0f;
                float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayObtainAttributes.getFloat(11, 0.0f) : 0.0f;
                float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayObtainAttributes.getFloat(3, 0.0f) : 0.0f;
                float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayObtainAttributes.getFloat(4, 0.0f) : 0.0f;
                int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayObtainAttributes.getInt(2, 0) : 0;
                int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayObtainAttributes.getColor(0, 0) : 0;
                boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
                int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayObtainAttributes.getColor(7, 0) : 0;
                int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayObtainAttributes.getColor(1, 0) : 0;
                int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayObtainAttributes.getInt(6, 0) : 0;
                float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayObtainAttributes.getFloat(5, 0.0f) : 0.0f;
                typedArrayObtainAttributes.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                float f10 = f9;
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    f = f4;
                    if (next2 == 1) {
                        f2 = f5;
                        break;
                    }
                    int depth2 = xml.getDepth();
                    f2 = f5;
                    if (depth2 < depth && next2 == 3) {
                        break;
                    }
                    if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                        int[] iArr2 = pk8.c;
                        if (theme == null) {
                            typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                            i2 = 0;
                        } else {
                            i2 = 0;
                            typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                        }
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i2);
                        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                        if (!zHasValue || !zHasValue2) {
                            throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                        }
                        int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                        float f11 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                        typedArrayObtainStyledAttributes.recycle();
                        arrayList2.add(Integer.valueOf(color4));
                        arrayList.add(Float.valueOf(f11));
                    }
                    f4 = f;
                    f5 = f2;
                }
                b85 b85Var = arrayList2.size() > 0 ? new b85(arrayList2, arrayList) : null;
                if (b85Var == null) {
                    b85Var = z ? new b85(color, color2, color3) : new b85(color, color3);
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        int[] iArr3 = (int[]) b85Var.E;
                        float[] fArr = (float[]) b85Var.F;
                        if (i4 != 1) {
                            tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                        } else {
                            tileMode2 = Shader.TileMode.REPEAT;
                        }
                        radialGradient = new LinearGradient(f3, f, f2, f6, iArr3, fArr, tileMode2);
                    } else {
                        radialGradient = new SweepGradient(f7, f8, (int[]) b85Var.E, (float[]) b85Var.F);
                    }
                } else {
                    if (f10 <= 0.0f) {
                        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
                    }
                    int[] iArr4 = (int[]) b85Var.E;
                    float[] fArr2 = (float[]) b85Var.F;
                    if (i4 != 1) {
                        tileMode = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                    } else {
                        tileMode = Shader.TileMode.REPEAT;
                    }
                    radialGradient = new RadialGradient(f7, f8, f10, iArr4, fArr2, tileMode);
                }
                byte b2 = 0;
                return new c72(radialGradient, b2, b2);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    public final void a() {
        int i = this.E;
        this.E = i + 1;
        if (i >= 10) {
            this.E = 0;
            Iterator it = ((LinkedHashMap) this.F).values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    rn8 rn8Var = (rn8) e02.u0(arrayList);
                    if ((rn8Var != null ? (v15) rn8Var.a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = i3 - i2;
                        if (((rn8) arrayList.get(i4)).a.get() == null) {
                            arrayList.remove(i4);
                            i2++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public final void c(int i, fl0 fl0Var) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            fl0 fl0Var2 = ((fl0[]) this.F)[i2];
            fl0Var2.getClass();
            if (vc5.g(0L, fl0Var.g - fl0Var2.g) <= 0) {
                break;
            }
            fl0Var2.f = i;
            ((fl0[]) this.F)[i] = fl0Var2;
            i = i2;
        }
        ((fl0[]) this.F)[i] = fl0Var;
        fl0Var.f = i;
    }

    public final long d(av2 av2Var) {
        yp7 yp7Var = (yp7) this.F;
        int i = 0;
        av2Var.k(yp7Var.a, 0, 1, false);
        int i2 = yp7Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        av2Var.k(yp7Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (yp7Var.a[i] & 255);
        }
        this.E = i4 + 1 + this.E;
        return i5;
    }

    public final void e(fl0 fl0Var) {
        fl0 fl0Var2;
        int i = fl0Var.f;
        if (i == -1) {
            fi3.j("Failed requirement.");
            return;
        }
        int i2 = this.E;
        fl0 fl0Var3 = ((fl0[]) this.F)[i2];
        fl0Var3.getClass();
        fl0Var.f = -1;
        ((fl0[]) this.F)[i2] = null;
        this.E = i2 - 1;
        if (fl0Var == fl0Var3) {
            return;
        }
        int iG = vc5.g(0L, fl0Var3.g - fl0Var.g);
        if (iG == 0) {
            ((fl0[]) this.F)[i] = fl0Var3;
            fl0Var3.f = i;
            return;
        }
        if (iG >= 0) {
            c(i, fl0Var3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.E;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                fl0Var2 = ((fl0[]) this.F)[i3];
                fl0Var2.getClass();
            } else {
                fl0Var2 = ((fl0[]) this.F)[i3];
                fl0Var2.getClass();
                fl0 fl0Var4 = ((fl0[]) this.F)[i4];
                fl0Var4.getClass();
                if (vc5.g(0L, fl0Var4.g - fl0Var2.g) >= 0) {
                    fl0Var2 = fl0Var4;
                }
            }
            if (vc5.g(0L, fl0Var2.g - fl0Var3.g) <= 0) {
                break;
            }
            int i6 = fl0Var2.f;
            fl0Var2.f = i;
            ((fl0[]) this.F)[i] = fl0Var2;
            i = i6;
        }
        ((fl0[]) this.F)[i] = fl0Var3;
        fl0Var3.f = i;
    }

    public final void f(dt6 dt6Var, v15 v15Var, Map map, long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.F;
        Object arrayList = linkedHashMap.get(dt6Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(dt6Var, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        rn8 rn8Var = new rn8(new WeakReference(v15Var), map, j);
        if (arrayList2.isEmpty()) {
            arrayList2.add(rn8Var);
        } else {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                rn8 rn8Var2 = (rn8) arrayList2.get(i);
                if (j >= rn8Var2.c) {
                    if (rn8Var2.a.get() == v15Var) {
                        arrayList2.set(i, rn8Var);
                        break;
                    } else {
                        arrayList2.add(i, rn8Var);
                        break;
                    }
                }
            }
        }
        a();
    }

    public final String toString() {
        switch (this.D) {
            case 9:
                x35 x35Var = (x35) this.F;
                int i = x35Var.E;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(iib.Z(x35Var.a(i2)));
                }
                return "UnsupportedBrands{major=" + iib.Z(this.E) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c72(Object obj, int i, byte b) {
        this.D = b;
        this.F = obj;
        this.E = i;
    }

    public c72(int[] iArr, int i) {
        this.D = (byte) 9;
        this.E = i;
        x35 x35Var = x35.F;
        if (iArr != null && iArr.length != 0) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            x35Var = new x35(iArrCopyOf, iArrCopyOf.length);
        }
        this.F = x35Var;
    }

    public /* synthetic */ c72(byte b, boolean z) {
        this.D = b;
    }

    public c72(ArrayList arrayList) {
        this.D = (byte) 7;
        this.F = arrayList;
    }
}
