/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJB\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0012\u001a\u00020\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileForm;", "", "<init>", "()V", "MIN_PASSWORD", "", "getMIN_PASSWORD", "()I", "emailValid", "", "email", "", "canSave", "name", "currentPassword", "password", "current", "Lkotlin/Pair;", "busy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileForm {
    public static final ProfileForm INSTANCE = new ProfileForm();
    private static final int MIN_PASSWORD = 7;
    @JvmField
    private static int $stable;

    private ProfileForm() {
    }

    public static int getMIN_PASSWORD() {
        return MIN_PASSWORD;
    }

    public static boolean emailValid(String email) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        return StringsKt.contains$default((CharSequence)email, (CharSequence)"@", (boolean)false, (int)2, null) && StringsKt.contains$default((CharSequence)string2, (CharSequence)".", (boolean)false, (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean canSave(String name, String email, String currentPassword, String password, Pair<String, String> current, boolean busy) {
        void var3_6;
        void var2_4;
        void var1_2;
        boolean passwordChange;
        boolean nameChanged;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)currentPassword, (String)"currentPassword");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter(current, (String)"current");
        boolean bl = !Intrinsics.areEqual((Object)name, (Object)current.getFirst()) && !StringsKt.isBlank((CharSequence)name) ? true : (nameChanged = false);
        boolean emailChanged = !Intrinsics.areEqual((Object)email, (Object)current.getSecond()) && !StringsKt.isBlank((CharSequence)email) && ProfileForm.emailValid(email);
        boolean bl2 = !StringsKt.isBlank((CharSequence)password) && password.length() >= MIN_PASSWORD && !StringsKt.isBlank((CharSequence)currentPassword) ? true : (passwordChange = false);
        return !busy && (var1_2 != false || var2_4 != false || var3_6 != false);
    }
}

