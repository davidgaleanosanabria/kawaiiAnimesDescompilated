package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.ExpandMoreKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchFilterRow.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchFilterRowKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a]\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001aY\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u001b¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002"}, d2 = {"SearchFilterRow", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "focusedIndex", "", "onOpen", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "onClear", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FilterChipControl", "label", "", "value", "active", "", "focused", "clear", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "background", "scale", ""})
@SourceDebugExtension({"SMAP\nSearchFilterRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFilterRow.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,115:1\n142#2:116\n142#2:117\n142#2:165\n142#2:172\n142#2:173\n142#2:202\n142#2:203\n99#3,6:118\n106#3:158\n99#3,6:174\n106#3:207\n81#4,6:124\n88#4,6:139\n96#4:157\n81#4,6:180\n88#4,6:195\n96#4:206\n402#5,9:130\n411#5:145\n412#5,2:155\n402#5,9:186\n411#5:201\n412#5,2:204\n2208#6,2:146\n2210#6:154\n1047#7,6:148\n1047#7,6:159\n1047#7,6:166\n85#8:208\n85#8:209\n85#8:210\n*S KotlinDebug\n*F\n+ 1 SearchFilterRow.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterRowKt\n*L\n45#1:116\n46#1:117\n101#1:165\n103#1:172\n104#1:173\n107#1:202\n111#1:203\n44#1:118,6\n44#1:158\n93#1:174,6\n93#1:207\n44#1:124,6\n44#1:139,6\n44#1:157\n93#1:180,6\n93#1:195,6\n93#1:206\n44#1:130,9\n44#1:145\n44#1:155,2\n93#1:186,9\n93#1:201\n93#1:204,2\n49#1:146,2\n49#1:154\n55#1:148,6\n95#1:159,6\n102#1:166,6\n82#1:208\n83#1:209\n92#1:210\n*E\n"})
public final class SearchFilterRowKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit SearchFilterRow$lambda$1(FilterOptions $filters, Integer $focusedIndex, Function1 $onOpen, Function0 $onClear, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        SearchFilterRow($filters, $focusedIndex, $onOpen, $onClear, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit FilterChipControl$lambda$6(String $label, String $value, boolean $active, boolean $focused, boolean $clear, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force) {
        FilterChipControl($label, $value, $active, $focused, $clear, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterRow$lambda$0$0$0$0(Function1 $onOpen, FilterKind $kind) {
        $onOpen.invoke($kind);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x044b  */
    /* JADX WARN: Code duplicated, block: B:102:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:106:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:109:0x050e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0526 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x0110  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:66:0x016d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x020a  */
    /* JADX WARN: Code duplicated, block: B:82:0x026b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0283  */
    /* JADX WARN: Code duplicated, block: B:86:0x030f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0323  */
    /* JADX WARN: Code duplicated, block: B:90:0x032f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0392  */
    /* JADX WARN: Code duplicated, block: B:94:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x0432  */
    /* JADX WARN: Code duplicated, block: B:99:0x0442  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1013542613, startOffset = 2741, endOffset = 4736)
    @Composable
    private static final void FilterChipControl(String label, String value, boolean active, boolean focused, boolean clear, Function0<Unit> function0, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long accent;
        long j;
        long j2;
        float f;
        State scale$delegate;
        Modifier modifier;
        boolean invalid$iv;
        Object obj;
        Modifier modifier2;
        Object it$iv;
        Object obj2;
        Function0 factory$iv$iv$iv;
        long j3;
        int i4;
        Composer $composer2 = $composer.startRestartGroup(-1013542613);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(active) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(clear) ? 16384 : 8192;
            }
            if (($changed & 196608) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    clear = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1013542613, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.FilterChipControl (SearchFilterRow.kt:78)");
                }
                Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                accent = ColorKt.Color(4286352639L);
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "filterRing", (Function1) null, $composer2, 432, 8);
                if (active) {
                    j2 = Color.copy-wmQWz5c$default(accent, 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (focused) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "filterBackground", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    f = 1.05f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "filterScale", (Function1) null, $composer2, 3072, 20);
                modifier = Modifier.Companion;
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return FilterChipControl$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv2;
                }
                modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), shapeRoundedCornerShape), FilterChipControl$lambda$1(background$delegate), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), FilterChipControl$lambda$0(ring$delegate), shapeRoundedCornerShape);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(10.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (clear) {
                    $composer2.startReplaceGroup(-974932321);
                    IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-974851597);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 27648, 237482);
                if (value != null) {
                    $composer2.startReplaceGroup(-974378413);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-974673440);
                    if (active) {
                        j3 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    TextKt.Text-Nvy7gAk(value, (Modifier) null, j3, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 3)), 27648, 237482);
                    IconKt.Icon-ww6aTOc(ExpandMoreKt.getExpandMore(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z2 = clear;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return FilterChipControl$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($changed & 196608) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function0)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                clear = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1013542613, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.FilterChipControl (SearchFilterRow.kt:78)");
            }
            Shape shapeRoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
            accent = ColorKt.Color(4286352639L);
            if (focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.Companion.getTransparent-0d7_KjU();
            }
            State ring$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "filterRing", (Function1) null, $composer2, 432, 8);
            if (active) {
                j2 = Color.copy-wmQWz5c$default(accent, 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (focused) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "filterBackground", (Function1) null, $composer2, 432, 8);
            if (focused) {
                f = 1.05f;
            } else {
                f = 1.0f;
            }
            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "filterScale", (Function1) null, $composer2, 3072, 20);
            modifier = Modifier.Companion;
            invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv3 = (v1) -> {
                    return FilterChipControl$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                Object value$iv4 = (v1) -> {
                    return FilterChipControl$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), shapeRoundedCornerShape2), FilterChipControl$lambda$1(background$delegate2), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), FilterChipControl$lambda$0(ring$delegate2), shapeRoundedCornerShape2);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv;
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(10.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (clear) {
                $composer2.startReplaceGroup(-974932321);
                IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-974851597);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 27648, 237482);
            if (value != null) {
                $composer2.startReplaceGroup(-974378413);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-974673440);
                if (active) {
                    j3 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                TextKt.Text-Nvy7gAk(value, (Modifier) null, j3, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 3)), 27648, 237482);
                IconKt.Icon-ww6aTOc(ExpandMoreKt.getExpandMore(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504, 0);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z3 = clear;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return FilterChipControl$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final long FilterChipControl$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long FilterChipControl$lambda$1(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final float FilterChipControl$lambda$2(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit FilterChipControl$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(FilterChipControl$lambda$2($scale$delegate));
        $this$graphicsLayer.setScaleY(FilterChipControl$lambda$2($scale$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:105:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:108:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:111:0x03ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x024b  */
    /* JADX WARN: Code duplicated, block: B:67:0x025f  */
    /* JADX WARN: Code duplicated, block: B:70:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x02db  */
    /* JADX WARN: Code duplicated, block: B:88:0x0308  */
    /* JADX WARN: Code duplicated, block: B:93:0x035a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0386  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 488589785, startOffset = 1616, endOffset = 2719)
    @Composable
    public static final void SearchFilterRow(FilterOptions filters, Integer focusedIndex, Function1<? super FilterKind, Unit> function1, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        int index$iv;
        boolean z2;
        int index;
        FilterKind kind;
        String label;
        String strSummary;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(function1, "onOpen");
        Intrinsics.checkNotNullParameter(function0, "onClear");
        Composer $composer2 = $composer.startRestartGroup(488589785);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(filters) : $composer2.changedInstance(filters) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focusedIndex) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(488589785, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchFilterRow (SearchFilterRow.kt:42)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(36.0f), Dp.constructor-impl(14.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(-972248406);
                Iterable $this$forEachIndexed$iv = FilterKind.getEntries();
                index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    index = index$iv;
                    index$iv++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    kind = (FilterKind) item$iv;
                    label = kind.getLabel();
                    strSummary = SearchFilters.INSTANCE.summary(kind, filters);
                    SearchFilters searchFilters = SearchFilters.INSTANCE;
                    Intrinsics.checkNotNullParameter(kind, "kind");
                    Intrinsics.checkNotNullParameter(filters, "filters");
                    if (SearchFilters.selectedIds(kind, filters).isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (focusedIndex == null && focusedIndex.intValue() == index) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = false;
                    if (($dirty & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv = z6 | $composer2.changed(kind.ordinal());
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = () -> {
                            return SearchFilterRow$lambda$0$0$0$0(r0, r1);
                        };
                        label = label;
                        strSummary = strSummary;
                        z3 = z3;
                        z4 = z4;
                        z5 = false;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    FilterChipControl(label, strSummary, z3, z4, z5, (Function0) obj, $composer2, 0, 16);
                }
                $composer2.endReplaceGroup();
                SearchFilters searchFilters2 = SearchFilters.INSTANCE;
                if (SearchFilters.anyActive(filters)) {
                    $composer2.startReplaceGroup(-74546352);
                    int size = FilterKind.getEntries().size();
                    if (focusedIndex == null && focusedIndex.intValue() == size) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    FilterChipControl("Limpiar", null, false, z2, true, function0, $composer2, 25014 | (458752 & ($dirty << 6)), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-74272467);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return SearchFilterRow$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(488589785, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchFilterRow (SearchFilterRow.kt:42)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(36.0f), Dp.constructor-impl(14.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-972248406);
            Iterable $this$forEachIndexed$iv2 = FilterKind.getEntries();
            index$iv = 0;
            while (r0.hasNext()) {
                index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                kind = (FilterKind) item$iv;
                label = kind.getLabel();
                strSummary = SearchFilters.INSTANCE.summary(kind, filters);
                SearchFilters searchFilters3 = SearchFilters.INSTANCE;
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(filters, "filters");
                if (SearchFilters.selectedIds(kind, filters).isEmpty()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (focusedIndex == null) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                z5 = false;
                if (($dirty & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv = z6 | $composer2.changed(kind.ordinal());
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv2 = () -> {
                        return SearchFilterRow$lambda$0$0$0$0(r0, r1);
                    };
                    label = label;
                    strSummary = strSummary;
                    z3 = z3;
                    z4 = z4;
                    z5 = false;
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    Object value$iv3 = () -> {
                        return SearchFilterRow$lambda$0$0$0$0(r0, r1);
                    };
                    label = label;
                    strSummary = strSummary;
                    z3 = z3;
                    z4 = z4;
                    z5 = false;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                }
                FilterChipControl(label, strSummary, z3, z4, z5, (Function0) obj, $composer2, 0, 16);
            }
            $composer2.endReplaceGroup();
            SearchFilters searchFilters4 = SearchFilters.INSTANCE;
            if (SearchFilters.anyActive(filters)) {
                $composer2.startReplaceGroup(-74546352);
                int size2 = FilterKind.getEntries().size();
                if (focusedIndex == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                FilterChipControl("Limpiar", null, false, z2, true, function0, $composer2, 25014 | (458752 & ($dirty << 6)), 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-74272467);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return SearchFilterRow$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }
}
