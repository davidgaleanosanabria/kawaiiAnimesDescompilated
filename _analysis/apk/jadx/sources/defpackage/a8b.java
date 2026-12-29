package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a8b extends z7b {
    @Override // defpackage.z7b
    public final Font L(ob4 ob4Var) {
        Font fontA;
        Uri uri = ob4Var.a;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = ob4Var.e;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (fontA = u7b.a(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return fontA;
                }
                try {
                    return new Font.Builder(fontA).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                }
            }
        }
        return null;
    }
}
