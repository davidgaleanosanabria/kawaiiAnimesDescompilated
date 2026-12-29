/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u001e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFormValidation;", "", "<init>", "()V", "MIN_PASSWORD_LENGTH", "", "emailRegex", "Lkotlin/text/Regex;", "isValidEmail", "", "email", "", "isValidPassword", "password", "nameError", "name", "showRequired", "emailError", "passwordError", "loginPasswordError", "isLoginValid", "isRegisterValid", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AuthFormValidation {
    public static final AuthFormValidation INSTANCE = new AuthFormValidation();
    private static int MIN_PASSWORD_LENGTH = 7;
    private static final Regex emailRegex = new Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    @JvmField
    private static int $stable;

    private AuthFormValidation() {
    }

    public static boolean isValidEmail(String email) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        return emailRegex.matches((CharSequence)((Object)StringsKt.trim((CharSequence)string2)).toString());
    }

    public static boolean isValidPassword(String password) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        return string2.length() >= 7;
    }

    /*
     * WARNING - void declaration
     */
    public static String nameError(String name, boolean showRequired) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        if (StringsKt.isBlank((CharSequence)string2) && var1_1 != false) {
            return "Ingresa tu nombre";
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final String emailError(String email, boolean showRequired) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        if (StringsKt.isBlank((CharSequence)email) && var2_2 != false) {
            return "Ingresa tu correo electr\u00f3nico";
        }
        if (!StringsKt.isBlank((CharSequence)email) && !AuthFormValidation.isValidEmail((String)var1_1)) {
            return "Ingresa un correo v\u00e1lido (ejemplo@correo.com)";
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final String passwordError(String password, boolean showRequired) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        if (StringsKt.isBlank((CharSequence)password) && var2_2 != false) {
            return "Ingresa tu contrase\u00f1a";
        }
        if (((CharSequence)password).length() > 0 && !AuthFormValidation.isValidPassword((String)var1_1)) {
            return "La contrase\u00f1a debe tener al menos 7 caracteres";
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static String loginPasswordError(String password, boolean showRequired) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        if (((CharSequence)string2).length() == 0 && var1_1 != false) {
            return "Ingresa tu contrase\u00f1a";
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isLoginValid(String email, String password) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        return AuthFormValidation.isValidEmail((String)var1_1) && ((CharSequence)var2_2).length() > 0;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isRegisterValid(String name, String email, String password) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        return !StringsKt.isBlank((CharSequence)((CharSequence)var1_1)) && AuthFormValidation.isValidEmail((String)var2_2) && AuthFormValidation.isValidPassword((String)var3_3);
    }
}

