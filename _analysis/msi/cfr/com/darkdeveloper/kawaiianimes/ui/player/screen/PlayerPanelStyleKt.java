/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.BorderStroke
 *  androidx.compose.foundation.BorderStrokeKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.FocusInteractionKt
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.selection.SelectableKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.Role
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u000bH\u0000\u001au\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u0016\u00a2\u0006\u0002\b\u0018\u00a2\u0006\u0002\b\u0019H\u0001b\u0002\b\u0018b\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u00a2\u0006\u0004\b\u001a\u0010\u001b\u001a<\u0010\u001f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\r0\u0014\u00a2\u0006\u0002\b\u0018H\u0001b\u0002\b\u0018b\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u00a2\u0006\u0004\b \u0010!\u001a=\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0001b\u0002\b\u0018b\f\b'\u0012\b\b(\u0012\u0004\b\b()\u00a2\u0006\u0002\u0010&\u001a1\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u0004H\u0001b\u0002\b\u0018b\f\b'\u0012\b\b(\u0012\u0004\b\b()\u00a2\u0006\u0004\b,\u0010-\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\u00020\u0004X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\"\u0016\u0010\b\u001a\u00020\u0004X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\u00a8\u0006.\u00b2\u0006\n\u0010/\u001a\u00020\u0011X\u008a\u0084\u0002\u00b2\u0006\n\u00100\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2={"PanelShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "RowShape", "PlayerPanelMuted", "Landroidx/compose/ui/graphics/Color;", "getPlayerPanelMuted", "()J", "J", "PlayerPanelGold", "getPlayerPanelGold", "playerPanelStyle", "Landroidx/compose/ui/Modifier;", "PlayerPanelRow", "", "accent", "modifier", "selected", "", "enabled", "onClick", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "PlayerPanelRow-ZPw9REg", "(JLandroidx/compose/ui/Modifier;Ljava/lang/Boolean;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "PanelTile", "PanelTile-Iv8Zu3U", "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PanelRowText", "title", "", "detail", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PanelBadge", "label", "PanelBadge-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "hovered", "focused"})
@SourceDebugExtension(value={"SMAP\nPlayerPanelStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerPanelStyle.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerPanelStyleKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,108:1\n142#2:109\n142#2:116\n142#2:117\n142#2:118\n142#2:151\n142#2:152\n142#2:153\n142#2:189\n142#2:229\n142#2:230\n142#2:231\n1047#3,6:110\n99#4,6:119\n106#4:150\n81#5,6:125\n88#5,6:140\n96#5:149\n81#5,6:163\n88#5,6:178\n96#5:187\n81#5,6:203\n88#5,6:218\n96#5:227\n402#6,9:131\n411#6,3:146\n402#6,9:169\n411#6,3:184\n402#6,9:209\n411#6,3:224\n87#7:154\n85#7,8:155\n94#7:188\n85#8:190\n85#8:191\n70#9:192\n66#9,10:193\n77#9:228\n*S KotlinDebug\n*F\n+ 1 PlayerPanelStyle.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerPanelStyleKt\n*L\n43#1:109\n74#1:116\n75#1:117\n76#1:118\n85#1:151\n86#1:152\n96#1:153\n104#1:189\n105#1:229\n36#1:230\n37#1:231\n54#1:110,6\n72#1:119,6\n72#1:150\n72#1:125,6\n72#1:140,6\n72#1:149\n96#1:163,6\n96#1:178,6\n96#1:187\n90#1:203,6\n90#1:218,6\n90#1:227\n72#1:131,9\n72#1:146,3\n96#1:169,9\n96#1:184,3\n90#1:209,9\n90#1:224,3\n96#1:154\n96#1:155,8\n96#1:188\n55#1:190\n56#1:191\n90#1:192\n90#1:193,10\n90#1:228\n*E\n"})
public final class PlayerPanelStyleKt {
    private static final RoundedCornerShape PanelShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)24.0f));
    private static final RoundedCornerShape RowShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));
    private static final long PlayerPanelMuted = ColorKt.Color((long)4290230213L);
    private static final long PlayerPanelGold = ColorKt.Color((long)4294954890L);

    public static final long getPlayerPanelMuted() {
        return PlayerPanelMuted;
    }

    public static final long getPlayerPanelGold() {
        return PlayerPanelGold;
    }

    public static final Modifier playerPanelStyle(Modifier $this$playerPanelStyle) {
        Object[] objectArray;
        Intrinsics.checkNotNullParameter((Object)$this$playerPanelStyle, (String)"<this>");
        Modifier modifier = ClipKt.clip((Modifier)objectArray, (Shape)((Shape)PanelShape));
        Object[] objectArray2 = new Color[2];
        objectArray = objectArray2;
        objectArray2[0] = Color.box-impl((long)ColorKt.Color((long)0xFF22222EL));
        objectArray[1] = Color.box-impl((long)ColorKt.Color((long)4279374361L));
        return BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)modifier, (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)PanelShape));
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=2073221098, startOffset=2009, endOffset=3492)
    public static final void PlayerPanelRow-ZPw9REg(long accent, Modifier modifier, Boolean selected, boolean enabled, Function0<Unit> onClick, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        int $dirty;
        block40: {
            int n2;
            int n3;
            block39: {
                block38: {
                    block37: {
                        int n4;
                        int n5;
                        block36: {
                            block35: {
                                block34: {
                                    int n6;
                                    int n7;
                                    block33: {
                                        block32: {
                                            Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                                            Intrinsics.checkNotNullParameter(content, (String)"content");
                                            $composer = $composer.startRestartGroup(2073221098);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed(accent) ? 4 : 2;
                                            }
                                            if ((n & 2) == 0) break block32;
                                            n7 = $dirty;
                                            n6 = 48;
                                            break block33;
                                        }
                                        if (($changed & 0x30) != 0) break block34;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 32 : 16;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 4) == 0) break block35;
                                n5 = $dirty;
                                n4 = 384;
                                break block36;
                            }
                            if (($changed & 0x180) != 0) break block37;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)selected) ? 256 : 128;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 8) == 0) break block38;
                    n3 = $dirty;
                    n2 = 3072;
                    break block39;
                }
                if (($changed & 0xC00) != 0) break block40;
                n3 = $dirty;
                n2 = $composer.changed(enabled) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            float f;
            long l;
            long background22;
            MutableInteractionSource mutableInteractionSource;
            Object object;
            Composer $this$cache$iv;
            Object it$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 4) != 0) {
                selected = null;
            }
            if ((n & 8) != 0) {
                enabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2073221098, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelRow (PlayerPanelStyle.kt:52)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            MutableInteractionSource interaction = mutableInteractionSource = (MutableInteractionSource)object;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)mutableInteractionSource), (Composer)$composer, (int)6);
            State focused$delegate = FocusInteractionKt.collectIsFocusedAsState((InteractionSource)((InteractionSource)interaction), (Composer)$composer, (int)6);
            long l2 = Intrinsics.areEqual((Object)selected, (Object)Boolean.TRUE) ? Color.copy-wmQWz5c$default((long)accent, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (background22 = PlayerPanelStyleKt.PlayerPanelRow_ZPw9REg$lambda$1((State<Boolean>)hovered$delegate) || PlayerPanelStyleKt.PlayerPanelRow_ZPw9REg$lambda$2((State<Boolean>)focused$delegate) ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.055f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            if (PlayerPanelStyleKt.PlayerPanelRow_ZPw9REg$lambda$2((State<Boolean>)focused$delegate)) {
                l = Color.Companion.getWhite-0d7_KjU();
                f = 0.8f;
            } else if (Intrinsics.areEqual((Object)selected, (Object)Boolean.TRUE)) {
                l = accent;
                f = 0.8f;
            } else {
                l = Color.Companion.getWhite-0d7_KjU();
                f = PlayerPanelStyleKt.PlayerPanelRow_ZPw9REg$lambda$1((State<Boolean>)hovered$delegate) ? 0.25f : 0.09f;
            }
            long border22 = Color.copy-wmQWz5c$default((long)l, (float)f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier action = selected == null ? ClickableKt.clickable-O2vRcR0$default((Modifier)((Modifier)Modifier.Companion), (MutableInteractionSource)interaction, null, (boolean)enabled, null, (Role)Role.box-impl((int)Role.Companion.getButton-o7Vup1c()), onClick, (int)8, null) : SelectableKt.selectable-O2vRcR0$default((Modifier)((Modifier)Modifier.Companion), (boolean)selected, (MutableInteractionSource)interaction, null, (boolean)false, (Role)Role.box-impl((int)Role.Companion.getRadioButton-o7Vup1c()), onClick, (int)8, null);
            action = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Shape)((Shape)RowShape)), (long)background22, null, (int)2, null), (BorderStroke)BorderStrokeKt.BorderStroke-cXLIe8U((float)Dp.constructor-impl((float)1.0f), (long)border22), (Shape)((Shape)RowShape)).then(action), (float)Dp.constructor-impl((float)15.0f), (float)Dp.constructor-impl((float)11.0f));
            hovered$delegate = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            focused$delegate = Alignment.Companion.getCenterVertically();
            Composer background22 = $composer;
            int $changed$iv = 0x1B0 | 0x1C00 & $dirty >> 6;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 border22 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            content.invoke((Object)RowScopeInstance.INSTANCE, (Object)$composer$iv2, (Object)(6 | 0x70 & $changed$iv >> 6));
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var2_1;
            long l;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerPanelStyleKt.PlayerPanelRow_ZPw9REg$lambda$3(l, (Modifier)var2_1, (Boolean)var3_2, enabled, onClick, content, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-257783231, startOffset=3515, endOffset=3834)
    public static final void PanelTile-Iv8Zu3U(long accent, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
        void var3_2;
        Intrinsics.checkNotNullParameter(content, (String)"content");
        $composer = $composer.startRestartGroup(-257783231);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(accent) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(content) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-257783231, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PanelTile (PlayerPanelStyle.kt:82)");
            }
            SurfaceKt.Surface-T9BRK9s((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)39.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)11.0f))), (long)Color.copy-wmQWz5c$default((long)accent, (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)Color.Companion.getWhite-0d7_KjU(), (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)941041500, (boolean)true, (arg_0, arg_1) -> PlayerPanelStyleKt.PanelTile_Iv8Zu3U$lambda$0(content, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC00C06, (int)112);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_1;
            long l;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerPanelStyleKt.PanelTile_Iv8Zu3U$lambda$1(l, (Function2)var2_1, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1578282447, startOffset=3857, endOffset=4300)
    public static final void PanelRowText(String title, String detail, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block26: {
            int n2;
            int n3;
            block25: {
                block24: {
                    block23: {
                        int n4;
                        int n5;
                        block22: {
                            block21: {
                                Intrinsics.checkNotNullParameter((Object)title, (String)"title");
                                $composer = $composer.startRestartGroup(-1578282447);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed((Object)title) ? 4 : 2;
                                }
                                if ((n & 2) == 0) break block21;
                                n5 = $dirty;
                                n4 = 48;
                                break block22;
                            }
                            if (($changed & 0x30) != 0) break block23;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)detail) ? 32 : 16;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 4) == 0) break block24;
                    n3 = $dirty;
                    n2 = 384;
                    break block25;
                }
                if (($changed & 0x180) != 0) break block26;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalArrangement$iv;
            if ((n & 2) != 0) {
                detail = null;
            }
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1578282447, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PanelRowText (PlayerPanelStyle.kt:94)");
            }
            Modifier modifier2 = modifier;
            Object object = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            Composer composer = $composer;
            int $changed$iv = 0x30 | 0xE & $dirty >> 6;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)16);
            object = FontWeight.Companion.getSemiBold();
            int n6 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)title, null, (long)l, null, (long)l2, null, (FontWeight)object, null, (long)0L, null, null, (long)0L, (int)n6, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)24960, (int)241578);
            if (detail != null) {
                $composer2.startReplaceGroup(882125363);
                object = detail;
                long l3 = PlayerPanelMuted;
                long l4 = TextUnitKt.getSp((int)12);
                n6 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                TextKt.Text-Nvy7gAk((String)object, null, (long)l3, null, (long)l4, null, null, null, (long)0L, null, null, (long)0L, (int)n6, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & $dirty >> 3), (int)24960, (int)241642);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(882225307);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerPanelStyleKt.PanelRowText$lambda$1(string2, (String)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=175041702, startOffset=4323, endOffset=4611)
    public static final void PanelBadge-RPmYEkk(String label, long accent, Composer $composer, int $changed) {
        void var3_2;
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        $composer = $composer.startRestartGroup(175041702);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(accent) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)175041702, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PanelBadge (PlayerPanelStyle.kt:102)");
            }
            SurfaceKt.Surface-T9BRK9s(null, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f))), (long)Color.copy-wmQWz5c$default((long)accent, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)Color.Companion.getWhite-0d7_KjU(), (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1058399679, (boolean)true, (arg_0, arg_1) -> PlayerPanelStyleKt.PanelBadge_RPmYEkk$lambda$0(label, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC00C00, (int)113);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerPanelStyleKt.PanelBadge_RPmYEkk$lambda$1(string2, (long)var1_1, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean PlayerPanelRow_ZPw9REg$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final boolean PlayerPanelRow_ZPw9REg$lambda$2(State<Boolean> $focused$delegate) {
        State<Boolean> state2 = $focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerPanelRow_ZPw9REg$lambda$3(long $accent, Modifier $modifier, Boolean $selected, boolean $enabled, Function0 $onClick, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_2;
        void var2_1;
        PlayerPanelStyleKt.PlayerPanelRow-ZPw9REg($accent, (Modifier)var2_1, (Boolean)var3_2, $enabled, (Function0<Unit>)$onClick, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=941041500, startOffset=3762, endOffset=3832)
    private static final Unit PanelTile_Iv8Zu3U$lambda$0(Function2 $content, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var3_4;
            Function2 function2;
            void var2_3;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)941041500, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PanelTile.<anonymous> (PlayerPanelStyle.kt:89)");
            }
            Alignment $changed2 = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var2_3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            function2.invoke((Object)var1_1, (Object)0);
            var3_4.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PanelTile_Iv8Zu3U$lambda$1(long $accent, Function2 $content, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var2_1;
        PlayerPanelStyleKt.PanelTile-Iv8Zu3U($accent, (Function2<? super Composer, ? super Integer, Unit>)var2_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PanelRowText$lambda$1(String $title, String $detail, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerPanelStyleKt.PanelRowText($title, (String)var1_1, (Modifier)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1058399679, startOffset=4480, endOffset=4609)
    private static final Unit PanelBadge_RPmYEkk$lambda$0(String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1058399679, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PanelBadge.<anonymous> (PlayerPanelStyle.kt:104)");
            }
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)4.0f)), (long)0L, null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597488, (int)0, (int)262060);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PanelBadge_RPmYEkk$lambda$1(String $label, long $accent, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        PlayerPanelStyleKt.PanelBadge-RPmYEkk($label, (long)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_2 | 1)));
        return Unit.INSTANCE;
    }
}

