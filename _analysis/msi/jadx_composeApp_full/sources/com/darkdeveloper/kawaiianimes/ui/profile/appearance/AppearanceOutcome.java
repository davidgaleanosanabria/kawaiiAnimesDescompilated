package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "", "Draft", "PickColor", "ChangePhoto", "Save", "Cancel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Cancel;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$ChangePhoto;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Draft;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$PickColor;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Save;", "KawaiiAnimesKMP:composeApp"})
public interface AppearanceOutcome {

    /* JADX INFO: compiled from: AppearanceLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Draft.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Draft;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "getAppearance", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Draft implements AppearanceOutcome {
        private final ProfileAppearance appearance;

        @JvmField
        private static int $stable;

        private ProfileAppearance component1() {
            return this.appearance;
        }

        private static Draft copy(ProfileAppearance appearance) {
            Intrinsics.checkNotNullParameter(appearance, "appearance");
            return new Draft(appearance);
        }

        public final String toString() {
            return "Draft(appearance=" + this.appearance + ")";
        }

        public final int hashCode() {
            return this.appearance.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Draft) && Intrinsics.areEqual(this.appearance, ((Draft) other).appearance);
        }

        static {
            int i = ProfileAppearance.$stable;
        }

        public Draft(ProfileAppearance appearance) {
            Intrinsics.checkNotNullParameter(appearance, "appearance");
            this.appearance = appearance;
        }

        public final ProfileAppearance getAppearance() {
            return this.appearance;
        }

        private static /* synthetic */ Draft copy$default$bf1f6e0(Draft draft, ProfileAppearance profileAppearance, int i) {
            if ((i & 1) != 0) {
                profileAppearance = draft.appearance;
            }
            ProfileAppearance profileAppearance2 = profileAppearance;
            Intrinsics.checkNotNullParameter(profileAppearance2, "appearance");
            return new Draft(profileAppearance2);
        }
    }

    /* JADX INFO: compiled from: AppearanceLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$PickColor.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$PickColor;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "index", "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class PickColor implements AppearanceOutcome {
        private final int index;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.index;
        }

        private static PickColor copy(int index) {
            return new PickColor(index);
        }

        public final String toString() {
            return "PickColor(index=" + this.index + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.index);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PickColor) && this.index == ((PickColor) other).index;
        }

        public PickColor(int index) {
            this.index = index;
        }

        public final int getIndex() {
            return this.index;
        }

        private static /* synthetic */ PickColor copy$default$4b5a3205(PickColor pickColor, int i, int i2) {
            if ((i2 & 1) != 0) {
                i = pickColor.index;
            }
            return new PickColor(i);
        }
    }

    /* JADX INFO: compiled from: AppearanceLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$ChangePhoto.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$ChangePhoto;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ChangePhoto implements AppearanceOutcome {
        public static final ChangePhoto INSTANCE = new ChangePhoto();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "ChangePhoto";
        }

        public final int hashCode() {
            return 318157487;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangePhoto)) {
                return false;
            }
            return true;
        }

        private ChangePhoto() {
        }
    }

    /* JADX INFO: compiled from: AppearanceLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Save.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Save;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Save implements AppearanceOutcome {
        public static final Save INSTANCE = new Save();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Save";
        }

        public final int hashCode() {
            return 1357931472;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Save)) {
                return false;
            }
            return true;
        }

        private Save() {
        }
    }

    /* JADX INFO: compiled from: AppearanceLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Cancel.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome$Cancel;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Cancel implements AppearanceOutcome {
        public static final Cancel INSTANCE = new Cancel();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Cancel";
        }

        public final int hashCode() {
            return -1156216819;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cancel)) {
                return false;
            }
            return true;
        }

        private Cancel() {
        }
    }
}
