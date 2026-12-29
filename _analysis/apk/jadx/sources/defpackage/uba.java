package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uba extends View {
    public final /* synthetic */ ViewGroup D;
    public final /* synthetic */ wba E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uba(wba wbaVar, Context context, ViewGroup viewGroup) {
        super(context);
        this.E = wbaVar;
        this.D = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        wba wbaVar = this.E;
        ArrayList arrayList = wbaVar.b;
        Drawable background = this.D.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (wbaVar.e != color) {
            wbaVar.e = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ze8) arrayList.get(size)).b(color);
            }
        }
    }
}
