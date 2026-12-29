package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanguageMapper.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/LanguageMapper.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/LanguageMapper;", "", "<init>", "()V", "toDownloadInt", "", "lang", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "toDbCode", "toNavCode", "langInt", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class LanguageMapper {
    public static final LanguageMapper INSTANCE = new LanguageMapper();

    private LanguageMapper() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0066, code lost:
    
        if (r3.equals("1") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0072, code lost:
    
        if (r3.equals("2") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        if (r3.equals("cas") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r3.equals("lat") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0094, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0099, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x004e, code lost:
    
        if (r3.equals("0") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x005a, code lost:
    
        if (r3.equals("sub") == false) goto L28;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer toDownloadInt(java.lang.String r3) {
        /*
            r0 = r3
            java.lang.String r1 = "lang"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r0 = r3
            r1 = r0
            r4 = r1
            int r0 = r0.hashCode()
            switch(r0) {
                case 48: goto L48;
                case 49: goto L60;
                case 50: goto L6c;
                case 98261: goto L78;
                case 106911: goto L84;
                case 114240: goto L54;
                default: goto L9f;
            }
        L48:
            r0 = r4
            java.lang.String r1 = "0"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L90
            goto L9f
        L54:
            r0 = r4
            java.lang.String r1 = "sub"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L90
            goto L9f
        L60:
            r0 = r4
            java.lang.String r1 = "1"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L95
            goto L9f
        L6c:
            r0 = r4
            java.lang.String r1 = "2"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9a
            goto L9f
        L78:
            r0 = r4
            java.lang.String r1 = "cas"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9a
            goto L9f
        L84:
            r0 = r4
            java.lang.String r1 = "lat"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L95
            goto L9f
        L90:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L95:
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L9a:
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L9f:
            r0 = r3
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.utils.LanguageMapper.toDownloadInt(java.lang.String):java.lang.Integer");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String toDbCode(String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        switch (lang.hashCode()) {
            case 98261:
                if (lang.equals("cas")) {
                    return "2";
                }
                return lang;
            case 106911:
                if (lang.equals("lat")) {
                    return "1";
                }
                return lang;
            case 114240:
                if (lang.equals("sub")) {
                    return "0";
                }
                return lang;
            default:
                return lang;
        }
    }

    public static String toNavCode(int langInt) {
        switch (langInt) {
            case 0:
                return "0";
            case 1:
                return "1";
            case 2:
                return "2";
            default:
                return "0";
        }
    }
}
