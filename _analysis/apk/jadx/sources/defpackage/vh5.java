package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vh5 {
    static final /* synthetic */ vh5 $$INSTANCE = new vh5();
    private static final wh5 SnakeCase = new b();
    private static final wh5 KebabCase = new a();

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static final class a implements wh5 {
        @Override // defpackage.wh5
        public String serialNameForJson(SerialDescriptor serialDescriptor, int i, String str) {
            serialDescriptor.getClass();
            str.getClass();
            return vh5.$$INSTANCE.convertCamelCase(str, '-');
        }

        public String toString() {
            return "kotlinx.serialization.json.JsonNamingStrategy.KebabCase";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static final class b implements wh5 {
        @Override // defpackage.wh5
        public String serialNameForJson(SerialDescriptor serialDescriptor, int i, String str) {
            serialDescriptor.getClass();
            str.getClass();
            return vh5.$$INSTANCE.convertCamelCase(str, '_');
        }

        public String toString() {
            return "kotlinx.serialization.json.JsonNamingStrategy.SnakeCase";
        }
    }

    private vh5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertCamelCase(String str, char c) {
        StringBuilder sb = new StringBuilder(str.length() << 1);
        Character chValueOf = null;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isUpperCase(cCharAt)) {
                if (i == 0 && sb.length() > 0 && r5a.V0(sb) != c) {
                    sb.append(c);
                }
                if (chValueOf != null) {
                    sb.append(chValueOf.charValue());
                }
                i++;
                chValueOf = Character.valueOf(Character.toLowerCase(cCharAt));
            } else {
                if (chValueOf != null) {
                    if (i > 1 && Character.isLetter(cCharAt)) {
                        sb.append(c);
                    }
                    sb.append(chValueOf.charValue());
                    chValueOf = null;
                    i = 0;
                }
                sb.append(cCharAt);
            }
        }
        if (chValueOf != null) {
            sb.append(chValueOf.charValue());
        }
        return sb.toString();
    }

    public final wh5 getKebabCase() {
        return KebabCase;
    }

    public final wh5 getSnakeCase() {
        return SnakeCase;
    }
}
