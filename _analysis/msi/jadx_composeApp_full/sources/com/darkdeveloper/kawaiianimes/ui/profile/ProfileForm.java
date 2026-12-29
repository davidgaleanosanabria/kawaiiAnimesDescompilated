package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProfileEditModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileForm.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJB\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0012\u001a\u00020\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileForm;", "", "<init>", "()V", "MIN_PASSWORD", "", "getMIN_PASSWORD", "()I", "emailValid", "", "email", "", "canSave", "name", "currentPassword", "password", "current", "Lkotlin/Pair;", "busy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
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
        Intrinsics.checkNotNullParameter(email, "email");
        return StringsKt.contains$default(email, "@", false, 2, (Object) null) && StringsKt.contains$default(email, ".", false, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    public final boolean canSave(String name, String email, String currentPassword, String password, Pair<String, String> current, boolean busy) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(currentPassword, "currentPassword");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.areEqual(name, current.getFirst())) {
            z = false;
        } else {
            if (!StringsKt.isBlank(name)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean nameChanged = z;
        if (Intrinsics.areEqual(email, current.getSecond())) {
            z2 = false;
        } else {
            if ((!StringsKt.isBlank(email)) && emailValid(email)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        boolean emailChanged = z2;
        if (!(!StringsKt.isBlank(password)) || password.length() < MIN_PASSWORD) {
            z3 = false;
        } else {
            if (!StringsKt.isBlank(currentPassword)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        boolean passwordChange = z3;
        if (busy) {
            return false;
        }
        return nameChanged || emailChanged || passwordChange;
    }
}
