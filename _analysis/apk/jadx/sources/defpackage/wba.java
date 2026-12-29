package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wba {
    public final uba a;
    public final ArrayList b = new ArrayList();
    public p85 c;
    public p85 d;
    public int e;

    public wba(ViewGroup viewGroup) {
        View childAt;
        p85 p85Var = p85.e;
        this.c = p85Var;
        this.d = p85Var;
        Drawable background = viewGroup.getBackground();
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        uba ubaVar = new uba(this, viewGroup.getContext(), viewGroup);
        this.a = ubaVar;
        ubaVar.setVisibility(8);
        ubaVar.setWillNotDraw(true);
        mk4 mk4Var = new mk4((Object) this, (byte) 14);
        int i = pmb.a;
        kmb.b(ubaVar, mk4Var);
        ntb.a(ubaVar, new vba(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(ubaVar, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new op(viewGroup, ubaVar, (byte) 2));
        }
    }
}
