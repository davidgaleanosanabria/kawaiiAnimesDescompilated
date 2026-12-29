package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class wtb extends fub {
    public static boolean n = false;
    public static Method o;
    public static Class p;
    public static Field q;
    public static Field r;
    public final WindowInsets c;
    public p85[] d;
    public p85 e;
    public iub f;
    public p85 g;
    public int h;
    public o83 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public wtb(iub iubVar, WindowInsets windowInsets) {
        super(iubVar);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private o83 D(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return o83.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        sz8 sz8VarB = qh8.B(display, 0);
        sz8 sz8VarB2 = qh8.B(display, 1);
        sz8 sz8VarB3 = qh8.B(display, 2);
        sz8 sz8VarB4 = qh8.B(display, 3);
        return o83.a(point.x, point.y, false, sz8VarB != null ? sz8VarB.b : 0, sz8VarB2 != null ? sz8VarB2.b : 0, sz8VarB3 != null ? sz8VarB3.b : 0, sz8VarB4 != null ? sz8VarB4.b : 0);
    }

    private static List<Rect> E(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[ka9.s(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] F(p85 p85Var) {
        ArrayList arrayList = new ArrayList();
        int i = p85Var.a;
        int i2 = p85Var.d;
        int i3 = p85Var.c;
        int i4 = p85Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, p85Var.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private p85 G(int i, boolean z) {
        p85 p85VarA = p85.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                p85VarA = p85.a(p85VarA, H(i2, z));
            }
        }
        return p85VarA;
    }

    private p85 I() {
        iub iubVar = this.f;
        return iubVar != null ? iubVar.a.l() : p85.e;
    }

    private p85 J(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            rj6.u("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!n) {
            L();
        }
        Method method = o;
        if (method != null && p != null && q != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke != null) {
                    Rect rect = (Rect) q.get(r.get(objInvoke));
                    if (rect != null) {
                        return p85.c(rect.left, rect.top, rect.right, rect.bottom);
                    }
                }
            } catch (ReflectiveOperationException e) {
                e.getMessage();
            }
        }
        return null;
    }

    private static void L() {
        try {
            o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            p = cls;
            q = cls.getDeclaredField("mVisibleInsets");
            r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            q.setAccessible(true);
            r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        n = true;
    }

    public static boolean M(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.fub
    public void A(int i) {
        this.h = i;
    }

    @Override // defpackage.fub
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.fub
    public void C(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public p85 H(int i, boolean z) {
        p85 p85VarL;
        int i2;
        int i3;
        int iK;
        int iJ;
        p85 p85Var = p85.e;
        int iH = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    p85[] p85VarArr = this.d;
                    p85VarL = p85VarArr != null ? p85VarArr[ka9.s(8)] : null;
                    if (p85VarL != null) {
                        return p85VarL;
                    }
                    p85 p85VarN = n();
                    p85 p85VarI = I();
                    int i4 = p85VarN.d;
                    if (i4 > p85VarI.d) {
                        return p85.c(0, 0, 0, i4);
                    }
                    p85 p85Var2 = this.g;
                    if (p85Var2 != null && !p85Var2.equals(p85Var) && (i2 = this.g.d) > p85VarI.d) {
                        return p85.c(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        iub iubVar = this.f;
                        r73 r73VarH = iubVar != null ? iubVar.a.h() : h();
                        if (r73VarH != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int i5 = yi2.i(r73VarH.a);
                                iK = yi2.k(r73VarH.a);
                                iJ = yi2.j(r73VarH.a);
                                iH = yi2.h(r73VarH.a);
                                i3 = i5;
                            } else {
                                i3 = 0;
                                iK = 0;
                                iJ = 0;
                            }
                            return p85.c(i3, iK, iJ, iH);
                        }
                    }
                }
            } else {
                if (z) {
                    p85 p85VarI2 = I();
                    p85 p85VarL2 = l();
                    return p85.c(Math.max(p85VarI2.a, p85VarL2.a), 0, Math.max(p85VarI2.c, p85VarL2.c), Math.max(p85VarI2.d, p85VarL2.d));
                }
                if ((this.h & 2) == 0) {
                    p85 p85VarN2 = n();
                    iub iubVar2 = this.f;
                    p85VarL = iubVar2 != null ? iubVar2.a.l() : null;
                    int iMin = p85VarN2.d;
                    if (p85VarL != null) {
                        iMin = Math.min(iMin, p85VarL.d);
                    }
                    return p85.c(p85VarN2.a, 0, p85VarN2.c, iMin);
                }
            }
        } else {
            if (z) {
                return p85.c(0, Math.max(I().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return p85.c(0, n().b, 0, 0);
            }
        }
        return p85Var;
    }

    public boolean K(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !H(i, false).equals(p85.e);
    }

    @Override // defpackage.fub
    public void d(View view) {
        this.k = view.getWidth();
        this.j = view.getHeight();
        p85 p85VarJ = J(view);
        if (p85VarJ == null) {
            p85VarJ = p85.e;
        }
        x(p85VarJ);
    }

    @Override // defpackage.fub
    public void e(iub iubVar) {
        iubVar.a.y(this.f);
        p85 p85Var = this.g;
        fub fubVar = iubVar.a;
        fubVar.x(p85Var);
        fubVar.A(this.h);
        fubVar.v(this.i);
        fubVar.B(this.l);
        fubVar.C(this.m);
    }

    @Override // defpackage.fub
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        wtb wtbVar = (wtb) obj;
        return Objects.equals(this.g, wtbVar.g) && M(this.h, wtbVar.h);
    }

    @Override // defpackage.fub
    public List<Rect> f(int i) {
        return E(this.l, i);
    }

    @Override // defpackage.fub
    public List<Rect> g(int i) {
        return E(this.m, i);
    }

    @Override // defpackage.fub
    public p85 i(int i) {
        return G(i, false);
    }

    @Override // defpackage.fub
    public p85 j(int i) {
        return G(i, true);
    }

    @Override // defpackage.fub
    public final p85 n() {
        p85 p85Var = this.e;
        if (p85Var != null) {
            return p85Var;
        }
        WindowInsets windowInsets = this.c;
        p85 p85VarC = p85.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = p85VarC;
        return p85VarC;
    }

    @Override // defpackage.fub
    public void p(View view) {
        this.i = D(view);
    }

    @Override // defpackage.fub
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iS = ka9.s(i);
            this.l[iS] = F(i(i));
            if (i != 8) {
                this.m[iS] = F(j(i));
            }
        }
    }

    @Override // defpackage.fub
    public iub r(int i, int i2, int i3, int i4) {
        vtb ptbVar;
        iub iubVarC = iub.c(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            ptbVar = new utb(iubVarC);
        } else if (i5 >= 35) {
            ptbVar = new ttb(iubVarC);
        } else if (i5 >= 34) {
            ptbVar = new stb(iubVarC);
        } else if (i5 >= 31) {
            ptbVar = new rtb(iubVarC);
        } else if (i5 >= 30) {
            ptbVar = new qtb(iubVarC);
        } else {
            ptbVar = i5 >= 29 ? new ptb(iubVarC) : new otb(iubVarC);
        }
        ptbVar.h(iub.a(n(), i, i2, i3, i4));
        ptbVar.f(iub.a(l(), i, i2, i3, i4));
        return ptbVar.b();
    }

    @Override // defpackage.fub
    public boolean t() {
        return this.c.isRound();
    }

    @Override // defpackage.fub
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !K(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.fub
    public void v(o83 o83Var) {
        this.i = o83Var;
    }

    @Override // defpackage.fub
    public void w(p85[] p85VarArr) {
        this.d = p85VarArr;
    }

    @Override // defpackage.fub
    public void x(p85 p85Var) {
        this.g = p85Var;
    }

    @Override // defpackage.fub
    public void y(iub iubVar) {
        this.f = iubVar;
    }

    public wtb(iub iubVar, wtb wtbVar) {
        this(iubVar, new WindowInsets(wtbVar.c));
    }
}
