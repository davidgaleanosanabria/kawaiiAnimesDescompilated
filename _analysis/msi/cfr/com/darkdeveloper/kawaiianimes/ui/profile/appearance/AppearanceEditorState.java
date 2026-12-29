/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCallbacks;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCursor;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceLayout;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModel;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceNav;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceOutcome;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceZone;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0005J\u001e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u001cJ\u0016\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020(J\u000e\u00102\u001a\u00020(2\u0006\u00103\u001a\u000200J\u0018\u00104\u001a\u0004\u0018\u0001052\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0015J\u0016\u00106\u001a\u00020(2\u0006\u0010&\u001a\u00020\u00052\u0006\u00107\u001a\u000208J-\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u001c2\u0006\u00107\u001a\u000208\u00a2\u0006\u0004\b=\u0010>R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00158F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b@\u0012\b\bA\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006?"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "premium", "", "canChangePhoto", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;ZZ)V", "getPremium", "()Z", "getCanChangePhoto", "<set-?>", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "draft", "getDraft", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "setDraft", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "draft$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "cursor", "getCursor", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "setCursor", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;)V", "cursor$delegate", "", "picking", "getPicking", "()Ljava/lang/Integer;", "setPicking", "(Ljava/lang/Integer;)V", "picking$delegate", "lastFrame", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "busy", "focus", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;", "row", "col", "chooseColor", "index", "color", "", "closePicker", "selectRemoteFrame", "id", "controlAt", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "activate", "callbacks", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;", "handleKey", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "columns", "handleKey-jhbQyNo", "(Ljava/lang/Object;ZILcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;)Z", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nAppearanceEditorState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceEditorState.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,151:1\n363#2,7:152\n85#3:159\n117#3,2:160\n85#3:162\n117#3,2:163\n85#3:165\n117#3,2:166\n*S KotlinDebug\n*F\n+ 1 AppearanceEditorState.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState\n*L\n92#1:152,7\n82#1:159\n82#1:160,2\n84#1:162\n84#1:163,2\n86#1:165\n86#1:166,2\n*E\n"})
public final class AppearanceEditorState {
    private final boolean premium;
    private final boolean canChangePhoto;
    private final MutableState draft$delegate;
    private final MutableState cursor$delegate;
    private final MutableState picking$delegate;
    private int lastFrame;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public AppearanceEditorState(User user, boolean premium, boolean canChangePhoto) {
        void var1_2;
        int selected;
        int n;
        block2: {
            void var3_4;
            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
            this.premium = premium;
            this.canChangePhoto = var3_4;
            this.draft$delegate = SnapshotStateKt.mutableStateOf$default((Object)user.getAppearance().forMembership(this.premium), null, (int)2, null);
            this.cursor$delegate = SnapshotStateKt.mutableStateOf$default((Object)AppearanceCursor.Companion.frame(0), null, (int)2, null);
            this.picking$delegate = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
            Object $this$indexOfFirst$iv = this.layout(false).getFrames();
            int index$iv = 0;
            $this$indexOfFirst$iv = $this$indexOfFirst$iv.iterator();
            while ($this$indexOfFirst$iv.hasNext()) {
                Object object = $this$indexOfFirst$iv.next();
                if (((AppearanceControl)(object = (AppearanceControl)object)).getSelected()) {
                    n = index$iv;
                    break block2;
                }
                ++index$iv;
            }
            n = -1;
        }
        this.lastFrame = selected = RangesKt.coerceAtLeast((int)n, (int)0);
        this.setCursor(AppearanceCursor.Companion.frame((int)var1_2));
    }

    public final boolean getPremium() {
        return this.premium;
    }

    private boolean getCanChangePhoto() {
        return this.canChangePhoto;
    }

    public final ProfileAppearance getDraft() {
        State state2 = (State)this.draft$delegate;
        return (ProfileAppearance)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void setDraft(ProfileAppearance profileAppearance) {
        void var1_1;
        MutableState mutableState = this.draft$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public final AppearanceCursor getCursor() {
        State state2 = (State)this.cursor$delegate;
        return (AppearanceCursor)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void setCursor(AppearanceCursor appearanceCursor) {
        void var1_1;
        MutableState mutableState = this.cursor$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public final Integer getPicking() {
        State state2 = (State)this.picking$delegate;
        return (Integer)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void setPicking(Integer n) {
        void var1_1;
        MutableState mutableState = this.picking$delegate;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public final AppearanceLayout layout(boolean busy) {
        void var1_1;
        return AppearanceModel.INSTANCE.layout(this.getDraft(), this.premium, (boolean)var1_1, this.canChangePhoto);
    }

    /*
     * WARNING - void declaration
     */
    public final void focus(AppearanceZone zone, int row, int col) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        this.setCursor(new AppearanceCursor(zone, (int)var2_2, col));
        if (var1_1 == AppearanceZone.Frames) {
            void var3_3;
            this.lastFrame = var3_3;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void chooseColor(int index, String color) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)color, (String)"color");
        this.setDraft(AppearanceModel.withColor(this.getDraft(), (int)var1_1, (String)var2_2));
        this.setPicking(null);
    }

    public final void closePicker() {
        this.setPicking(null);
    }

    /*
     * WARNING - void declaration
     */
    public final void selectRemoteFrame(String id) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        AppearanceEditorState appearanceEditorState = this;
        appearanceEditorState.setDraft(ProfileAppearance.copy$default$42ed7c4f(appearanceEditorState.getDraft(), (String)var1_1, null, null, null, false, 30));
    }

    /*
     * WARNING - void declaration
     */
    private static AppearanceControl controlAt(AppearanceLayout layout, AppearanceCursor cursor) {
        Intrinsics.checkNotNullParameter((Object)layout, (String)"layout");
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        switch (WhenMappings.$EnumSwitchMapping$0[cursor.getZone().ordinal()]) {
            case 1: {
                return layout.getPhoto();
            }
            case 2: {
                return (AppearanceControl)CollectionsKt.getOrNull(layout.getFrames(), (int)cursor.getCol());
            }
            case 3: {
                List list = (List)CollectionsKt.getOrNull(layout.getControlRows(), (int)cursor.getRow());
                if (list != null) {
                    return (AppearanceControl)CollectionsKt.getOrNull((List)list, (int)cursor.getCol());
                }
                return null;
            }
            case 4: {
                void var1_1;
                AppearanceLayout appearanceLayout;
                return (AppearanceControl)CollectionsKt.getOrNull(appearanceLayout.getFooter(), (int)var1_1.getCol());
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public final void activate(boolean busy2, AppearanceCallbacks callbacks) {
        void var1_2;
        Intrinsics.checkNotNullParameter((Object)callbacks, (String)"callbacks");
        AppearanceCursor appearanceCursor = this.getCursor();
        AppearanceLayout busy2 = this.layout(busy2);
        Intrinsics.checkNotNullParameter((Object)busy2, (String)"layout");
        Intrinsics.checkNotNullParameter((Object)appearanceCursor, (String)"cursor");
        AppearanceControl appearanceControl = switch (WhenMappings.$EnumSwitchMapping$0[appearanceCursor.getZone().ordinal()]) {
            case 1 -> busy2.getPhoto();
            case 2 -> (AppearanceControl)CollectionsKt.getOrNull(busy2.getFrames(), (int)appearanceCursor.getCol());
            case 3 -> {
                List v1 = (List)CollectionsKt.getOrNull(busy2.getControlRows(), (int)appearanceCursor.getRow());
                if (v1 != null) {
                    yield (AppearanceControl)CollectionsKt.getOrNull((List)v1, (int)appearanceCursor.getCol());
                }
                yield null;
            }
            case 4 -> (AppearanceControl)CollectionsKt.getOrNull(busy2.getFooter(), (int)appearanceCursor.getCol());
            default -> throw new NoWhenBranchMatchedException();
        };
        if (appearanceControl == null) {
            return;
        }
        AppearanceControl control = appearanceControl;
        AppearanceOutcome outcome = AppearanceModel.apply(control, this.getDraft(), this.premium);
        if (outcome instanceof AppearanceOutcome.Draft) {
            this.setDraft(((AppearanceOutcome.Draft)outcome).getAppearance());
            return;
        }
        if (outcome instanceof AppearanceOutcome.PickColor) {
            this.setPicking(((AppearanceOutcome.PickColor)outcome).getIndex());
            return;
        }
        if (Intrinsics.areEqual((Object)outcome, (Object)AppearanceOutcome.ChangePhoto.INSTANCE)) {
            callbacks.getOnChangePhoto().invoke();
            return;
        }
        if (Intrinsics.areEqual((Object)outcome, (Object)AppearanceOutcome.Save.INSTANCE)) {
            callbacks.getOnSave().invoke((Object)this.getDraft().forMembership(this.premium));
            return;
        }
        if (Intrinsics.areEqual((Object)outcome, (Object)AppearanceOutcome.Cancel.INSTANCE)) {
            void var2_3;
            var2_3.getOnDismiss().invoke();
            return;
        }
        if (var1_2 != null) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /*
     * WARNING - void declaration
     */
    public final boolean handleKey-jhbQyNo(Object event, boolean busy, int columns, AppearanceCallbacks callbacks) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        Intrinsics.checkNotNullParameter((Object)callbacks, (String)"callbacks");
        if (this.getPicking() != null) {
            return false;
        }
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            AppearanceCursor moved = AppearanceNav.INSTANCE.next-HW1-e58(this.getCursor(), KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), this.layout(busy), 5, this.lastFrame);
            this.setCursor(moved);
            if (moved.getZone() == AppearanceZone.Frames) {
                void var1_1;
                this.lastFrame = var1_1.getCol();
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            this.activate(busy, callbacks);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) && var2_2 == false) {
            callbacks.getOnDismiss().invoke();
        }
        return true;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AppearanceZone.values().length];
            try {
                nArray[AppearanceZone.Photo.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceZone.Frames.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceZone.Controls.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceZone.Footer.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

