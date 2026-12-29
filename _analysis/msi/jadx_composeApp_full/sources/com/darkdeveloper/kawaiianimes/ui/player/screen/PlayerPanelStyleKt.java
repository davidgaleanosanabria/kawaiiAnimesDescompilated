package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlayerPanelStyle.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerPanelStyleKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u000bH\u0000\u001au\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0001b\u0002\b\u0018b\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0004\b\u001a\u0010\u001b\u001a<\u0010\u001f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\u0002\b\u0018H\u0001b\u0002\b\u0018b\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0004\b \u0010!\u001a=\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0001b\u0002\b\u0018b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010&\u001a1\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u0004H\u0001b\u0002\b\u0018b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0004\b,\u0010-\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\"\u0016\u0010\b\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006¨\u0006.²\u0006\n\u0010/\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"PanelShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "RowShape", "PlayerPanelMuted", "Landroidx/compose/ui/graphics/Color;", "getPlayerPanelMuted", "()J", "J", "PlayerPanelGold", "getPlayerPanelGold", "playerPanelStyle", "Landroidx/compose/ui/Modifier;", "PlayerPanelRow", "", "accent", "modifier", "selected", "", "enabled", "onClick", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "PlayerPanelRow-ZPw9REg", "(JLandroidx/compose/ui/Modifier;Ljava/lang/Boolean;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "PanelTile", "PanelTile-Iv8Zu3U", "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PanelRowText", "title", "", "detail", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PanelBadge", "label", "PanelBadge-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "hovered", "focused"})
@SourceDebugExtension({"SMAP\nPlayerPanelStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerPanelStyle.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerPanelStyleKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,108:1\n142#2:109\n142#2:116\n142#2:117\n142#2:118\n142#2:151\n142#2:152\n142#2:153\n142#2:189\n142#2:229\n142#2:230\n142#2:231\n1047#3,6:110\n99#4,6:119\n106#4:150\n81#5,6:125\n88#5,6:140\n96#5:149\n81#5,6:163\n88#5,6:178\n96#5:187\n81#5,6:203\n88#5,6:218\n96#5:227\n402#6,9:131\n411#6,3:146\n402#6,9:169\n411#6,3:184\n402#6,9:209\n411#6,3:224\n87#7:154\n85#7,8:155\n94#7:188\n85#8:190\n85#8:191\n70#9:192\n66#9,10:193\n77#9:228\n*S KotlinDebug\n*F\n+ 1 PlayerPanelStyle.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerPanelStyleKt\n*L\n43#1:109\n74#1:116\n75#1:117\n76#1:118\n85#1:151\n86#1:152\n96#1:153\n104#1:189\n105#1:229\n36#1:230\n37#1:231\n54#1:110,6\n72#1:119,6\n72#1:150\n72#1:125,6\n72#1:140,6\n72#1:149\n96#1:163,6\n96#1:178,6\n96#1:187\n90#1:203,6\n90#1:218,6\n90#1:227\n72#1:131,9\n72#1:146,3\n96#1:169,9\n96#1:184,3\n90#1:209,9\n90#1:224,3\n96#1:154\n96#1:155,8\n96#1:188\n55#1:190\n56#1:191\n90#1:192\n90#1:193,10\n90#1:228\n*E\n"})
public final class PlayerPanelStyleKt {
    private static final RoundedCornerShape PanelShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f));
    private static final RoundedCornerShape RowShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
    private static final long PlayerPanelMuted = ColorKt.Color(4290230213L);
    private static final long PlayerPanelGold = ColorKt.Color(4294954890L);

    private static final Unit PlayerPanelRow_ZPw9REg$lambda$3(long $accent, Modifier $modifier, Boolean $selected, boolean $enabled, Function0 $onClick, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m1514PlayerPanelRowZPw9REg($accent, $modifier, $selected, $enabled, $onClick, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PanelTile_Iv8Zu3U$lambda$1(long $accent, Function2 $content, int $$changed, Composer $composer, int $force) {
        m1515PanelTileIv8Zu3U($accent, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PanelRowText$lambda$1(String $title, String $detail, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        PanelRowText($title, $detail, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PanelBadge_RPmYEkk$lambda$1(String $label, long $accent, int $$changed, Composer $composer, int $force) {
        m1516PanelBadgeRPmYEkk($label, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    public static final long getPlayerPanelMuted() {
        return PlayerPanelMuted;
    }

    public static final long getPlayerPanelGold() {
        return PlayerPanelGold;
    }

    public static final Modifier playerPanelStyle(Modifier $this$playerPanelStyle) {
        Intrinsics.checkNotNullParameter($this$playerPanelStyle, "<this>");
        return BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip($this$playerPanelStyle, PanelShape), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280427054L)), Color.box-impl(ColorKt.Color(4279374361L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), PanelShape);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0348  */
    /* JADX WARN: Code duplicated, block: B:103:0x035c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0368  */
    /* JADX WARN: Code duplicated, block: B:108:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:111:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:114:0x0411 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:55:0x011a  */
    /* JADX WARN: Code duplicated, block: B:56:0x011e  */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0153  */
    /* JADX WARN: Code duplicated, block: B:73:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203  */
    /* JADX WARN: Code duplicated, block: B:87:0x020e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0218  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:92:0x022c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0231  */
    /* JADX WARN: Code duplicated, block: B:96:0x0242  */
    /* JADX WARN: Code duplicated, block: B:97:0x0262  */
    @FunctionKeyMeta(key = 2073221098, startOffset = 2009, endOffset = 3492)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: PlayerPanelRow-ZPw9REg, reason: not valid java name */
    public static final void m1514PlayerPanelRowZPw9REg(long accent, Modifier modifier, Boolean selected, boolean enabled, Function0<Unit> function0, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        InteractionSource interactionSource;
        State hovered$delegate;
        State focused$delegate;
        long j;
        long j2;
        float f;
        Modifier modifier2;
        Function0 factory$iv$iv$iv;
        int i8;
        int i9;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(2073221098);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(accent) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(selected)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if ((i & 8) != 0) {
                    if (($changed & 3072) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(enabled)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                    }
                    if (($changed & 24576) == 0) {
                        int i10 = $dirty;
                        if ($composer2.changedInstance(function0)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        $dirty = i10 | i9;
                    }
                    if (($changed & 196608) == 0) {
                        int i11 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        $dirty = i11 | i8;
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 2) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 4) != 0) {
                            selected = null;
                        }
                        if ((i & 8) != 0) {
                            enabled = true;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                        focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                        if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                            j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else if (!PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate) || PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.055f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        long background = j;
                        if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                            j2 = Color.Companion.getWhite-0d7_KjU();
                            f = 0.8f;
                        } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                            j2 = accent;
                            f = 0.8f;
                        } else {
                            j2 = Color.Companion.getWhite-0d7_KjU();
                            if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                                f = 0.25f;
                            } else {
                                f = 0.09f;
                            }
                        }
                        long border = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        if (selected == null) {
                            modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
                        } else {
                            modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
                        }
                        Modifier action = modifier2;
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border), RowShape).then(action), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        int $changed$iv = 432 | (7168 & ($dirty >> 6));
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv >> 6))));
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier3 = modifier;
                        Boolean bool = selected;
                        boolean z2 = enabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 3072;
                $dirty = i6 | i7;
                if (($changed & 24576) == 0) {
                    int i12 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    $dirty = i12 | i9;
                }
                if (($changed & 196608) == 0) {
                    int i13 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    $dirty = i13 | i8;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        selected = null;
                    }
                    if ((i & 8) != 0) {
                        enabled = true;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                    focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                    if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                        j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    long background2 = j;
                    if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                        j2 = Color.Companion.getWhite-0d7_KjU();
                        f = 0.8f;
                    } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                        j2 = accent;
                        f = 0.8f;
                    } else {
                        j2 = Color.Companion.getWhite-0d7_KjU();
                        if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                            f = 0.25f;
                        } else {
                            f = 0.09f;
                        }
                    }
                    long border2 = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    if (selected == null) {
                        modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
                    } else {
                        modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
                    }
                    Modifier action2 = modifier2;
                    Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background2, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border2), RowShape).then(action2), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    int $changed$iv2 = 432 | (7168 & ($dirty >> 6));
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv2 >> 6))));
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    Boolean bool2 = selected;
                    boolean z3 = enabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i14 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    $dirty = i14 | i9;
                }
                if (($changed & 196608) == 0) {
                    int i15 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    $dirty = i15 | i8;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        selected = null;
                    }
                    if ((i & 8) != 0) {
                        enabled = true;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                    focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                    if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                        j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    long background3 = j;
                    if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                        j2 = Color.Companion.getWhite-0d7_KjU();
                        f = 0.8f;
                    } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                        j2 = accent;
                        f = 0.8f;
                    } else {
                        j2 = Color.Companion.getWhite-0d7_KjU();
                        if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                            f = 0.25f;
                        } else {
                            f = 0.09f;
                        }
                    }
                    long border3 = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    if (selected == null) {
                        modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
                    } else {
                        modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
                    }
                    Modifier action3 = modifier2;
                    Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background3, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border3), RowShape).then(action3), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    int $changed$iv3 = 432 | (7168 & ($dirty >> 6));
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv3 >> 6))));
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier5 = modifier;
                    Boolean bool3 = selected;
                    boolean z4 = enabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 3072;
            $dirty = i6 | i7;
            if (($changed & 24576) == 0) {
                int i16 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                $dirty = i16 | i9;
            }
            if (($changed & 196608) == 0) {
                int i17 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                $dirty = i17 | i8;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    selected = null;
                }
                if ((i & 8) != 0) {
                    enabled = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv4 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv4);
                    obj = value$iv4;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                    j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                long background4 = j;
                if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                    f = 0.8f;
                } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                    j2 = accent;
                    f = 0.8f;
                } else {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                    if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                        f = 0.25f;
                    } else {
                        f = 0.09f;
                    }
                }
                long border4 = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                if (selected == null) {
                    modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
                } else {
                    modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
                }
                Modifier action4 = modifier2;
                Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background4, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border4), RowShape).then(action4), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                int $changed$iv4 = 432 | (7168 & ($dirty >> 6));
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv4 >> 6))));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier;
                Boolean bool4 = selected;
                boolean z5 = enabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(selected)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i18 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    $dirty = i18 | i9;
                }
                if (($changed & 196608) == 0) {
                    int i19 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    $dirty = i19 | i8;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        selected = null;
                    }
                    if ((i & 8) != 0) {
                        enabled = true;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                    focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                    if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                        j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    long background5 = j;
                    if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                        j2 = Color.Companion.getWhite-0d7_KjU();
                        f = 0.8f;
                    } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                        j2 = accent;
                        f = 0.8f;
                    } else {
                        j2 = Color.Companion.getWhite-0d7_KjU();
                        if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                            f = 0.25f;
                        } else {
                            f = 0.09f;
                        }
                    }
                    long border5 = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    if (selected == null) {
                        modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
                    } else {
                        modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
                    }
                    Modifier action5 = modifier2;
                    Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background5, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border5), RowShape).then(action5), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                    int $changed$iv5 = 432 | (7168 & ($dirty >> 6));
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, (14 & ($changed$iv5 >> 3)) | (112 & ($changed$iv5 >> 3)));
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv5 >> 6))));
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier7 = modifier;
                    Boolean bool5 = selected;
                    boolean z6 = enabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 3072;
            $dirty = i6 | i7;
            if (($changed & 24576) == 0) {
                int i110 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                $dirty = i110 | i9;
            }
            if (($changed & 196608) == 0) {
                int i111 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                $dirty = i111 | i8;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    selected = null;
                }
                if ((i & 8) != 0) {
                    enabled = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv6 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                    j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                long background6 = j;
                if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                    f = 0.8f;
                } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                    j2 = accent;
                    f = 0.8f;
                } else {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                    if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                        f = 0.25f;
                    } else {
                        f = 0.09f;
                    }
                }
                long border6 = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                if (selected == null) {
                    modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
                } else {
                    modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
                }
                Modifier action6 = modifier2;
                Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background6, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border6), RowShape).then(action6), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                int $changed$iv6 = 432 | (7168 & ($dirty >> 6));
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, (14 & ($changed$iv6 >> 3)) | (112 & ($changed$iv6 >> 3)));
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv6 >> 6))));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                Boolean bool6 = selected;
                boolean z7 = enabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i6 = $dirty;
                if ($composer2.changed(enabled)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
            }
            if (($changed & 24576) == 0) {
                int i112 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                $dirty = i112 | i9;
            }
            if (($changed & 196608) == 0) {
                int i113 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                $dirty = i113 | i8;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    selected = null;
                }
                if ((i & 8) != 0) {
                    enabled = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv7 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                    j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                long background7 = j;
                if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                    f = 0.8f;
                } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                    j2 = accent;
                    f = 0.8f;
                } else {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                    if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                        f = 0.25f;
                    } else {
                        f = 0.09f;
                    }
                }
                long border7 = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                if (selected == null) {
                    modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
                } else {
                    modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
                }
                Modifier action7 = modifier2;
                Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background7, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border7), RowShape).then(action7), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                int $changed$iv7 = 432 | (7168 & ($dirty >> 6));
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, (14 & ($changed$iv7 >> 3)) | (112 & ($changed$iv7 >> 3)));
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv7 >> 6))));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier;
                Boolean bool7 = selected;
                boolean z8 = enabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i6 = $dirty;
        i7 = 3072;
        $dirty = i6 | i7;
        if (($changed & 24576) == 0) {
            int i114 = $dirty;
            if ($composer2.changedInstance(function0)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            $dirty = i114 | i9;
        }
        if (($changed & 196608) == 0) {
            int i115 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            $dirty = i115 | i8;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 4) != 0) {
                selected = null;
            }
            if ((i & 8) != 0) {
                enabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2073221098, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv8 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv8);
                obj = value$iv8;
            } else {
                obj = it$iv;
            }
            interactionSource = (MutableInteractionSource) obj;
            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
            focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
            if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            long background8 = j;
            if (PlayerPanelRow_ZPw9REg$lambda$2(focused$delegate)) {
                j2 = Color.Companion.getWhite-0d7_KjU();
                f = 0.8f;
            } else if (Intrinsics.areEqual(selected, Boolean.TRUE)) {
                j2 = accent;
                f = 0.8f;
            } else {
                j2 = Color.Companion.getWhite-0d7_KjU();
                if (PlayerPanelRow_ZPw9REg$lambda$1(hovered$delegate)) {
                    f = 0.25f;
                } else {
                    f = 0.09f;
                }
            }
            long border8 = Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            if (selected == null) {
                modifier2 = ClickableKt.clickable-O2vRcR0$default(Modifier.Companion, interactionSource, (Indication) null, enabled, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), function0, 8, (Object) null);
            } else {
                modifier2 = SelectableKt.selectable-O2vRcR0$default(Modifier.Companion, selected.booleanValue(), interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), function0, 8, (Object) null);
            }
            Modifier action8 = modifier2;
            Modifier modifier$iv8 = PaddingKt.padding-VpY3zN4(BorderKt.border(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RowShape), background8, (Shape) null, 2, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), border8), RowShape).then(action8), Dp.constructor-impl(15.0f), Dp.constructor-impl(11.0f));
            Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
            int $changed$iv8 = 432 | (7168 & ($dirty >> 6));
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, (14 & ($changed$iv8 >> 3)) | (112 & ($changed$iv8 >> 3)));
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv8 >> 6))));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier10 = modifier;
            Boolean bool8 = selected;
            boolean z9 = enabled;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return PlayerPanelRow_ZPw9REg$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final boolean PlayerPanelRow_ZPw9REg$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean PlayerPanelRow_ZPw9REg$lambda$2(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    @FunctionKeyMeta(key = -257783231, startOffset = 3515, endOffset = 3834)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: PanelTile-Iv8Zu3U, reason: not valid java name */
    public static final void m1515PanelTileIv8Zu3U(long accent, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-257783231);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(accent) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-257783231, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelTile (PlayerPanelStyle.kt:82)");
            }
            SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(39.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(11.0f)), Color.copy-wmQWz5c$default(accent, 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(941041500, true, (v1, v2) -> {
                return PanelTile_Iv8Zu3U$lambda$0(r9, v1, v2);
            }, $composer2, 54), $composer2, 12585990, 112);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return PanelTile_Iv8Zu3U$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 941041500, startOffset = 3762, endOffset = 3832)
    @Composable
    private static final Unit PanelTile_Iv8Zu3U$lambda$0(Function2 $content, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(941041500, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelTile.<anonymous> (PlayerPanelStyle.kt:89)");
            }
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            $content.invoke($composer, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0154  */
    /* JADX WARN: Code duplicated, block: B:49:0x0168  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:53:0x021d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0272  */
    /* JADX WARN: Code duplicated, block: B:58:0x0292  */
    /* JADX WARN: Code duplicated, block: B:61:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x02b5 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1578282447, startOffset = 3857, endOffset = 4300)
    @Composable
    public static final void PanelRowText(String title, String detail, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer2 = $composer.startRestartGroup(-1578282447);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(detail) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if (($dirty & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        detail = null;
                    }
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1578282447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelRowText (PlayerPanelStyle.kt:94)");
                    }
                    Modifier modifier$iv = modifier;
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
                    int $changed$iv = 48 | (14 & ($dirty >> 6));
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 24960, 241578);
                    if (detail != null) {
                        $composer2.startReplaceGroup(882125363);
                        TextKt.Text-Nvy7gAk(detail, (Modifier) null, PlayerPanelMuted, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 24960, 241642);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(882225307);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str = detail;
                    Modifier modifier2 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return PanelRowText$lambda$1(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    detail = null;
                }
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1578282447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelRowText (PlayerPanelStyle.kt:94)");
                }
                Modifier modifier$iv2 = modifier;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
                int $changed$iv2 = 48 | (14 & ($dirty >> 6));
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 24960, 241578);
                if (detail != null) {
                    $composer2.startReplaceGroup(882125363);
                    TextKt.Text-Nvy7gAk(detail, (Modifier) null, PlayerPanelMuted, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 24960, 241642);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(882225307);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str2 = detail;
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return PanelRowText$lambda$1(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(modifier)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    detail = null;
                }
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1578282447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelRowText (PlayerPanelStyle.kt:94)");
                }
                Modifier modifier$iv3 = modifier;
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
                int $changed$iv3 = 48 | (14 & ($dirty >> 6));
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 24960, 241578);
                if (detail != null) {
                    $composer2.startReplaceGroup(882125363);
                    TextKt.Text-Nvy7gAk(detail, (Modifier) null, PlayerPanelMuted, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 24960, 241642);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(882225307);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str3 = detail;
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return PanelRowText$lambda$1(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                detail = null;
            }
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578282447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelRowText (PlayerPanelStyle.kt:94)");
            }
            Modifier modifier$iv4 = modifier;
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            int $changed$iv4 = 48 | (14 & ($dirty >> 6));
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 24960, 241578);
            if (detail != null) {
                $composer2.startReplaceGroup(882125363);
                TextKt.Text-Nvy7gAk(detail, (Modifier) null, PlayerPanelMuted, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 24960, 241642);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(882225307);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            String str4 = detail;
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return PanelRowText$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 175041702, startOffset = 4323, endOffset = 4611)
    @Composable
    /* JADX INFO: renamed from: PanelBadge-RPmYEkk, reason: not valid java name */
    public static final void m1516PanelBadgeRPmYEkk(String label, long accent, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(label, "label");
        Composer $composer2 = $composer.startRestartGroup(175041702);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(accent) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(175041702, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelBadge (PlayerPanelStyle.kt:102)");
            }
            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)), Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1058399679, true, (v1, v2) -> {
                return PanelBadge_RPmYEkk$lambda$0(r9, v1, v2);
            }, $composer2, 54), $composer2, 12585984, 113);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return PanelBadge_RPmYEkk$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1058399679, startOffset = 4480, endOffset = 4609)
    @Composable
    private static final Unit PanelBadge_RPmYEkk$lambda$0(String $label, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1058399679, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PanelBadge.<anonymous> (PlayerPanelStyle.kt:104)");
            }
            TextKt.Text-Nvy7gAk($label, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8.0f), Dp.constructor-impl(4.0f)), 0L, (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597488, 0, 262060);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
