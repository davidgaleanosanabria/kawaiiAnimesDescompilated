/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.input.key.Key
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.key.Key;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001f\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\f\u0010\r\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileActions;", "", "<init>", "()V", "visible", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "premium", "", "forKey", "key", "Landroidx/compose/ui/input/key/Key;", "forKey-odU-Sow", "(JZ)Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nProfileLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileActions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n777#2:127\n873#2,2:128\n296#2,2:130\n*S KotlinDebug\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileActions\n*L\n110#1:127\n110#1:128,2\n119#1:130,2\n*E\n"})
public final class ProfileActions {
    public static final ProfileActions INSTANCE = new ProfileActions();
    @JvmField
    private static int $stable;

    private ProfileActions() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<ProfileAction> visible(boolean premium) {
        void var2_2;
        Object object = (Iterable)ProfileAction.getEntries();
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            Object element$iv$iv = object.next();
            ProfileAction profileAction = (ProfileAction)((Object)element$iv$iv);
            if (!(switch (WhenMappings.$EnumSwitchMapping$0[profileAction.ordinal()]) {
                case 1, 2, 3 -> false;
                case 4 -> premium;
                default -> true;
            })) continue;
            destination$iv$iv.add(var3_3);
        }
        return (List)var2_2;
    }

    /*
     * WARNING - void declaration
     */
    public final ProfileAction forKey-odU-Sow(long key, boolean premium) {
        Object v0;
        block2: {
            void var3_2;
            if (!premium && Key.equals-impl0((long)key, (long)ProfileAction.Points.getKey-EK5gGoQ())) {
                return ProfileAction.Points;
            }
            Object object = ProfileActions.visible((boolean)var3_2);
            object = object.iterator();
            while (object.hasNext()) {
                Object element$iv = object.next();
                ProfileAction profileAction = (ProfileAction)((Object)element$iv);
                if (!Key.equals-impl0((long)profileAction.getKey-EK5gGoQ(), (long)key)) continue;
                v0 = element$iv;
                break block2;
            }
            v0 = null;
        }
        return v0;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileAction.values().length];
            try {
                nArray[ProfileAction.Points.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Settings.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Downloads.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Devices.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

