package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppearanceEditorState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0005J\u001e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u001cJ\u0016\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020(J\u000e\u00102\u001a\u00020(2\u0006\u00103\u001a\u000200J\u0018\u00104\u001a\u0004\u0018\u0001052\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0015J\u0016\u00106\u001a\u00020(2\u0006\u0010&\u001a\u00020\u00052\u0006\u00107\u001a\u000208J-\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u001c2\u0006\u00107\u001a\u000208¢\u0006\u0004\b=\u0010>R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00158F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b@\u0012\b\bA\u0012\u0004\b\u0003\u0010\u0000¨\u0006?"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "premium", "", "canChangePhoto", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;ZZ)V", "getPremium", "()Z", "getCanChangePhoto", "<set-?>", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "draft", "getDraft", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "setDraft", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "draft$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "cursor", "getCursor", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "setCursor", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;)V", "cursor$delegate", "", "picking", "getPicking", "()Ljava/lang/Integer;", "setPicking", "(Ljava/lang/Integer;)V", "picking$delegate", "lastFrame", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "busy", "focus", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;", "row", "col", "chooseColor", "index", "color", "", "closePicker", "selectRemoteFrame", "id", "controlAt", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "activate", "callbacks", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;", "handleKey", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "columns", "handleKey-jhbQyNo", "(Ljava/lang/Object;ZILcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;)Z", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAppearanceEditorState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceEditorState.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,151:1\n363#2,7:152\n85#3:159\n117#3,2:160\n85#3:162\n117#3,2:163\n85#3:165\n117#3,2:166\n*S KotlinDebug\n*F\n+ 1 AppearanceEditorState.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState\n*L\n92#1:152,7\n82#1:159\n82#1:160,2\n84#1:162\n84#1:163,2\n86#1:165\n86#1:166,2\n*E\n"})
public final class AppearanceEditorState {
    private final boolean premium;
    private final boolean canChangePhoto;

    /* JADX INFO: renamed from: draft$delegate, reason: from kotlin metadata */
    private final MutableState draft;

    /* JADX INFO: renamed from: cursor$delegate, reason: from kotlin metadata */
    private final MutableState cursor;

    /* JADX INFO: renamed from: picking$delegate, reason: from kotlin metadata */
    private final MutableState picking;
    private int lastFrame;

    @JvmField
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AppearanceEditorState.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppearanceZone.values().length];
            try {
                iArr[AppearanceZone.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppearanceZone.Frames.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppearanceZone.Controls.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppearanceZone.Footer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppearanceEditorState(User user, boolean premium, boolean canChangePhoto) {
        int i;
        Intrinsics.checkNotNullParameter(user, "user");
        this.premium = premium;
        this.canChangePhoto = canChangePhoto;
        this.draft = SnapshotStateKt.mutableStateOf$default(user.getAppearance().forMembership(this.premium), (SnapshotMutationPolicy) null, 2, (Object) null);
        AppearanceCursor.Companion companion = AppearanceCursor.INSTANCE;
        this.cursor = SnapshotStateKt.mutableStateOf$default(AppearanceCursor.Companion.frame(0), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.picking = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
        int index$iv = 0;
        Iterator<AppearanceControl> it = layout(false).getFrames().iterator();
        while (it.hasNext()) {
            if (it.next().getSelected()) {
                i = index$iv;
                int selected = RangesKt.coerceAtLeast(i, 0);
                this.lastFrame = selected;
                AppearanceCursor.Companion companion2 = AppearanceCursor.INSTANCE;
                setCursor(AppearanceCursor.Companion.frame(selected));
            }
            index$iv++;
        }
        i = -1;
        int selected2 = RangesKt.coerceAtLeast(i, 0);
        this.lastFrame = selected2;
        AppearanceCursor.Companion companion3 = AppearanceCursor.INSTANCE;
        setCursor(AppearanceCursor.Companion.frame(selected2));
    }

    public final boolean getPremium() {
        return this.premium;
    }

    private boolean getCanChangePhoto() {
        return this.canChangePhoto;
    }

    public final ProfileAppearance getDraft() {
        return (ProfileAppearance) this.draft.getValue();
    }

    private final void setDraft(ProfileAppearance profileAppearance) {
        MutableState $this$setValue$iv = this.draft;
        $this$setValue$iv.setValue(profileAppearance);
    }

    public final AppearanceCursor getCursor() {
        return (AppearanceCursor) this.cursor.getValue();
    }

    private final void setCursor(AppearanceCursor appearanceCursor) {
        MutableState $this$setValue$iv = this.cursor;
        $this$setValue$iv.setValue(appearanceCursor);
    }

    public final Integer getPicking() {
        return (Integer) this.picking.getValue();
    }

    private final void setPicking(Integer num) {
        MutableState $this$setValue$iv = this.picking;
        $this$setValue$iv.setValue(num);
    }

    public final AppearanceLayout layout(boolean busy) {
        return AppearanceModel.INSTANCE.layout(getDraft(), this.premium, busy, this.canChangePhoto);
    }

    public final void focus(AppearanceZone zone, int row, int col) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        setCursor(new AppearanceCursor(zone, row, col));
        if (zone == AppearanceZone.Frames) {
            this.lastFrame = col;
        }
    }

    public final void chooseColor(int index, String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        AppearanceModel appearanceModel = AppearanceModel.INSTANCE;
        setDraft(AppearanceModel.withColor(getDraft(), index, color));
        setPicking(null);
    }

    public final void closePicker() {
        setPicking(null);
    }

    public final void selectRemoteFrame(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        setDraft(ProfileAppearance.copy$default$42ed7c4f(getDraft(), id, null, null, null, false, 30));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static AppearanceControl controlAt(AppearanceLayout layout, AppearanceCursor cursor) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        switch (WhenMappings.$EnumSwitchMapping$0[cursor.getZone().ordinal()]) {
            case 1:
                return layout.getPhoto();
            case 2:
                return (AppearanceControl) CollectionsKt.getOrNull(layout.getFrames(), cursor.getCol());
            case 3:
                List list = (List) CollectionsKt.getOrNull(layout.getControlRows(), cursor.getRow());
                if (list != null) {
                    return (AppearanceControl) CollectionsKt.getOrNull(list, cursor.getCol());
                }
                return null;
            case 4:
                return (AppearanceControl) CollectionsKt.getOrNull(layout.getFooter(), cursor.getCol());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: handleKey-jhbQyNo, reason: not valid java name */
    public final boolean m1715handleKeyjhbQyNo(Object event, boolean busy, int columns, AppearanceCallbacks callbacks) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (getPicking() != null) {
            return false;
        }
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            AppearanceCursor moved = AppearanceNav.INSTANCE.m1729nextHW1e58(getCursor(), KeyEvent_desktopKt.getKey-ZmokQxo(event), layout(busy), 5, this.lastFrame);
            setCursor(moved);
            if (moved.getZone() == AppearanceZone.Frames) {
                this.lastFrame = moved.getCol();
                return true;
            }
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) || busy) {
                return true;
            }
            callbacks.getOnDismiss().invoke();
            return true;
        }
        activate(busy, callbacks);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void activate(boolean busy, AppearanceCallbacks callbacks) throws NoWhenBranchMatchedException {
        AppearanceControl photo;
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        AppearanceLayout appearanceLayoutLayout = layout(busy);
        AppearanceCursor cursor = getCursor();
        Intrinsics.checkNotNullParameter(appearanceLayoutLayout, "layout");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        switch (WhenMappings.$EnumSwitchMapping$0[cursor.getZone().ordinal()]) {
            case 1:
                photo = appearanceLayoutLayout.getPhoto();
                break;
            case 2:
                photo = (AppearanceControl) CollectionsKt.getOrNull(appearanceLayoutLayout.getFrames(), cursor.getCol());
                break;
            case 3:
                List list = (List) CollectionsKt.getOrNull(appearanceLayoutLayout.getControlRows(), cursor.getRow());
                photo = list == null ? null : (AppearanceControl) CollectionsKt.getOrNull(list, cursor.getCol());
                break;
            case 4:
                photo = (AppearanceControl) CollectionsKt.getOrNull(appearanceLayoutLayout.getFooter(), cursor.getCol());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (photo == null) {
            return;
        }
        AppearanceControl control = photo;
        AppearanceModel appearanceModel = AppearanceModel.INSTANCE;
        AppearanceOutcome outcome = AppearanceModel.apply(control, getDraft(), this.premium);
        if (outcome instanceof AppearanceOutcome.Draft) {
            setDraft(((AppearanceOutcome.Draft) outcome).getAppearance());
            return;
        }
        if (outcome instanceof AppearanceOutcome.PickColor) {
            setPicking(Integer.valueOf(((AppearanceOutcome.PickColor) outcome).getIndex()));
            return;
        }
        if (Intrinsics.areEqual(outcome, AppearanceOutcome.ChangePhoto.INSTANCE)) {
            callbacks.getOnChangePhoto().invoke();
            return;
        }
        if (Intrinsics.areEqual(outcome, AppearanceOutcome.Save.INSTANCE)) {
            callbacks.getOnSave().invoke(getDraft().forMembership(this.premium));
        } else if (Intrinsics.areEqual(outcome, AppearanceOutcome.Cancel.INSTANCE)) {
            callbacks.getOnDismiss().invoke();
        } else if (outcome != null) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
