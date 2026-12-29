/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b\u00a8\u0006\f\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "", "Draft", "PickColor", "ChangePhoto", "Save", "Cancel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Cancel;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$ChangePhoto;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Draft;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$PickColor;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Save;", "KawaiiAnimesKMP:composeApp"})
public sealed interface AppearanceOutcome {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Cancel;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Cancel
    implements AppearanceOutcome {
        public static final Cancel INSTANCE = new Cancel();
        @JvmField
        private static int $stable;

        private Cancel() {
        }

        public final String toString() {
            return "Cancel";
        }

        public final int hashCode() {
            return -1156216819;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cancel)) {
                return false;
            }
            Cancel cfr_ignored_0 = (Cancel)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$ChangePhoto;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class ChangePhoto
    implements AppearanceOutcome {
        public static final ChangePhoto INSTANCE = new ChangePhoto();
        @JvmField
        private static int $stable;

        private ChangePhoto() {
        }

        public final String toString() {
            return "ChangePhoto";
        }

        public final int hashCode() {
            return 318157487;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangePhoto)) {
                return false;
            }
            ChangePhoto cfr_ignored_0 = (ChangePhoto)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Draft;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "getAppearance", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Draft
    implements AppearanceOutcome {
        private final ProfileAppearance appearance;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Draft(ProfileAppearance appearance) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
            this.appearance = var1_1;
        }

        public final ProfileAppearance getAppearance() {
            return this.appearance;
        }

        private ProfileAppearance component1() {
            return this.appearance;
        }

        private static Draft copy(ProfileAppearance appearance) {
            ProfileAppearance profileAppearance;
            Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
            return new Draft(profileAppearance);
        }

        private static /* synthetic */ Draft copy$default$bf1f6e0(Draft object, ProfileAppearance profileAppearance, int n) {
            if ((n & 1) != 0) {
                profileAppearance = ((Draft)object).appearance;
            }
            object = profileAppearance;
            Intrinsics.checkNotNullParameter((Object)object, (String)"appearance");
            return new Draft((ProfileAppearance)object);
        }

        public final String toString() {
            return "Draft(appearance=" + this.appearance + ")";
        }

        public final int hashCode() {
            return this.appearance.hashCode();
        }

        public final boolean equals(Object other) {
            Draft draft;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Draft)) {
                return false;
            }
            draft = draft;
            return Intrinsics.areEqual((Object)this.appearance, (Object)draft.appearance);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$PickColor;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "index", "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class PickColor
    implements AppearanceOutcome {
        private final int index;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public PickColor(int index) {
            void var1_1;
            this.index = var1_1;
        }

        public final int getIndex() {
            return this.index;
        }

        private int component1() {
            return this.index;
        }

        private static PickColor copy(int index) {
            int n;
            return new PickColor(n);
        }

        private static /* synthetic */ PickColor copy$default$4b5a3205(PickColor pickColor, int n, int n2) {
            if ((n2 & 1) != 0) {
                n = pickColor.index;
            }
            int n3 = n;
            return new PickColor(n3);
        }

        public final String toString() {
            return "PickColor(index=" + this.index + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.index);
        }

        public final boolean equals(Object other) {
            PickColor pickColor;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PickColor)) {
                return false;
            }
            pickColor = pickColor;
            return this.index == pickColor.index;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Save;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Save
    implements AppearanceOutcome {
        public static final Save INSTANCE = new Save();
        @JvmField
        private static int $stable;

        private Save() {
        }

        public final String toString() {
            return "Save";
        }

        public final int hashCode() {
            return 1357931472;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Save)) {
                return false;
            }
            Save cfr_ignored_0 = (Save)var1_1;
            return true;
        }
    }
}

