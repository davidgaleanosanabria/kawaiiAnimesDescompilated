package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopDownloadModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopDownloadModalKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001ae\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001a=\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0018\u001a=\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u001c\u001a\u001a\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\tH\u0000\"\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#¨\u0006$²\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020&X\u008a\u0084\u0002"}, d2 = {"DesktopDownloadModal", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "choices", "", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;", "onLanguage", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onConfirm", "Lkotlin/Function0;", "onDismiss", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ConfirmButton", "label", "", "enabled", "", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LanguageChip", "choice", "selected", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "summary", "count", "", "language", "STATUS_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "KawaiiAnimesKMP:composeApp", "background", "Landroidx/compose/ui/graphics/Color;", "ring"})
@SourceDebugExtension({"SMAP\nDesktopDownloadModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadModal.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopDownloadModalKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,144:1\n296#2,2:145\n2199#2:269\n2200#2:276\n142#3:147\n142#3:154\n142#3:155\n142#3:184\n142#3:189\n142#3:196\n142#3:197\n142#3:226\n142#3:235\n142#3:281\n142#3:310\n142#3:315\n1047#4,6:148\n1047#4,6:190\n1047#4,6:270\n99#5,6:156\n106#5:188\n99#5,6:198\n106#5:230\n99#5:236\n95#5,10:237\n106#5:280\n99#5,6:282\n106#5:314\n81#6,6:162\n88#6,6:177\n96#6:187\n81#6,6:204\n88#6,6:219\n96#6:229\n81#6,6:247\n88#6,6:262\n96#6:279\n81#6,6:288\n88#6,6:303\n96#6:313\n402#7,9:168\n411#7:183\n412#7,2:185\n402#7,9:210\n411#7:225\n412#7,2:227\n402#7,9:253\n411#7:268\n412#7,2:277\n402#7,9:294\n411#7:309\n412#7,2:311\n1#8:231\n85#9:232\n85#9:233\n85#9:234\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadModal.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopDownloadModalKt\n*L\n47#1:145,2\n58#1:269\n58#1:276\n94#1:147\n98#1:154\n99#1:155\n102#1:184\n125#1:189\n127#1:196\n128#1:197\n131#1:226\n57#1:235\n64#1:281\n69#1:310\n143#1:315\n97#1:148,6\n126#1:190,6\n59#1:270,6\n92#1:156,6\n92#1:188\n121#1:198,6\n121#1:230\n57#1:236\n57#1:237,10\n57#1:280\n62#1:282,6\n62#1:314\n92#1:162,6\n92#1:177,6\n92#1:187\n121#1:204,6\n121#1:219,6\n121#1:229\n57#1:247,6\n57#1:262,6\n57#1:279\n62#1:288,6\n62#1:303,6\n62#1:313\n92#1:168,9\n92#1:183\n92#1:185,2\n121#1:210,9\n121#1:225\n121#1:227,2\n57#1:253,9\n57#1:268\n57#1:277,2\n62#1:294,9\n62#1:309\n62#1:311,2\n87#1:232\n111#1:233\n116#1:234\n*E\n"})
public final class DesktopDownloadModalKt {
    private static final float STATUS_HEIGHT = Dp.constructor-impl(24.0f);

    private static final Unit DesktopDownloadModal$lambda$2(EpisodesViewModel.EpisodesUiState $state, List $choices, Function1 $onLanguage, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        DesktopDownloadModal($state, $choices, $onLanguage, $onConfirm, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ConfirmButton$lambda$3(String $label, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        ConfirmButton($label, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit LanguageChip$lambda$4(DownloadChoice $choice, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        LanguageChip($choice, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2084837930, startOffset = 2516, endOffset = 3768)
    @Composable
    private static final Unit DesktopDownloadModal$lambda$1(int $count, boolean $canConfirm, Function0 $onConfirm, List $choices, EpisodesViewModel.EpisodesUiState $state, Function1 $onLanguage, ColumnScope $this$DesktopModal, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Intrinsics.checkNotNullParameter($this$DesktopModal, "$this$DesktopModal");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2084837930, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopDownloadModal.<anonymous> (DesktopDownloadModal.kt:56)");
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 6);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            $composer.startReplaceGroup(-1205100074);
            Iterator it = $choices.iterator();
            while (it.hasNext()) {
                DownloadChoice choice = (DownloadChoice) it.next();
                boolean z = choice.getLanguage() == $state.getSelectedDownloadLanguage();
                boolean invalid$iv = $composer.changed($onLanguage) | $composer.changed(choice);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return DesktopDownloadModal$lambda$1$0$0$0$0(r0, r1);
                    };
                    choice = choice;
                    z = z;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                LanguageChip(choice, z, (Function0) obj, $composer, 0);
            }
            $composer.endReplaceGroup();
            $composer.endNode();
            Modifier modifier$iv2 = SizeKt.height-3ABfNKs(Modifier.Companion, STATUS_HEIGHT);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (!$state.isQueueingDownloads()) {
                if ($count != 0) {
                    if ($state.getCustomDownloadRangeError() == null) {
                        $composer.startReplaceGroup(-1547048025);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-2128118026);
                        String customDownloadRangeError = $state.getCustomDownloadRangeError();
                        if (customDownloadRangeError == null) {
                            customDownloadRangeError = "";
                        }
                        TextKt.Text-Nvy7gAk(customDownloadRangeError, (Modifier) null, ColorKt.Color(4294948685L), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
                        $composer.endReplaceGroup();
                    }
                } else {
                    $composer.startReplaceGroup(-2128123136);
                    TextKt.Text-Nvy7gAk("Este idioma no tiene esos capítulos", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24966, 0, 262122);
                    $composer.endReplaceGroup();
                }
            } else {
                $composer.startReplaceGroup(-1547567492);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                TextKt.Text-Nvy7gAk("Agregando a la cola…", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24966, 0, 262122);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            ConfirmButton($count > 0 ? "Descargar " + $count : "Descargar", $canConfirm, $onConfirm, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadModal$lambda$1$0$0$0$0(Function1 $onLanguage, DownloadChoice $choice) {
        $onLanguage.invoke($choice.getLanguage());
        return Unit.INSTANCE;
    }

    private static String summary(int count, AnimeLanguage language) {
        String str;
        switch (count) {
            case 0:
                return "Elige qué capítulos bajar";
            case 1:
                String str2 = language != null ? " en " + language.getDisplayName() : null;
                if (str2 == null) {
                    str2 = "";
                }
                return "1 capítulo" + str2;
            default:
                int i = count;
                if (language != null) {
                    i = i;
                    str = " en " + language.getDisplayName();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                return i + " capítulos" + str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01a3  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1007898090, startOffset = 1802, endOffset = 3770)
    @Composable
    public static final void DesktopDownloadModal(EpisodesViewModel.EpisodesUiState state, List<DownloadChoice> list, Function1<? super AnimeLanguage, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Composer $composer, int $changed) {
        Object obj;
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(list, "choices");
        Intrinsics.checkNotNullParameter(function1, "onLanguage");
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        Intrinsics.checkNotNullParameter(function2, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1007898090);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1007898090, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopDownloadModal (DesktopDownloadModal.kt:45)");
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object element$iv = it.next();
                if (((DownloadChoice) element$iv).getLanguage() == state.getSelectedDownloadLanguage()) {
                    obj = element$iv;
                    break;
                }
            }
            DownloadChoice selected = (DownloadChoice) obj;
            int count = selected != null ? selected.getCount() : 0;
            if (state.isCustomDownloadRange()) {
                if ((!state.getCustomDownloadEpisodes().isEmpty()) && state.getCustomDownloadRangeError() == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            boolean ready = z;
            boolean canConfirm = count > 0 && ready && !state.isQueueingDownloads();
            boolean showBulkDownload = state.getShowBulkDownload();
            AnimeLanguage language = selected != null ? selected.getLanguage() : null;
            switch (count) {
                case 0:
                    str2 = "Elige qué capítulos bajar";
                    break;
                case 1:
                    String str3 = language != null ? " en " + language.getDisplayName() : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    str2 = "1 capítulo" + str3;
                    break;
                default:
                    int i = count;
                    if (language != null) {
                        i = i;
                        str = " en " + language.getDisplayName();
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    str2 = i + " capítulos" + str;
                    break;
            }
            DesktopScreenModalKt.m970DesktopModalPfoAEA0(showBulkDownload, "Descargar", str2, function2, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2084837930, true, (v6, v7, v8) -> {
                return DesktopDownloadModal$lambda$1(r8, r9, r10, r11, r12, r13, v6, v7, v8);
            }, $composer2, 54), $composer2, 1572912 | (7168 & ($dirty >> 3)), 48);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return DesktopDownloadModal$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 413312072, startOffset = 3792, endOffset = 4912)
    @Composable
    private static final void ConfirmButton(String label, boolean enabled, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(413312072);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(413312072, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.ConfirmButton (DesktopDownloadModal.kt:84)");
            }
            Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(enabled ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "confirmBackground", (Function1) null, $composer2, 432, 8);
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.defaultMinSize-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(44.0f), 1, (Object) null), shapeRoundedCornerShape), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null), Dp.constructor-impl(26.0f), Dp.constructor-impl(12.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), enabled ? Color.Companion.getBlack-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
            TextKt.Text-Nvy7gAk(label, (Modifier) null, enabled ? Color.Companion.getBlack-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ConfirmButton$lambda$3(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -766821282, startOffset = 4934, endOffset = 6289)
    @Composable
    private static final void LanguageChip(DownloadChoice choice, boolean selected, Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-766821282);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(choice) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-766821282, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.LanguageChip (DesktopDownloadModal.kt:107)");
            }
            Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            AnimeLanguage language = choice.getLanguage();
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(selected ? Color.copy-wmQWz5c$default(language.m548getPrimaryColor0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "languageBackground", (Function1) null, $composer2, 432, 8);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(selected ? language.m548getPrimaryColor0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "languageRing", (Function1) null, $composer2, 432, 8);
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, shapeRoundedCornerShape), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ((Color) ring$delegate.getValue()).unbox-impl(), shapeRoundedCornerShape);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(9.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY(language, null, Dp.constructor-impl(22.0f), Dp.constructor-impl(15.0f), Dp.constructor-impl(3.0f), $composer2, 28032, 2);
            TextKt.Text-Nvy7gAk(language.getShortName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            TextKt.Text-Nvy7gAk(String.valueOf(choice.getCount()), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return LanguageChip$lambda$4(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
