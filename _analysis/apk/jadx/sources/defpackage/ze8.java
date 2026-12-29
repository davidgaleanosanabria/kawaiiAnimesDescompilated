package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ze8 {
    public final ArrayList a = new ArrayList();
    public final wba b;
    public p85 c;
    public p85 d;
    public int e;
    public boolean f;

    public ze8(wba wbaVar, ArrayList arrayList) {
        p85 p85Var = p85.e;
        this.c = p85Var;
        this.d = p85Var;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = wbaVar.b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            p85 p85Var2 = wbaVar.c;
            p85 p85Var3 = wbaVar.d;
            this.c = p85Var2;
            this.d = p85Var3;
            c();
            b(wbaVar.e);
        }
        this.b = wbaVar;
    }

    public final void a(ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r02 r02Var = (r02) arrayList.get(i);
            r02Var.getClass();
            if (true == z) {
                ze8 ze8Var = r02Var.e;
                if (ze8Var != null) {
                    throw new IllegalStateException(r02Var + " (" + (i + 1) + "/" + size + ") is already controlled by " + ze8Var + " but is still added to " + this);
                }
                r02Var.e = this;
                this.a.add(r02Var);
            }
        }
    }

    public final void b(int i) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r02 r02Var = (r02) arrayList.get(size);
            if (!r02Var.g) {
                ColorDrawable colorDrawable = r02Var.f;
                if (r02Var.h != i) {
                    r02Var.h = i;
                    colorDrawable.setColor(i);
                    ye8 ye8Var = r02Var.b;
                    ye8Var.e = colorDrawable;
                    i95 i95Var = ye8Var.i;
                    if (i95Var != null) {
                        ((View) i95Var.F).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i;
        p85 p85VarC;
        ArrayList arrayList = this.a;
        p85 p85Var = p85.e;
        p85 p85VarA = p85Var;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r02 r02Var = (r02) arrayList.get(size);
            p85 p85Var2 = this.c;
            p85 p85Var3 = this.d;
            r02Var.c = p85Var2;
            ye8 ye8Var = r02Var.b;
            r02Var.d = p85Var3;
            if (!ye8Var.c.equals(p85VarA)) {
                ye8Var.c = p85VarA;
                i95 i95Var = ye8Var.i;
                if (i95Var != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i95Var.E;
                    layoutParams.leftMargin = p85VarA.a;
                    layoutParams.topMargin = p85VarA.b;
                    layoutParams.rightMargin = p85VarA.c;
                    layoutParams.bottomMargin = p85VarA.d;
                    ((View) i95Var.F).setLayoutParams(layoutParams);
                }
            }
            byte b = r02Var.a;
            if (b == 1) {
                i = r02Var.c.a;
                int i2 = r02Var.d.a;
                if (ye8Var.a != i2) {
                    ye8Var.a = i2;
                    i95 i95Var2 = ye8Var.i;
                    if (i95Var2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) i95Var2.E;
                        layoutParams2.width = i2;
                        ((View) i95Var2.F).setLayoutParams(layoutParams2);
                    }
                }
                p85VarC = p85.c(i, 0, 0, 0);
            } else if (b == 2) {
                i = r02Var.c.b;
                int i3 = r02Var.d.b;
                if (ye8Var.b != i3) {
                    ye8Var.b = i3;
                    i95 i95Var3 = ye8Var.i;
                    if (i95Var3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) i95Var3.E;
                        layoutParams3.height = i3;
                        ((View) i95Var3.F).setLayoutParams(layoutParams3);
                    }
                }
                p85VarC = p85.c(0, i, 0, 0);
            } else if (b == 4) {
                i = r02Var.c.c;
                int i4 = r02Var.d.c;
                if (ye8Var.a != i4) {
                    ye8Var.a = i4;
                    i95 i95Var4 = ye8Var.i;
                    if (i95Var4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) i95Var4.E;
                        layoutParams4.width = i4;
                        ((View) i95Var4.F).setLayoutParams(layoutParams4);
                    }
                }
                p85VarC = p85.c(0, 0, i, 0);
            } else if (b != 8) {
                p85VarC = p85Var;
                i = 0;
            } else {
                i = r02Var.c.d;
                int i5 = r02Var.d.d;
                if (ye8Var.b != i5) {
                    ye8Var.b = i5;
                    i95 i95Var5 = ye8Var.i;
                    if (i95Var5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) i95Var5.E;
                        layoutParams5.height = i5;
                        ((View) i95Var5.F).setLayoutParams(layoutParams5);
                    }
                }
                p85VarC = p85.c(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (ye8Var.d != z) {
                ye8Var.d = z;
                i95 i95Var6 = ye8Var.i;
                if (i95Var6 != null) {
                    ((View) i95Var6.F).setVisibility(z ? 0 : 8);
                }
            }
            float f = 0.0f;
            r02Var.a(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            r02Var.b(f);
            p85VarA = p85.a(p85VarA, p85VarC);
        }
    }
}
