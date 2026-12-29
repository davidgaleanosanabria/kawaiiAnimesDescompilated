package defpackage;

import android.view.inputmethod.TextAttribute;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qea implements rea {
    public final TextAttribute a;

    public qea(Object obj) {
        this.a = (TextAttribute) obj;
    }

    @Override // defpackage.rea
    public final boolean a() {
        return this.a.isTextSuggestionSelected();
    }
}
