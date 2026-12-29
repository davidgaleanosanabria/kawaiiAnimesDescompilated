package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jw1 {
    public final String a;
    public List b = im3.D;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public jw1(String str) {
        this.a = str;
    }

    public static void a(jw1 jw1Var, String str, SerialDescriptor serialDescriptor) {
        jw1Var.getClass();
        str.getClass();
        serialDescriptor.getClass();
        if (!jw1Var.d.add(str)) {
            StringBuilder sbT = dl4.t("Element with name '", str, "' is already registered in ");
            sbT.append(jw1Var.a);
            throw new IllegalArgumentException(sbT.toString().toString());
        }
        jw1Var.c.add(str);
        jw1Var.e.add(serialDescriptor);
        jw1Var.f.add(im3.D);
        jw1Var.g.add(false);
    }
}
