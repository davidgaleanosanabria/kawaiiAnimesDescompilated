package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AuthFormValidation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthFormValidation.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tJ\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u001e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFormValidation;", "", "<init>", "()V", "MIN_PASSWORD_LENGTH", "", "emailRegex", "Lkotlin/text/Regex;", "isValidEmail", "", "email", "", "isValidPassword", "password", "nameError", "name", "showRequired", "emailError", "passwordError", "loginPasswordError", "isLoginValid", "isRegisterValid", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class AuthFormValidation {
    private static int MIN_PASSWORD_LENGTH = 7;

    @JvmField
    private static int $stable;
    public static final AuthFormValidation INSTANCE = new AuthFormValidation();
    private static final Regex emailRegex = new Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private AuthFormValidation() {
    }

    public static boolean isValidEmail(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        return emailRegex.matches(StringsKt.trim(email).toString());
    }

    public static boolean isValidPassword(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        return password.length() >= 7;
    }

    public static String nameError(String name, boolean showRequired) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (StringsKt.isBlank(name) && showRequired) {
            return "Ingresa tu nombre";
        }
        return null;
    }

    public final String emailError(String email, boolean showRequired) {
        Intrinsics.checkNotNullParameter(email, "email");
        if (StringsKt.isBlank(email) && showRequired) {
            return "Ingresa tu correo electrónico";
        }
        if (!(!StringsKt.isBlank(email)) || isValidEmail(email)) {
            return null;
        }
        return "Ingresa un correo válido (ejemplo@correo.com)";
    }

    public final String passwordError(String password, boolean showRequired) {
        Intrinsics.checkNotNullParameter(password, "password");
        if (StringsKt.isBlank(password) && showRequired) {
            return "Ingresa tu contraseña";
        }
        if ((password.length() > 0) && !isValidPassword(password)) {
            return "La contraseña debe tener al menos 7 caracteres";
        }
        return null;
    }

    public static String loginPasswordError(String password, boolean showRequired) {
        Intrinsics.checkNotNullParameter(password, "password");
        if ((password.length() == 0) && showRequired) {
            return "Ingresa tu contraseña";
        }
        return null;
    }

    public final boolean isLoginValid(String email, String password) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        if (isValidEmail(email)) {
            return password.length() > 0;
        }
        return false;
    }

    public final boolean isRegisterValid(String name, String email, String password) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        return (!StringsKt.isBlank(name)) && isValidEmail(email) && isValidPassword(password);
    }
}
