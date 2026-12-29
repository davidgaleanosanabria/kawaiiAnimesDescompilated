package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PasswordStrength.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PasswordStrength.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/PasswordStrength;", "", "<init>", "()V", "LONG_LENGTH", "", "checks", "", "Lcom/darkdeveloper/kawaiianimes/ui/auth/PasswordCheck;", "password", "", "minLength", "level", "Lcom/darkdeveloper/kawaiianimes/ui/auth/StrengthLevel;", "hasLetterAndDigit", "", "hasUpperAndLower", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPasswordStrength.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordStrength.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordStrength\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1111#2,2:39\n1111#2,2:45\n1111#2,2:47\n2118#3,4:41\n*S KotlinDebug\n*F\n+ 1 PasswordStrength.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordStrength\n*L\n20#1:39,2\n34#1:45,2\n36#1:47,2\n26#1:41,4\n*E\n"})
public final class PasswordStrength {
    public static final PasswordStrength INSTANCE = new PasswordStrength();
    private static final int LONG_LENGTH = 12;

    @JvmField
    private static int $stable;

    private PasswordStrength() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<PasswordCheck> checks(String password, int minLength) {
        boolean z;
        Intrinsics.checkNotNullParameter(password, "password");
        PasswordCheck[] passwordCheckArr = new PasswordCheck[4];
        passwordCheckArr[0] = new PasswordCheck("Al menos " + minLength + " caracteres", password.length() >= minLength, true);
        passwordCheckArr[1] = new PasswordCheck("Letras y números", hasLetterAndDigit(password), false);
        passwordCheckArr[2] = new PasswordCheck("Mayúscula y minúscula", hasUpperAndLower(password), false);
        String $this$any$iv = password;
        for (int i = 0; i < $this$any$iv.length(); i++) {
            if (!Character.isLetterOrDigit($this$any$iv.charAt(i))) {
                z = true;
                passwordCheckArr[3] = new PasswordCheck("Un símbolo (! @ # …)", z, false);
                return CollectionsKt.listOf(passwordCheckArr);
            }
        }
        z = false;
        passwordCheckArr[3] = new PasswordCheck("Un símbolo (! @ # …)", z, false);
        return CollectionsKt.listOf(passwordCheckArr);
    }

    private StrengthLevel level(String password, int minLength) {
        int i;
        Intrinsics.checkNotNullParameter(password, "password");
        if (password.length() == 0) {
            return StrengthLevel.Empty;
        }
        if (password.length() < minLength) {
            return StrengthLevel.Weak;
        }
        Iterable<PasswordCheck> $this$count$iv = checks(password, minLength);
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            i = 0;
        } else {
            int count$iv = 0;
            for (PasswordCheck it : $this$count$iv) {
                if (!it.getRequired() && it.getMet()) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i = count$iv;
        }
        int extras = i + (password.length() >= 12 ? 1 : 0);
        if (extras >= 3) {
            return StrengthLevel.Strong;
        }
        return extras == 2 ? StrengthLevel.Good : StrengthLevel.Fair;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    private static boolean hasLetterAndDigit(String password) {
        boolean z;
        boolean z2;
        String $this$any$iv = password;
        int i = 0;
        while (true) {
            if (i >= $this$any$iv.length()) {
                z = false;
                break;
            }
            if (Character.isLetter($this$any$iv.charAt(i))) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return false;
        }
        String $this$any$iv2 = password;
        for (int i2 = 0; i2 < $this$any$iv2.length(); i2++) {
            if (Character.isDigit($this$any$iv2.charAt(i2))) {
                z2 = true;
                if (z2) {
                    return true;
                }
                return false;
            }
        }
        z2 = false;
        if (z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    private static boolean hasUpperAndLower(String password) {
        boolean z;
        boolean z2;
        String $this$any$iv = password;
        int i = 0;
        while (true) {
            if (i >= $this$any$iv.length()) {
                z = false;
                break;
            }
            if (Character.isUpperCase($this$any$iv.charAt(i))) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return false;
        }
        String $this$any$iv2 = password;
        for (int i2 = 0; i2 < $this$any$iv2.length(); i2++) {
            if (Character.isLowerCase($this$any$iv2.charAt(i2))) {
                z2 = true;
                if (z2) {
                    return true;
                }
                return false;
            }
        }
        z2 = false;
        if (z2) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ StrengthLevel level$default$6c8d3352(PasswordStrength passwordStrength, String str, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(str, "password");
        if (str.length() == 0) {
            return StrengthLevel.Empty;
        }
        if (str.length() < 7) {
            return StrengthLevel.Weak;
        }
        List<PasswordCheck> listChecks = passwordStrength.checks(str, 7);
        if ((listChecks instanceof Collection) && listChecks.isEmpty()) {
            i3 = 0;
        } else {
            int i4 = 0;
            for (PasswordCheck passwordCheck : listChecks) {
                if (!passwordCheck.getRequired() && passwordCheck.getMet()) {
                    i4++;
                    if (i4 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i3 = i4;
        }
        int i5 = i3 + (str.length() >= 12 ? 1 : 0);
        if (i5 >= 3) {
            return StrengthLevel.Strong;
        }
        return i5 == 2 ? StrengthLevel.Good : StrengthLevel.Fair;
    }
}
