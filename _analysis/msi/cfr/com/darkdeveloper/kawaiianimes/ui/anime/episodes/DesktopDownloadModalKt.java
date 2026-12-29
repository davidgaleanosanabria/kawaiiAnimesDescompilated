/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadChoice;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001ae\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\u001a=\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u0018\u001a=\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u001c\u001a\u001a\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\tH\u0000\"\u0010\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010#\u00a8\u0006$\u00b2\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002\u00b2\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002\u00b2\u0006\n\u0010'\u001a\u00020&X\u008a\u0084\u0002"}, d2={"DesktopDownloadModal", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "choices", "", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;", "onLanguage", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onConfirm", "Lkotlin/Function0;", "onDismiss", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ConfirmButton", "label", "", "enabled", "", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LanguageChip", "choice", "selected", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "summary", "count", "", "language", "STATUS_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "KawaiiAnimesKMP:composeApp", "background", "Landroidx/compose/ui/graphics/Color;", "ring"})
@SourceDebugExtension(value={"SMAP\nDesktopDownloadModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadModal.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopDownloadModalKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,144:1\n296#2,2:145\n2199#2:269\n2200#2:276\n142#3:147\n142#3:154\n142#3:155\n142#3:184\n142#3:189\n142#3:196\n142#3:197\n142#3:226\n142#3:235\n142#3:281\n142#3:310\n142#3:315\n1047#4,6:148\n1047#4,6:190\n1047#4,6:270\n99#5,6:156\n106#5:188\n99#5,6:198\n106#5:230\n99#5:236\n95#5,10:237\n106#5:280\n99#5,6:282\n106#5:314\n81#6,6:162\n88#6,6:177\n96#6:187\n81#6,6:204\n88#6,6:219\n96#6:229\n81#6,6:247\n88#6,6:262\n96#6:279\n81#6,6:288\n88#6,6:303\n96#6:313\n402#7,9:168\n411#7:183\n412#7,2:185\n402#7,9:210\n411#7:225\n412#7,2:227\n402#7,9:253\n411#7:268\n412#7,2:277\n402#7,9:294\n411#7:309\n412#7,2:311\n1#8:231\n85#9:232\n85#9:233\n85#9:234\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadModal.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopDownloadModalKt\n*L\n47#1:145,2\n58#1:269\n58#1:276\n94#1:147\n98#1:154\n99#1:155\n102#1:184\n125#1:189\n127#1:196\n128#1:197\n131#1:226\n57#1:235\n64#1:281\n69#1:310\n143#1:315\n97#1:148,6\n126#1:190,6\n59#1:270,6\n92#1:156,6\n92#1:188\n121#1:198,6\n121#1:230\n57#1:236\n57#1:237,10\n57#1:280\n62#1:282,6\n62#1:314\n92#1:162,6\n92#1:177,6\n92#1:187\n121#1:204,6\n121#1:219,6\n121#1:229\n57#1:247,6\n57#1:262,6\n57#1:279\n62#1:288,6\n62#1:303,6\n62#1:313\n92#1:168,9\n92#1:183\n92#1:185,2\n121#1:210,9\n121#1:225\n121#1:227,2\n57#1:253,9\n57#1:268\n57#1:277,2\n62#1:294,9\n62#1:309\n62#1:311,2\n87#1:232\n111#1:233\n116#1:234\n*E\n"})
public final class DesktopDownloadModalKt {
    private static final float STATUS_HEIGHT = Dp.constructor-impl((float)24.0f);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1007898090, startOffset=1802, endOffset=3770)
    public static final void DesktopDownloadModal(EpisodesViewModel.EpisodesUiState state2, List<DownloadChoice> choices, Function1<? super AnimeLanguage, Unit> onLanguage, Function0<Unit> onConfirm, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter(choices, (String)"choices");
        Intrinsics.checkNotNullParameter(onLanguage, (String)"onLanguage");
        Intrinsics.checkNotNullParameter(onConfirm, (String)"onConfirm");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(1007898090);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(choices) : $composer.changedInstance(choices)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onLanguage) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onConfirm) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            int count;
            Object v0;
            block21: {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1007898090, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopDownloadModal (DesktopDownloadModal.kt:45)");
                }
                Object object = choices;
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    Object element$iv = iterator.next();
                    object = (DownloadChoice)element$iv;
                    if (!(((DownloadChoice)object).getLanguage() == state2.getSelectedDownloadLanguage())) continue;
                    v0 = element$iv;
                    break block21;
                }
                v0 = null;
            }
            DownloadChoice selected = v0;
            int n = count = selected != null ? selected.getCount() : 0;
            boolean ready = state2.isCustomDownloadRange() && !((Collection)state2.getCustomDownloadEpisodes()).isEmpty() && state2.getCustomDownloadRangeError() == null;
            boolean canConfirm = count > 0 && ready && !state2.isQueueingDownloads();
            boolean bl = state2.getShowBulkDownload();
            DownloadChoice downloadChoice = selected;
            AnimeLanguage animeLanguage = downloadChoice != null ? downloadChoice.getLanguage() : null;
            int n2 = count;
            DesktopScreenModalKt.DesktopModal-PfoAEA0(bl, "Descargar", (String)(switch (n2) {
                case 0 -> "Elige qu\u00e9 cap\u00edtulos bajar";
                case 1 -> {
                    Object v7;
                    Object v6;
                    AnimeLanguage v5 = animeLanguage;
                    if (v5 != null) {
                        AnimeLanguage var8_14 = v5;
                        v6 = " en " + v5.getDisplayName();
                    } else {
                        v6 = v7 = null;
                    }
                    if (v6 == null) {
                        v7 = "";
                    }
                    yield "1 cap\u00edtulo" + (String)v7;
                }
                default -> {
                    String v11;
                    Object v10;
                    int v8 = n2;
                    AnimeLanguage v9 = animeLanguage;
                    if (v9 != null) {
                        Object var8_15 = v9;
                        int var11_17 = v8;
                        var8_15 = " en " + var8_15.getDisplayName();
                        v8 = var11_17;
                        v10 = var8_15;
                    } else {
                        v10 = v11 = null;
                    }
                    if (v10 == null) {
                        v11 = "";
                    }
                    yield v8 + " cap\u00edtulos" + v11;
                }
            }), onDismiss, null, 0.0f, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-2084837930, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopDownloadModalKt.DesktopDownloadModal$lambda$1(count, canConfirm, onConfirm, choices, state2, onLanguage, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x180030 | 0x1C00 & $dirty >> 3, 48);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            EpisodesViewModel.EpisodesUiState episodesUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopDownloadModalKt.DesktopDownloadModal$lambda$2(episodesUiState, (List)var1_1, (Function1)var2_2, (Function0)var3_3, onDismiss, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=413312072, startOffset=3792, endOffset=4912)
    private static final void ConfirmButton(String label, boolean enabled, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(413312072);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(enabled) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource mutableInteractionSource2;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)413312072, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.ConfirmButton (DesktopDownloadModal.kt:84)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(enabled ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"confirmBackground", null, (Composer)$composer, (int)432, (int)8);
            Modifier modifier = ClipKt.clip((Modifier)SizeKt.defaultMinSize-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)44.0f), (int)1, null), (Shape)((Shape)shape));
            State state2 = background$delegate;
            shape = state2;
            shape = state2;
            shape = BackgroundKt.background-bw27NRU$default((Modifier)modifier, (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource2 = value$iv;
            } else {
                mutableInteractionSource2 = value$iv;
            }
            value$iv = mutableInteractionSource = (MutableInteractionSource)mutableInteractionSource2;
            shape = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)shape, (MutableInteractionSource)value$iv, null, (boolean)enabled, null, null, onClick, (int)24, null), (float)Dp.constructor-impl((float)26.0f), (float)Dp.constructor-impl((float)12.0f));
            value$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            mutableInteractionSource = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            ImageVector imageVector = DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = enabled ? Color.Companion.getBlack-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)432, (int)0);
            TextKt.Text-Nvy7gAk((String)label, null, (long)(enabled ? Color.Companion.getBlack-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), null, (long)TextUnitKt.getSp((int)15), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186000 | 0xE & $dirty), (int)0, (int)262058);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopDownloadModalKt.ConfirmButton$lambda$3(string2, (boolean)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-766821282, startOffset=4934, endOffset=6289)
    private static final void LanguageChip(DownloadChoice choice, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-766821282);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)choice) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(selected) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            MeasurePolicy horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-766821282, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.LanguageChip (DesktopDownloadModal.kt:107)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
            AnimeLanguage language = choice.getLanguage();
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(selected ? Color.copy-wmQWz5c$default((long)language.getPrimaryColor-0d7_KjU(), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"languageBackground", null, (Composer)$composer, (int)432, (int)8);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(selected ? language.getPrimaryColor-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"languageRing", null, (Composer)$composer, (int)432, (int)8);
            State state2 = background$delegate;
            background$delegate = state2;
            background$delegate = state2;
            State state3 = ring$delegate;
            background$delegate = state3;
            background$delegate = state3;
            Object object2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)shape)), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)((Color)state3.getValue()).unbox-impl(), (Shape)((Shape)shape));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            it$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object2, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)9.0f));
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            value$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY(language, null, Dp.constructor-impl((float)22.0f), Dp.constructor-impl((float)15.0f), Dp.constructor-impl((float)3.0f), (Composer)$composer2, 28032, 2);
            TextKt.Text-Nvy7gAk((String)language.getShortName(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)13), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)String.valueOf(choice.getCount()), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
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
            DownloadChoice downloadChoice;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopDownloadModalKt.LanguageChip$lambda$4(downloadChoice, (boolean)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static String summary(int count22, AnimeLanguage language) {
        String string2;
        Object object;
        void var1_3;
        int count22;
        switch (count22) {
            case 0: {
                return "Elige qu\u00e9 cap\u00edtulos bajar";
            }
            case 1: {
                Object object2;
                Object object3;
                AnimeLanguage animeLanguage = language;
                if (animeLanguage != null) {
                    AnimeLanguage count22 = animeLanguage;
                    object3 = " en " + animeLanguage.getDisplayName();
                } else {
                    object3 = object2 = null;
                }
                if (object3 == null) {
                    object2 = "";
                }
                return "1 cap\u00edtulo" + (String)object2;
            }
        }
        int n = count22;
        void v4 = var1_3;
        if (v4 != null) {
            String string3;
            void it = v4;
            int n2 = n;
            string3 = " en " + ((AnimeLanguage)((Object)string3)).getDisplayName();
            n = n2;
            object = string3;
        } else {
            object = string2 = null;
        }
        if (object == null) {
            string2 = "";
        }
        return n + " cap\u00edtulos" + string2;
    }

    private static final long ConfirmButton$lambda$0(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long LanguageChip$lambda$0(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long LanguageChip$lambda$1(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopDownloadModal$lambda$1$0$0$0$0(Function1 $onLanguage, DownloadChoice $choice) {
        void var1_1;
        $onLanguage.invoke((Object)var1_1.getLanguage());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2084837930, startOffset=2516, endOffset=3768)
    private static final Unit DesktopDownloadModal$lambda$1(int $count, boolean $canConfirm, Function0 $onConfirm, List $choices2, EpisodesViewModel.EpisodesUiState $state, Function1 $onLanguage, ColumnScope $this$DesktopModal, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$DesktopModal, (String)"$this$DesktopModal");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            void var2_2;
            void var1_1;
            int n;
            Modifier $composer2;
            Arrangement.Horizontal measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2084837930, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopDownloadModal.<anonymous> (DesktopDownloadModal.kt:56)");
            }
            Arrangement.Horizontal $changed2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-1205100074);
            $choices2 = $choices2;
            for (Iterable<Object> $choices2 : $choices2) {
                Object object;
                Function0 function02;
                void $this$cache$iv;
                DownloadChoice choice;
                Object object2 = (DownloadChoice)((Object)$choices2);
                boolean bl = choice.getLanguage() == $state.getSelectedDownloadLanguage();
                $choices2 = $composer2;
                boolean invalid$iv = $composer2.changed((Object)$onLanguage) | $composer2.changed((Object)choice);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv = bl;
                    it$iv = object2;
                    $this$Layout_u24lambda_u240$iv$iv = () -> DesktopDownloadModalKt.DesktopDownloadModal$lambda$1$0$0$0$0($onLanguage, choice);
                    object2 = it$iv;
                    bl = invalid$iv;
                    Composer value$iv = $this$Layout_u24lambda_u240$iv$iv;
                    function02.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                function02 = (Function0)object;
                DesktopDownloadModalKt.LanguageChip((DownloadChoice)object2, bl, (Function0<Unit>)function02, (Composer)$composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv.endNode();
            $composer2 = SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)STATUS_HEIGHT);
            measurePolicy$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            $composer$iv$iv$iv = Alignment.Companion.getCenterVertically();
            $composer$iv = $composer;
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            $composer$iv$iv = $composer$iv;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            if ($state.isQueueingDownloads()) {
                $composer2.startReplaceGroup(-1547567492);
                Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
                float f = Dp.constructor-impl((float)2.0f);
                long l = Color.Companion.getWhite-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)modifier, (long)l, (float)f, (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)438, (int)56);
                TextKt.Text-Nvy7gAk((String)"Agregando a la cola\u2026", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else if ($count == 0) {
                $composer2.startReplaceGroup(-2128123136);
                TextKt.Text-Nvy7gAk((String)"Este idioma no tiene esos cap\u00edtulos", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else if ($state.getCustomDownloadRangeError() != null) {
                $composer2.startReplaceGroup(-2128118026);
                String string2 = $state.getCustomDownloadRangeError();
                if (string2 == null) {
                    string2 = "";
                }
                TextKt.Text-Nvy7gAk((String)string2, null, (long)ColorKt.Color((long)4294948685L), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1547048025);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            DesktopDownloadModalKt.ConfirmButton((String)($count > 0 ? "Descargar " + n : "Descargar"), (boolean)var1_1, (Function0<Unit>)var2_2, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopDownloadModal$lambda$2(EpisodesViewModel.EpisodesUiState $state, List $choices, Function1 $onLanguage, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopDownloadModalKt.DesktopDownloadModal($state, (List<DownloadChoice>)var1_1, (Function1<? super AnimeLanguage, Unit>)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ConfirmButton$lambda$3(String $label, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopDownloadModalKt.ConfirmButton($label, (boolean)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageChip$lambda$4(DownloadChoice $choice, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopDownloadModalKt.LanguageChip($choice, (boolean)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

