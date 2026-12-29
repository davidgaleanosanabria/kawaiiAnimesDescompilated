/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/LanguageMapper;", "", "<init>", "()V", "toDownloadInt", "", "lang", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "toDbCode", "toNavCode", "langInt", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LanguageMapper {
    public static final LanguageMapper INSTANCE = new LanguageMapper();

    private LanguageMapper() {
    }

    public static Integer toDownloadInt(String lang) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)lang, (String)"lang");
        switch (lang) {
            case "0": 
            case "sub": {
                return 0;
            }
            case "1": 
            case "lat": {
                return 1;
            }
            case "2": 
            case "cas": {
                return 2;
            }
        }
        return StringsKt.toIntOrNull((String)string2);
    }

    public static String toDbCode(String lang) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)lang, (String)"lang");
        switch (lang) {
            case "sub": {
                return "0";
            }
            case "lat": {
                return "1";
            }
            case "cas": {
                return "2";
            }
        }
        return string2;
    }

    public static String toNavCode(int langInt) {
        switch (langInt) {
            case 0: {
                return "0";
            }
            case 1: {
                return "1";
            }
            case 2: {
                return "2";
            }
        }
        return "0";
    }
}

