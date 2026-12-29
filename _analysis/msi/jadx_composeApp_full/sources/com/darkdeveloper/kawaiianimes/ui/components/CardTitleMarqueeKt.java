package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.MarqueeSpacing;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens_desktopKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: CardTitleMarquee.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/CardTitleMarqueeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0007H\u0001b\u0002\b\t¢\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"MarqueeDelayMillis", "", "cardTitleMarquee", "Landroidx/compose/ui/Modifier;", "active", "", "rememberCardTitleModifiers", "Lcom/darkdeveloper/kawaiianimes/ui/components/CardTitleModifiers;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/components/CardTitleModifiers;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "hovered", "focused", "visible"})
@SourceDebugExtension({"SMAP\nCardTitleMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardTitleMarquee.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardTitleMarqueeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,61:1\n1047#2,6:62\n1047#2,6:68\n1047#2,6:74\n1047#2,6:81\n1047#2,6:87\n1047#2,6:93\n1047#2,6:99\n75#3:80\n85#4:105\n85#4:106\n117#4,2:107\n85#4:109\n117#4,2:110\n85#4:112\n117#4,2:113\n57#5:115\n62#5:118\n55#6:116\n60#6:119\n85#7:117\n90#7:120\n*S KotlinDebug\n*F\n+ 1 CardTitleMarquee.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardTitleMarqueeKt\n*L\n32#1:62,6\n34#1:68,6\n36#1:74,6\n41#1:81,6\n44#1:87,6\n53#1:93,6\n55#1:99,6\n37#1:80\n33#1:105\n34#1:106\n34#1:107,2\n41#1:109\n41#1:110,2\n53#1:112\n53#1:113,2\n47#1:115\n48#1:118\n47#1:116\n48#1:119\n47#1:117\n48#1:120\n*E\n"})
public final class CardTitleMarqueeKt {
    private static final int MarqueeDelayMillis = 700;

