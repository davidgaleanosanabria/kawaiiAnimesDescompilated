package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x47 extends bda {
    public abstract String composeName(String str, String str2);

    public abstract String elementName(SerialDescriptor serialDescriptor, int i);

    @Override // defpackage.bda
    public final String getTag(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return nested(elementName(serialDescriptor, i));
    }

    public final String nested(String str) {
        str.getClass();
        String str2 = (String) getCurrentTagOrNull();
        if (str2 == null) {
            str2 = "";
        }
        return composeName(str2, str);
    }
}
