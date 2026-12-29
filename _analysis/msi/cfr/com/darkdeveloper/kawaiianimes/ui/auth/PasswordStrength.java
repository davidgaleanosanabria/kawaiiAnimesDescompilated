/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.auth.PasswordCheck;
import com.darkdeveloper.kawaiianimes.ui.auth.StrengthLevel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/PasswordStrength;", "", "<init>", "()V", "LONG_LENGTH", "", "checks", "", "Lcom/darkdeveloper/kawaiianimes/ui/auth/PasswordCheck;", "password", "", "minLength", "level", "Lcom/darkdeveloper/kawaiianimes/ui/auth/StrengthLevel;", "hasLetterAndDigit", "", "hasUpperAndLower", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nPasswordStrength.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordStrength.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordStrength\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1111#2,2:39\n1111#2,2:45\n1111#2,2:47\n2118#3,4:41\n*S KotlinDebug\n*F\n+ 1 PasswordStrength.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordStrength\n*L\n20#1:39,2\n34#1:45,2\n36#1:47,2\n26#1:41,4\n*E\n"})
public final class PasswordStrength {
    public static final PasswordStrength INSTANCE = new PasswordStrength();
    private static final int LONG_LENGTH = 12;
    @JvmField
    private static int $stable;

    private PasswordStrength() {
    }

    /*
     * WARNING - void declaration
     */
    private List<PasswordCheck> checks(String password, int minLength) {
        boolean bl;
        String string2;
        Object[] objectArray;
        block1: {
            void $this$any$iv;
            int n;
            Intrinsics.checkNotNullParameter((Object)password, (String)"password");
            Object[] objectArray2 = new PasswordCheck[4];
            objectArray = objectArray2;
            objectArray2[0] = new PasswordCheck("Al menos " + minLength + " caracteres", password.length() >= n, true);
            objectArray[1] = new PasswordCheck("Letras y n\u00fameros", PasswordStrength.hasLetterAndDigit(password), false);
            objectArray[2] = new PasswordCheck("May\u00fascula y min\u00fascula", PasswordStrength.hasUpperAndLower(password), false);
            password = password;
            string2 = "Un s\u00edmbolo (! @ # \u2026)";
            Object[] objectArray3 = objectArray;
            for (n = 0; n < $this$any$iv.length(); ++n) {
                char c;
                char c2 = $this$any$iv.charAt(n);
                c2 = c2;
                if (!(!Character.isLetterOrDigit(c))) continue;
                bl = true;
                break block1;
            }
            bl = false;
        }
        boolean bl2 = bl;
        String string3 = string2;
        objectArray3[3] = new PasswordCheck(string3, bl2, false);
        return CollectionsKt.listOf((Object[])objectArray);
    }

    public static /* synthetic */ List checks$default$159417fc(PasswordStrength passwordStrength, String string2, int n, int n2) {
        return passwordStrength.checks(string2, 7);
    }

    /*
     * WARNING - void declaration
     */
    private StrengthLevel level(String password, int minLength) {
        void var1_2;
        int n;
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        if (((CharSequence)password).length() == 0) {
            return StrengthLevel.Empty;
        }
        if (password.length() < minLength) {
            return StrengthLevel.Weak;
        }
        Iterable $this$count$iv = this.checks(password, minLength);
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            n = 0;
        } else {
            void var3_5;
            Iterator iterator;
            int count$iv = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object t = iterator.next();
                PasswordCheck it = (PasswordCheck)t;
                if (!(!it.getRequired() && it.getMet()) || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n = var3_5;
        }
        int extras = n + (password.length() >= 12 ? 1 : 0);
        if (extras >= 3) {
            return StrengthLevel.Strong;
        }
        if (var1_2 == 2) {
            return StrengthLevel.Good;
        }
        return StrengthLevel.Fair;
    }

    public static /* synthetic */ StrengthLevel level$default$6c8d3352(PasswordStrength iterator, String string2, int n, int n2) {
        int n3;
        n = 7;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"password");
        if (((CharSequence)string2).length() == 0) {
            return StrengthLevel.Empty;
        }
        if (string2.length() < n) {
            return StrengthLevel.Weak;
        }
        if ((iterator = (Iterable)((PasswordStrength)((Object)iterator)).checks(string2, n)) instanceof Collection && ((Collection)((Object)iterator)).isEmpty()) {
            n3 = 0;
        } else {
            n = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object object = iterator.next();
                if (!(!((PasswordCheck)(object = (PasswordCheck)object)).getRequired() && ((PasswordCheck)object).getMet()) || ++n >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n3 = n;
        }
        int n4 = n3 + (string2.length() >= 12 ? 1 : 0);
        if (n4 >= 3) {
            return StrengthLevel.Strong;
        }
        if (n4 == 2) {
            return StrengthLevel.Good;
        }
        return StrengthLevel.Fair;
    }

    private static boolean hasLetterAndDigit(String password) {
        boolean bl;
        char c;
        int n;
        CharSequence $this$any$iv;
        block4: {
            $this$any$iv = password;
            for (n = 0; n < $this$any$iv.length(); ++n) {
                char c2;
                c = $this$any$iv.charAt(n);
                c = c;
                if (!Character.isLetter(c2)) continue;
                bl = true;
                break block4;
            }
            bl = false;
        }
        if (bl) {
            boolean bl2;
            block5: {
                String string2;
                $this$any$iv = string2;
                for (n = 0; n < $this$any$iv.length(); ++n) {
                    char c3;
                    c = $this$any$iv.charAt(n);
                    c = c;
                    if (!Character.isDigit(c3)) continue;
                    bl2 = true;
                    break block5;
                }
                bl2 = false;
            }
            if (bl2) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasUpperAndLower(String password) {
        boolean bl;
        char c;
        int n;
        CharSequence $this$any$iv;
        block4: {
            $this$any$iv = password;
            for (n = 0; n < $this$any$iv.length(); ++n) {
                char c2;
                c = $this$any$iv.charAt(n);
                c = c;
                if (!Character.isUpperCase(c2)) continue;
                bl = true;
                break block4;
            }
            bl = false;
        }
        if (bl) {
            boolean bl2;
            block5: {
                String string2;
                $this$any$iv = string2;
                for (n = 0; n < $this$any$iv.length(); ++n) {
                    char c3;
                    c = $this$any$iv.charAt(n);
                    c = c;
                    if (!Character.isLowerCase(c3)) continue;
                    bl2 = true;
                    break block5;
                }
                bl2 = false;
            }
            if (bl2) {
                return true;
            }
        }
        return false;
    }
}