    /* JADX INFO: compiled from: CardTitleMarquee.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/CardTitleMarqueeKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptivePlatform.values().length];
            try {
                iArr[AdaptivePlatform.DESKTOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptivePlatform.MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptivePlatform.TELEVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static Modifier cardTitleMarquee(Modifier $this$cardTitleMarquee, boolean active) {
        Intrinsics.checkNotNullParameter($this$cardTitleMarquee, "<this>");
        return active ? BasicMarqueeKt.basicMarquee-1Mj1MLw$default($this$cardTitleMarquee, 1, 0, 0, MarqueeDelayMillis, (MarqueeSpacing) null, 0.0f, 54, (Object) null) : $this$cardTitleMarquee;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @FunctionKeyMeta(key = -1525350201, startOffset = 1244, endOffset = 2721)
    @Composable
    public static final CardTitleModifiers rememberCardTitleModifiers(Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        CardTitleModifiers cardTitleModifiers;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        boolean z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1525350201, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.rememberCardTitleModifiers (CardTitleMarquee.kt:28)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[Dimens_desktopKt.currentAdaptivePlatform($composer, 0).ordinal()]) {
            case 1:
                $composer.startReplaceGroup(-953696455);
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer.updateRememberedValue(value$iv);
                    obj5 = value$iv;
                } else {
                    obj5 = it$iv;
                }
                InteractionSource interactionSource = (MutableInteractionSource) obj5;
                State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer, 6);
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer.updateRememberedValue(value$iv2);
                    obj6 = value$iv2;
                } else {
                    obj6 = it$iv2;
                }
                State state = (MutableState) obj6;
                Modifier modifier = Modifier.Companion;
                Object objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (v1) -> {
                        return rememberCardTitleModifiers$lambda$5$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer.updateRememberedValue(value$iv3);
                    obj7 = value$iv3;
                } else {
                    obj7 = objRememberedValue;
                }
                Modifier modifierHoverable$default = HoverableKt.hoverable$default(FocusChangedModifierKt.onFocusChanged(modifier, (Function1) obj7), interactionSource, false, 2, (Object) null);
                Modifier modifier2 = Modifier.Companion;
                if (((Boolean) state.getValue()).booleanValue() || ((Boolean) hovered$delegate.getValue()).booleanValue()) {
                    $composer.startReplaceGroup(-953333642);
                    $composer.endReplaceGroup();
                    z = true;
                } else {
                    $composer.startReplaceGroup(-1277677490);
                    CompositionLocal this_$iv = CardFocusKt.getLocalCardFocused();
                    boolean zBooleanValue = ((Boolean) $composer.consume(this_$iv)).booleanValue();
                    $composer.endReplaceGroup();
                    z = zBooleanValue;
                }
                CardTitleModifiers cardTitleModifiers2 = new CardTitleModifiers(modifierHoverable$default, cardTitleMarquee(modifier2, z));
                $composer.endReplaceGroup();
                cardTitleModifiers = cardTitleModifiers2;
                break;
            case 2:
                $composer.startReplaceGroup(-953211150);
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer.updateRememberedValue(value$iv4);
                    obj3 = value$iv4;
                } else {
                    obj3 = it$iv3;
                }
                State state2 = (MutableState) obj3;
                Modifier modifier3 = Modifier.Companion;
                Modifier modifier4 = Modifier.Companion;
                Object objRememberedValue2 = $composer.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = (v1) -> {
                        return rememberCardTitleModifiers$lambda$9$0(r0, v1);
                    };
                    modifier3 = modifier3;
                    modifier4 = modifier4;
                    $composer.updateRememberedValue(value$iv5);
                    obj4 = value$iv5;
                } else {
                    obj4 = objRememberedValue2;
                }
                CardTitleModifiers cardTitleModifiers3 = new CardTitleModifiers(modifier3, cardTitleMarquee(OnGloballyPositionedModifierKt.onGloballyPositioned(modifier4, (Function1) obj4), ((Boolean) state2.getValue()).booleanValue()));
                $composer.endReplaceGroup();
                cardTitleModifiers = cardTitleModifiers3;
                break;
            case 3:
                $composer.startReplaceGroup(-952632194);
                Object it$iv4 = $composer.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    obj = it$iv4;
                }
                State state3 = (MutableState) obj;
                Modifier modifier5 = Modifier.Companion;
                Object objRememberedValue3 = $composer.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = (v1) -> {
                        return rememberCardTitleModifiers$lambda$13$0(r0, v1);
                    };
                    modifier5 = modifier5;
                    $composer.updateRememberedValue(value$iv7);
                    obj2 = value$iv7;
                } else {
                    obj2 = objRememberedValue3;
                }
                CardTitleModifiers cardTitleModifiers4 = new CardTitleModifiers(FocusChangedModifierKt.onFocusChanged(modifier5, (Function1) obj2), cardTitleMarquee(Modifier.Companion, ((Boolean) state3.getValue()).booleanValue()));
                $composer.endReplaceGroup();
                cardTitleModifiers = cardTitleModifiers4;
                break;
            default:
                $composer.startReplaceGroup(-1277691704);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        return cardTitleModifiers;
    }

    private static final void rememberCardTitleModifiers$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final void rememberCardTitleModifiers$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0055  */
    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit rememberCardTitleModifiers$lambda$9$0(MutableState mutableState, LayoutCoordinates coordinates) {
        boolean z;
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Rect bounds = LayoutCoordinatesKt.boundsInWindow(coordinates, true);
        if (bounds.isEmpty()) {
            z = false;
        } else {
            int iRoundToInt = MathKt.roundToInt(bounds.getRight() - bounds.getLeft());
            coordinates.getSize-YbymL2g();
            if (iRoundToInt >= ((int) (mutableState >> 32))) {
                int iRoundToInt2 = MathKt.roundToInt(bounds.getBottom() - bounds.getTop());
                coordinates.getSize-YbymL2g();
                if (iRoundToInt2 >= ((int) mutableState)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        mutableState.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    private static final void rememberCardTitleModifiers$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit rememberCardTitleModifiers$lambda$5$0(MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $focused$delegate.setValue(Boolean.valueOf(it.getHasFocus()));
        return Unit.INSTANCE;
    }

    private static final Unit rememberCardTitleModifiers$lambda$13$0(MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $focused$delegate.setValue(Boolean.valueOf(it.getHasFocus()));
        return Unit.INSTANCE;
    }
}
