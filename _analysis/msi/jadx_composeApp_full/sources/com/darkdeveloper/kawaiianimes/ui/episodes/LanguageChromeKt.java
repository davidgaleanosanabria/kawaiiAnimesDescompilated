package com.darkdeveloper.kawaiianimes.ui.episodes;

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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardKt;
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeftKt;
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt;
import androidx.compose.material.icons.rounded.FileDownloadKt;
import androidx.compose.material.icons.rounded.KeyboardArrowUpKt;
import androidx.compose.material.icons.rounded.VideoLibraryKt;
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
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: LanguageChrome.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageChromeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\f\u001a]\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0003H\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\u001a\u001aA\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\u001f\u001aY\u0010 \u001a\u00020\u00012\b\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010$2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010%\u001a5\u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150(2\u0006\u0010\u0014\u001a\u00020\u0015H\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010)¨\u0006*²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002"}, d2 = {"TopBar", "", "isPremium", "", "focusedItem", "", "onBack", "Lkotlin/Function0;", "onNavigateToAnime", "onNavigateToDownloads", "modifier", "Landroidx/compose/ui/Modifier;", "(ZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GlassPill", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "onClick", "iconAtEnd", "hint", "focused", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "ShortcutBar", "canDownload", "hasPrevious", "hasNext", "(ZZZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "EpisodeNeighbours", "previous", "next", "onNavigate", "Lkotlin/Function1;", "(Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Hint", "keys", "", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "fill", "scale", ""})
@SourceDebugExtension({"SMAP\nLanguageChrome.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageChrome.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageChromeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,190:1\n142#2:191\n142#2:224\n142#2:272\n142#2:279\n142#2:280\n142#2:309\n142#2:310\n142#2:315\n142#2:316\n142#2:317\n142#2:318\n142#2:347\n142#2:385\n142#2:427\n142#2:473\n99#3:192\n96#3,9:193\n99#3:225\n95#3,10:226\n106#3:261\n106#3:265\n99#3,6:281\n106#3:314\n99#3,6:319\n99#3:348\n95#3,10:349\n106#3:384\n99#3:386\n95#3,10:387\n106#3:422\n106#3:426\n99#3,6:428\n106#3:472\n99#3:474\n95#3,10:475\n106#3:512\n81#4,6:202\n88#4,6:217\n81#4,6:236\n88#4,6:251\n96#4:260\n96#4:264\n81#4,6:287\n88#4,6:302\n96#4:313\n81#4,6:325\n88#4,6:340\n81#4,6:359\n88#4,6:374\n96#4:383\n81#4,6:397\n88#4,6:412\n96#4:421\n96#4:425\n81#4,6:434\n88#4,6:449\n96#4:471\n81#4,6:485\n88#4,6:500\n96#4:511\n402#5,9:208\n411#5:223\n402#5,9:242\n411#5,3:257\n412#5,2:262\n402#5,9:293\n411#5:308\n412#5,2:311\n402#5,9:331\n411#5:346\n402#5,9:365\n411#5,3:380\n402#5,9:403\n411#5,3:418\n412#5,2:423\n402#5,9:440\n411#5:455\n412#5,2:469\n402#5,9:491\n411#5:506\n412#5,2:509\n1047#6,6:266\n1047#6,6:273\n1047#6,6:457\n1047#6,6:463\n1#7:456\n2199#8,2:507\n85#9:513\n85#9:514\n85#9:515\n*S KotlinDebug\n*F\n+ 1 LanguageChrome.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageChromeKt\n*L\n62#1:191\n73#1:224\n126#1:272\n128#1:279\n130#1:280\n132#1:309\n134#1:310\n143#1:315\n145#1:316\n146#1:317\n147#1:318\n157#1:347\n162#1:385\n177#1:427\n185#1:473\n59#1:192\n59#1:193,9\n73#1:225\n73#1:226,10\n73#1:261\n59#1:265\n118#1:281,6\n118#1:314\n141#1:319,6\n157#1:348\n157#1:349,10\n157#1:384\n162#1:386\n162#1:387,10\n162#1:422\n141#1:426\n177#1:428,6\n177#1:472\n185#1:474\n185#1:475,10\n185#1:512\n59#1:202,6\n59#1:217,6\n73#1:236,6\n73#1:251,6\n73#1:260\n59#1:264\n118#1:287,6\n118#1:302,6\n118#1:313\n141#1:325,6\n141#1:340,6\n157#1:359,6\n157#1:374,6\n157#1:383\n162#1:397,6\n162#1:412,6\n162#1:421\n141#1:425\n177#1:434,6\n177#1:449,6\n177#1:471\n185#1:485,6\n185#1:500,6\n185#1:511\n59#1:208,9\n59#1:223\n73#1:242,9\n73#1:257,3\n59#1:262,2\n118#1:293,9\n118#1:308\n118#1:311,2\n141#1:331,9\n141#1:346\n157#1:365,9\n157#1:380,3\n162#1:403,9\n162#1:418,3\n141#1:423,2\n177#1:440,9\n177#1:455\n177#1:469,2\n185#1:491,9\n185#1:506\n185#1:509,2\n120#1:266,6\n127#1:273,6\n178#1:457,6\n179#1:463,6\n186#1:507,2\n103#1:513\n108#1:514\n113#1:515\n*E\n"})
public final class LanguageChromeKt {
    private static final Unit TopBar$lambda$1(boolean $isPremium, int $focusedItem, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        TopBar($isPremium, $focusedItem, $onBack, $onNavigateToAnime, $onNavigateToDownloads, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit GlassPill$lambda$6(ImageVector $icon, String $label, Function0 $onClick, boolean $iconAtEnd, String $hint, boolean $focused, int $$changed, int $$default, Composer $composer, int $force) {
        GlassPill($icon, $label, $onClick, $iconAtEnd, $hint, $focused, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ShortcutBar$lambda$1(boolean $canDownload, boolean $hasPrevious, boolean $hasNext, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ShortcutBar($canDownload, $hasPrevious, $hasNext, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeNeighbours$lambda$0(Integer $previous, Integer $next, int $focusedItem, Function1 $onNavigate, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        EpisodeNeighbours($previous, $next, $focusedItem, $onNavigate, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeNeighbours$lambda$2(Integer $previous, Integer $next, int $focusedItem, Function1 $onNavigate, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        EpisodeNeighbours($previous, $next, $focusedItem, $onNavigate, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit Hint$lambda$1(List $keys, String $label, int $$changed, Composer $composer, int $force) {
        Hint($keys, $label, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x0127  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x023c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0240  */
    /* JADX WARN: Code duplicated, block: B:72:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0304  */
    /* JADX WARN: Code duplicated, block: B:79:0x037d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0381  */
    /* JADX WARN: Code duplicated, block: B:83:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:86:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:88:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x0420  */
    /* JADX WARN: Code duplicated, block: B:95:0x0432  */
    /* JADX WARN: Code duplicated, block: B:98:0x044a A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 37800326, startOffset = 2502, endOffset = 3843)
    @Composable
    public static final void TopBar(boolean isPremium, int focusedItem, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        boolean z2;
        Function0 factory$iv$iv$iv2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onNavigateToAnime");
        Intrinsics.checkNotNullParameter(function2, "onNavigateToDownloads");
        Composer $composer2 = $composer.startRestartGroup(37800326);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focusedItem) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(37800326, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.TopBar (LanguageChrome.kt:57)");
                }
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                RowScope $this$TopBar_u24lambda_u240 = RowScopeInstance.INSTANCE;
                ImageVector arrowBack = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
                String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer2, 0);
                if (focusedItem == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                GlassPill(arrowBack, strStringResource, function0, false, "Esc", z2, $composer2, 24576 | (896 & $dirty), 8);
                SpacerKt.Spacer(RowScope.weight$default($this$TopBar_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Modifier modifier$iv2 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer2, 6);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ImageVector videoLibrary = VideoLibraryKt.getVideoLibrary(Icons.Rounded.INSTANCE);
                String strStringResource2 = StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_go_to_anime(Res.string.INSTANCE), $composer2, 0);
                if (focusedItem == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                GlassPill(videoLibrary, strStringResource2, function1, false, "A", z3, $composer2, 24576 | (896 & ($dirty >> 3)), 8);
                if (isPremium) {
                    $composer2.startReplaceGroup(1175097028);
                    ImageVector fileDownload = FileDownloadKt.getFileDownload(Icons.Rounded.INSTANCE);
                    String strStringResource3 = StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), $composer2, 0);
                    if (focusedItem == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    GlassPill(fileDownload, strStringResource3, function2, false, "M", z4, $composer2, 24576 | (896 & ($dirty >> 6)), 8);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1175387684);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return TopBar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(37800326, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.TopBar (LanguageChrome.kt:57)");
            }
            Modifier modifier$iv3 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, 48);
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
            RowScope $this$TopBar_u24lambda_u241 = RowScopeInstance.INSTANCE;
            ImageVector arrowBack2 = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
            String strStringResource4 = StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer2, 0);
            if (focusedItem == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            GlassPill(arrowBack2, strStringResource4, function0, false, "Esc", z2, $composer2, 24576 | (896 & $dirty), 8);
            SpacerKt.Spacer(RowScope.weight$default($this$TopBar_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Modifier modifier$iv4 = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv4, $composer2, 6);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ImageVector videoLibrary2 = VideoLibraryKt.getVideoLibrary(Icons.Rounded.INSTANCE);
            String strStringResource5 = StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_go_to_anime(Res.string.INSTANCE), $composer2, 0);
            if (focusedItem == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            GlassPill(videoLibrary2, strStringResource5, function1, false, "A", z3, $composer2, 24576 | (896 & ($dirty >> 3)), 8);
            if (isPremium) {
                $composer2.startReplaceGroup(1175097028);
                ImageVector fileDownload2 = FileDownloadKt.getFileDownload(Icons.Rounded.INSTANCE);
                String strStringResource6 = StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), $composer2, 0);
                if (focusedItem == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                GlassPill(fileDownload2, strStringResource6, function2, false, "M", z4, $composer2, 24576 | (896 & ($dirty >> 6)), 8);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1175387684);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return TopBar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:103:0x0384  */
    /* JADX WARN: Code duplicated, block: B:106:0x0398  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:110:0x0406  */
    /* JADX WARN: Code duplicated, block: B:111:0x0446  */
    /* JADX WARN: Code duplicated, block: B:114:0x049a  */
    /* JADX WARN: Code duplicated, block: B:115:0x04da  */
    /* JADX WARN: Code duplicated, block: B:118:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:119:0x0519  */
    /* JADX WARN: Code duplicated, block: B:123:0x0539  */
    /* JADX WARN: Code duplicated, block: B:126:0x054b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0563 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:61:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:73:0x0165  */
    /* JADX WARN: Code duplicated, block: B:74:0x016e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x0230  */
    /* JADX WARN: Code duplicated, block: B:87:0x023b  */
    /* JADX WARN: Code duplicated, block: B:91:0x027b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0282  */
    /* JADX WARN: Code duplicated, block: B:95:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e3  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1704943781, startOffset = 3866, endOffset = 5671)
    @Composable
    private static void GlassPill(ImageVector icon, String label, Function0<Unit> function0, boolean iconAtEnd, String hint, boolean focused, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long j;
        long j2;
        float f;
        State scale$delegate;
        Modifier modifier;
        boolean invalid$iv;
        Object obj;
        float f2;
        Modifier modifier2;
        Object it$iv;
        Object obj2;
        float f3;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1704943781);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(iconAtEnd) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(hint)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(focused)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            iconAtEnd = false;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            focused = false;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
                        }
                        if (focused) {
                            j = Color.Companion.getWhite-0d7_KjU();
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
                        if (focused) {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State fill$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
                        if (focused) {
                            f = 1.06f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
                        modifier = Modifier.Companion;
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv2 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv = (v1) -> {
                                return GlassPill$lambda$3$0(r0, v1);
                            };
                            modifier = modifier;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv2;
                        }
                        Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate), (Shape) null, 2, (Object) null);
                        if (focused) {
                            f2 = Dp.constructor-impl(2.0f);
                        } else {
                            f2 = Dp.constructor-impl(1.0f);
                        }
                        modifier2 = BorderKt.border-xT4_qwU(modifier3, f2, GlassPill$lambda$0(ring$delegate), RoundedCornerShapeKt.getCircleShape());
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv;
                        }
                        Modifier modifier4 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
                        float f4 = Dp.constructor-impl(18.0f);
                        if (hint != null) {
                            f3 = Dp.constructor-impl(12.0f);
                        } else {
                            f3 = Dp.constructor-impl(18.0f);
                        }
                        Modifier modifier$iv = PaddingKt.padding-qDBjuR0(modifier4, f4, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
                        if (iconAtEnd) {
                            $composer2.startReplaceGroup(-312035295);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-312121785);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                        if (iconAtEnd) {
                            $composer2.startReplaceGroup(-311886681);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-311800191);
                            $composer2.endReplaceGroup();
                        }
                        if (hint != null) {
                            $composer2.startReplaceGroup(-287151843);
                            KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-311745631);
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
                        boolean z2 = iconAtEnd;
                        String str = hint;
                        boolean z3 = focused;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 196608;
                $dirty = i6 | i7;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        iconAtEnd = false;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        focused = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
                    }
                    if (focused) {
                        j = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State ring$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
                    if (focused) {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State fill$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
                    if (focused) {
                        f = 1.06f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
                    modifier = Modifier.Companion;
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv3 = (v1) -> {
                            return GlassPill$lambda$3$0(r0, v1);
                        };
                        modifier = modifier;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    } else {
                        Object value$iv4 = (v1) -> {
                            return GlassPill$lambda$3$0(r0, v1);
                        };
                        modifier = modifier;
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    }
                    Modifier modifier5 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate2), (Shape) null, 2, (Object) null);
                    if (focused) {
                        f2 = Dp.constructor-impl(2.0f);
                    } else {
                        f2 = Dp.constructor-impl(1.0f);
                    }
                    modifier2 = BorderKt.border-xT4_qwU(modifier5, f2, GlassPill$lambda$0(ring$delegate2), RoundedCornerShapeKt.getCircleShape());
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv5);
                        obj2 = value$iv5;
                    } else {
                        obj2 = it$iv;
                    }
                    Modifier modifier6 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
                    float f5 = Dp.constructor-impl(18.0f);
                    if (hint != null) {
                        f3 = Dp.constructor-impl(12.0f);
                    } else {
                        f3 = Dp.constructor-impl(18.0f);
                    }
                    Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0(modifier6, f5, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
                    if (iconAtEnd) {
                        $composer2.startReplaceGroup(-312121785);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-312035295);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                    if (iconAtEnd) {
                        $composer2.startReplaceGroup(-311886681);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-311800191);
                        $composer2.endReplaceGroup();
                    }
                    if (hint != null) {
                        $composer2.startReplaceGroup(-287151843);
                        KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-311745631);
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
                    boolean z4 = iconAtEnd;
                    String str2 = hint;
                    boolean z5 = focused;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(focused)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        iconAtEnd = false;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        focused = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
                    }
                    if (focused) {
                        j = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State ring$delegate3 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
                    if (focused) {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State fill$delegate3 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
                    if (focused) {
                        f = 1.06f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
                    modifier = Modifier.Companion;
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv6 = (v1) -> {
                            return GlassPill$lambda$3$0(r0, v1);
                        };
                        modifier = modifier;
                        $composer2.updateRememberedValue(value$iv6);
                        obj = value$iv6;
                    } else {
                        Object value$iv7 = (v1) -> {
                            return GlassPill$lambda$3$0(r0, v1);
                        };
                        modifier = modifier;
                        $composer2.updateRememberedValue(value$iv7);
                        obj = value$iv7;
                    }
                    Modifier modifier7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate3), (Shape) null, 2, (Object) null);
                    if (focused) {
                        f2 = Dp.constructor-impl(2.0f);
                    } else {
                        f2 = Dp.constructor-impl(1.0f);
                    }
                    modifier2 = BorderKt.border-xT4_qwU(modifier7, f2, GlassPill$lambda$0(ring$delegate3), RoundedCornerShapeKt.getCircleShape());
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv8 = InteractionSourceKt.MutableInteractionSource();
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv8);
                        obj2 = value$iv8;
                    } else {
                        obj2 = it$iv;
                    }
                    Modifier modifier8 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
                    float f6 = Dp.constructor-impl(18.0f);
                    if (hint != null) {
                        f3 = Dp.constructor-impl(12.0f);
                    } else {
                        f3 = Dp.constructor-impl(18.0f);
                    }
                    Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0(modifier8, f6, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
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
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    if (iconAtEnd) {
                        $composer2.startReplaceGroup(-312121785);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-312035295);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                    if (iconAtEnd) {
                        $composer2.startReplaceGroup(-311886681);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-311800191);
                        $composer2.endReplaceGroup();
                    }
                    if (hint != null) {
                        $composer2.startReplaceGroup(-287151843);
                        KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-311745631);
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
                    boolean z6 = iconAtEnd;
                    String str3 = hint;
                    boolean z7 = focused;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    iconAtEnd = false;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    focused = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
                }
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State ring$delegate4 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State fill$delegate4 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    f = 1.06f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
                modifier = Modifier.Companion;
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv9 = (v1) -> {
                        return GlassPill$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv9);
                    obj = value$iv9;
                } else {
                    Object value$iv10 = (v1) -> {
                        return GlassPill$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv10);
                    obj = value$iv10;
                }
                Modifier modifier9 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate4), (Shape) null, 2, (Object) null);
                if (focused) {
                    f2 = Dp.constructor-impl(2.0f);
                } else {
                    f2 = Dp.constructor-impl(1.0f);
                }
                modifier2 = BorderKt.border-xT4_qwU(modifier9, f2, GlassPill$lambda$0(ring$delegate4), RoundedCornerShapeKt.getCircleShape());
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv11 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11);
                    obj2 = value$iv11;
                } else {
                    obj2 = it$iv;
                }
                Modifier modifier10 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
                float f7 = Dp.constructor-impl(18.0f);
                if (hint != null) {
                    f3 = Dp.constructor-impl(12.0f);
                } else {
                    f3 = Dp.constructor-impl(18.0f);
                }
                Modifier modifier$iv4 = PaddingKt.padding-qDBjuR0(modifier10, f7, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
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
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                if (iconAtEnd) {
                    $composer2.startReplaceGroup(-312121785);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-312035295);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                if (iconAtEnd) {
                    $composer2.startReplaceGroup(-311886681);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-311800191);
                    $composer2.endReplaceGroup();
                }
                if (hint != null) {
                    $composer2.startReplaceGroup(-287151843);
                    KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-311745631);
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
                boolean z8 = iconAtEnd;
                String str4 = hint;
                boolean z9 = focused;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(hint)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(focused)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        iconAtEnd = false;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        focused = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
                    }
                    if (focused) {
                        j = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State ring$delegate5 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
                    if (focused) {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State fill$delegate5 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
                    if (focused) {
                        f = 1.06f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
                    modifier = Modifier.Companion;
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv12 = (v1) -> {
                            return GlassPill$lambda$3$0(r0, v1);
                        };
                        modifier = modifier;
                        $composer2.updateRememberedValue(value$iv12);
                        obj = value$iv12;
                    } else {
                        Object value$iv13 = (v1) -> {
                            return GlassPill$lambda$3$0(r0, v1);
                        };
                        modifier = modifier;
                        $composer2.updateRememberedValue(value$iv13);
                        obj = value$iv13;
                    }
                    Modifier modifier11 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate5), (Shape) null, 2, (Object) null);
                    if (focused) {
                        f2 = Dp.constructor-impl(2.0f);
                    } else {
                        f2 = Dp.constructor-impl(1.0f);
                    }
                    modifier2 = BorderKt.border-xT4_qwU(modifier11, f2, GlassPill$lambda$0(ring$delegate5), RoundedCornerShapeKt.getCircleShape());
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv14 = InteractionSourceKt.MutableInteractionSource();
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv14);
                        obj2 = value$iv14;
                    } else {
                        obj2 = it$iv;
                    }
                    Modifier modifier12 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
                    float f8 = Dp.constructor-impl(18.0f);
                    if (hint != null) {
                        f3 = Dp.constructor-impl(12.0f);
                    } else {
                        f3 = Dp.constructor-impl(18.0f);
                    }
                    Modifier modifier$iv5 = PaddingKt.padding-qDBjuR0(modifier12, f8, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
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
                    RowScope rowScope5 = RowScopeInstance.INSTANCE;
                    if (iconAtEnd) {
                        $composer2.startReplaceGroup(-312121785);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-312035295);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                    if (iconAtEnd) {
                        $composer2.startReplaceGroup(-311886681);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-311800191);
                        $composer2.endReplaceGroup();
                    }
                    if (hint != null) {
                        $composer2.startReplaceGroup(-287151843);
                        KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-311745631);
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
                    boolean z10 = iconAtEnd;
                    String str5 = hint;
                    boolean z11 = focused;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    iconAtEnd = false;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    focused = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
                }
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State ring$delegate6 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State fill$delegate6 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    f = 1.06f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
                modifier = Modifier.Companion;
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv15 = (v1) -> {
                        return GlassPill$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv15);
                    obj = value$iv15;
                } else {
                    Object value$iv16 = (v1) -> {
                        return GlassPill$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv16);
                    obj = value$iv16;
                }
                Modifier modifier13 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate6), (Shape) null, 2, (Object) null);
                if (focused) {
                    f2 = Dp.constructor-impl(2.0f);
                } else {
                    f2 = Dp.constructor-impl(1.0f);
                }
                modifier2 = BorderKt.border-xT4_qwU(modifier13, f2, GlassPill$lambda$0(ring$delegate6), RoundedCornerShapeKt.getCircleShape());
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv17 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv17);
                    obj2 = value$iv17;
                } else {
                    obj2 = it$iv;
                }
                Modifier modifier14 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
                float f9 = Dp.constructor-impl(18.0f);
                if (hint != null) {
                    f3 = Dp.constructor-impl(12.0f);
                } else {
                    f3 = Dp.constructor-impl(18.0f);
                }
                Modifier modifier$iv6 = PaddingKt.padding-qDBjuR0(modifier14, f9, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 54);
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
                RowScope rowScope6 = RowScopeInstance.INSTANCE;
                if (iconAtEnd) {
                    $composer2.startReplaceGroup(-312121785);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-312035295);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                if (iconAtEnd) {
                    $composer2.startReplaceGroup(-311886681);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-311800191);
                    $composer2.endReplaceGroup();
                }
                if (hint != null) {
                    $composer2.startReplaceGroup(-287151843);
                    KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-311745631);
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
                boolean z12 = iconAtEnd;
                String str6 = hint;
                boolean z13 = focused;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if ($composer2.changed(focused)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    iconAtEnd = false;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    focused = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
                }
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State ring$delegate7 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State fill$delegate7 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    f = 1.06f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
                modifier = Modifier.Companion;
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv18 = (v1) -> {
                        return GlassPill$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv18);
                    obj = value$iv18;
                } else {
                    Object value$iv19 = (v1) -> {
                        return GlassPill$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv19);
                    obj = value$iv19;
                }
                Modifier modifier15 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate7), (Shape) null, 2, (Object) null);
                if (focused) {
                    f2 = Dp.constructor-impl(2.0f);
                } else {
                    f2 = Dp.constructor-impl(1.0f);
                }
                modifier2 = BorderKt.border-xT4_qwU(modifier15, f2, GlassPill$lambda$0(ring$delegate7), RoundedCornerShapeKt.getCircleShape());
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv110 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv110);
                    obj2 = value$iv110;
                } else {
                    obj2 = it$iv;
                }
                Modifier modifier16 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
                float f10 = Dp.constructor-impl(18.0f);
                if (hint != null) {
                    f3 = Dp.constructor-impl(12.0f);
                } else {
                    f3 = Dp.constructor-impl(18.0f);
                }
                Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0(modifier16, f10, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 54);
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
                RowScope rowScope7 = RowScopeInstance.INSTANCE;
                if (iconAtEnd) {
                    $composer2.startReplaceGroup(-312121785);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-312035295);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                if (iconAtEnd) {
                    $composer2.startReplaceGroup(-311886681);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-311800191);
                    $composer2.endReplaceGroup();
                }
                if (hint != null) {
                    $composer2.startReplaceGroup(-287151843);
                    KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-311745631);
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
                boolean z14 = iconAtEnd;
                String str7 = hint;
                boolean z15 = focused;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i6 = $dirty;
        i7 = 196608;
        $dirty = i6 | i7;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                iconAtEnd = false;
            }
            if ((i & 16) != 0) {
                hint = null;
            }
            if ((i & 32) != 0) {
                focused = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1704943781, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
            }
            if (focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State ring$delegate8 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
            if (focused) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State fill$delegate8 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), "pillFill", (Function1) null, $composer2, 432, 8);
            if (focused) {
                f = 1.06f;
            } else {
                f = 1.0f;
            }
            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
            modifier = Modifier.Companion;
            invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv111 = (v1) -> {
                    return GlassPill$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv111);
                obj = value$iv111;
            } else {
                Object value$iv112 = (v1) -> {
                    return GlassPill$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv112);
                obj = value$iv112;
            }
            Modifier modifier17 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), GlassPill$lambda$1(fill$delegate8), (Shape) null, 2, (Object) null);
            if (focused) {
                f2 = Dp.constructor-impl(2.0f);
            } else {
                f2 = Dp.constructor-impl(1.0f);
            }
            modifier2 = BorderKt.border-xT4_qwU(modifier17, f2, GlassPill$lambda$0(ring$delegate8), RoundedCornerShapeKt.getCircleShape());
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv113 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv113);
                obj2 = value$iv113;
            } else {
                obj2 = it$iv;
            }
            Modifier modifier18 = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
            float f11 = Dp.constructor-impl(18.0f);
            if (hint != null) {
                f3 = Dp.constructor-impl(12.0f);
            } else {
                f3 = Dp.constructor-impl(18.0f);
            }
            Modifier modifier$iv8 = PaddingKt.padding-qDBjuR0(modifier18, f11, Dp.constructor-impl(10.0f), f3, Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 54);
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
            RowScope rowScope8 = RowScopeInstance.INSTANCE;
            if (iconAtEnd) {
                $composer2.startReplaceGroup(-312121785);
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-312035295);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
            if (iconAtEnd) {
                $composer2.startReplaceGroup(-311886681);
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504 | (14 & $dirty), 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-311800191);
                $composer2.endReplaceGroup();
            }
            if (hint != null) {
                $composer2.startReplaceGroup(-287151843);
                KeyCapKt.KeyCap(hint, null, 12.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-311745631);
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
            boolean z16 = iconAtEnd;
            String str8 = hint;
            boolean z17 = focused;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return GlassPill$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final long GlassPill$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long GlassPill$lambda$1(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final float GlassPill$lambda$2(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit GlassPill$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(GlassPill$lambda$2($scale$delegate));
        $this$graphicsLayer.setScaleY(GlassPill$lambda$2($scale$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x019e  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x01be  */
    /* JADX WARN: Code duplicated, block: B:54:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x042a  */
    /* JADX WARN: Code duplicated, block: B:64:0x043e  */
    /* JADX WARN: Code duplicated, block: B:65:0x044a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0519  */
    /* JADX WARN: Code duplicated, block: B:69:0x053a  */
    /* JADX WARN: Code duplicated, block: B:72:0x054e  */
    /* JADX WARN: Code duplicated, block: B:73:0x056f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0583  */
    /* JADX WARN: Code duplicated, block: B:77:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:81:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:84:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:87:0x05ea A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -801631094, startOffset = 5694, endOffset = 7463)
    @Composable
    public static final void ShortcutBar(boolean canDownload, boolean hasPrevious, boolean hasNext, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $composer2 = $composer.startRestartGroup(-801631094);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(canDownload) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(hasPrevious) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(hasNext) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-801631094, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ShortcutBar (LanguageChrome.kt:139)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Dp.constructor-impl(26.0f), Dp.constructor-impl(14.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(28.0f));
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
                TextKt.Text-Nvy7gAk("ATAJOS", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.6d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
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
                KeyCapKt.KeyCapIcon(KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Rounded.INSTANCE), "Izquierda", null, 14.0f, $composer2, 3120, 4);
                KeyCapKt.KeyCapIcon(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE), "Derecha", null, 14.0f, $composer2, 3120, 4);
                TextKt.Text-Nvy7gAk("Elegir", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 27648, 237482);
                $composer2.endNode();
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv3 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                KeyCapKt.KeyCapIcon(KeyboardArrowUpKt.getKeyboardArrowUp(Icons.Rounded.INSTANCE), "Arriba", null, 14.0f, $composer2, 3120, 4);
                TextKt.Text-Nvy7gAk("Menú", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 27648, 237482);
                $composer2.endNode();
                Hint(CollectionsKt.listOf("Enter"), "Reproducir", $composer2, 54);
                if (canDownload) {
                    $composer2.startReplaceGroup(-385201460);
                    Hint(CollectionsKt.listOf("D"), "Descargar", $composer2, 54);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(943685460);
                    $composer2.endReplaceGroup();
                }
                if (hasPrevious) {
                    $composer2.startReplaceGroup(-385199669);
                    Hint(CollectionsKt.listOf("P"), "Anterior", $composer2, 54);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(943740020);
                    $composer2.endReplaceGroup();
                }
                if (hasNext) {
                    $composer2.startReplaceGroup(-385198036);
                    Hint(CollectionsKt.listOf("N"), "Siguiente", $composer2, 54);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(943791604);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return ShortcutBar$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-801631094, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ShortcutBar (LanguageChrome.kt:139)");
            }
            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Dp.constructor-impl(26.0f), Dp.constructor-impl(14.0f));
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(28.0f));
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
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
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("ATAJOS", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.6d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv5 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope5 = RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCapIcon(KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Rounded.INSTANCE), "Izquierda", null, 14.0f, $composer2, 3120, 4);
            KeyCapKt.KeyCapIcon(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE), "Derecha", null, 14.0f, $composer2, 3120, 4);
            TextKt.Text-Nvy7gAk("Elegir", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 27648, 237482);
            $composer2.endNode();
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv6 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 54);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCapIcon(KeyboardArrowUpKt.getKeyboardArrowUp(Icons.Rounded.INSTANCE), "Arriba", null, 14.0f, $composer2, 3120, 4);
            TextKt.Text-Nvy7gAk("Menú", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 27648, 237482);
            $composer2.endNode();
            Hint(CollectionsKt.listOf("Enter"), "Reproducir", $composer2, 54);
            if (canDownload) {
                $composer2.startReplaceGroup(-385201460);
                Hint(CollectionsKt.listOf("D"), "Descargar", $composer2, 54);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(943685460);
                $composer2.endReplaceGroup();
            }
            if (hasPrevious) {
                $composer2.startReplaceGroup(-385199669);
                Hint(CollectionsKt.listOf("P"), "Anterior", $composer2, 54);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(943740020);
                $composer2.endReplaceGroup();
            }
            if (hasNext) {
                $composer2.startReplaceGroup(-385198036);
                Hint(CollectionsKt.listOf("N"), "Siguiente", $composer2, 54);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(943791604);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ShortcutBar$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0362  */
    /* JADX WARN: Code duplicated, block: B:101:0x0366  */
    /* JADX WARN: Code duplicated, block: B:106:0x038c  */
    /* JADX WARN: Code duplicated, block: B:112:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:115:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:118:0x0405 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0246  */
    /* JADX WARN: Code duplicated, block: B:76:0x0259  */
    /* JADX WARN: Code duplicated, block: B:78:0x0280  */
    /* JADX WARN: Code duplicated, block: B:79:0x0284  */
    /* JADX WARN: Code duplicated, block: B:82:0x029b  */
    /* JADX WARN: Code duplicated, block: B:83:0x029f  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x030b  */
    /* JADX WARN: Code duplicated, block: B:94:0x031e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0347  */
    /* JADX WARN: Code duplicated, block: B:97:0x034b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 465118800, startOffset = 7486, endOffset = 8228)
    @Composable
    public static final void EpisodeNeighbours(Integer previous, Integer next, int focusedItem, Function1<? super Integer, Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i4;
        int nextIndex;
        Function0 factory$iv$iv$iv;
        int it;
        boolean z2;
        ImageVector imageVector;
        String str;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        int it2;
        boolean z4;
        ImageVector imageVector2;
        String str2;
        boolean z5;
        boolean invalid$iv2;
        Object obj2;
        Intrinsics.checkNotNullParameter(function1, "onNavigate");
        Composer $composer2 = $composer.startRestartGroup(465118800);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(previous) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(next) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focusedItem) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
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
                    ComposerKt.traceEventStart(465118800, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNeighbours (LanguageChrome.kt:173)");
                }
                if (previous != null && next == null) {
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier2 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                            return EpisodeNeighbours$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                        return;
                    }
                    return;
                }
                if (previous != null) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                nextIndex = i4;
                Modifier modifier$iv = modifier;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                int $changed$iv = 432 | (14 & ($dirty >> 12));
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (previous == null) {
                    $composer2.startReplaceGroup(1244237873);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1244237874);
                    it = previous.intValue();
                    ImageVector arrowBack = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
                    String str3 = "Capítulo " + it;
                    if (focusedItem == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z6 = z2;
                    imageVector = arrowBack;
                    str = str3;
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3 | $composer2.changed(it);
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = () -> {
                            return EpisodeNeighbours$lambda$1$0$0$0(r0, r1);
                        };
                        imageVector = imageVector;
                        str = str;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    GlassPill(imageVector, str, (Function0) obj, false, "P", z6, $composer2, 24576, 8);
                    $composer2.endReplaceGroup();
                }
                if (next == null) {
                    $composer2.startReplaceGroup(1244408404);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1244408405);
                    it2 = next.intValue();
                    ImageVector arrowForward = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Rounded.INSTANCE);
                    String str4 = "Capítulo " + it2;
                    if (focusedItem == nextIndex) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z7 = z4;
                    imageVector2 = arrowForward;
                    str2 = str4;
                    if (($dirty & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv2 = z5 | $composer2.changed(it2);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = () -> {
                            return EpisodeNeighbours$lambda$1$1$0$0(r0, r1);
                        };
                        imageVector2 = imageVector2;
                        str2 = str2;
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    GlassPill(imageVector2, str2, (Function0) obj2, true, "N", z7, $composer2, 27648, 0);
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
                    return EpisodeNeighbours$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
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
                ComposerKt.traceEventStart(465118800, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNeighbours (LanguageChrome.kt:173)");
            }
            if (previous != null) {
            }
            if (previous != null) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            nextIndex = i4;
            Modifier modifier$iv2 = modifier;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            int $changed$iv2 = 432 | (14 & ($dirty >> 12));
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (previous == null) {
                $composer2.startReplaceGroup(1244237873);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1244237874);
                it = previous.intValue();
                ImageVector arrowBack2 = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
                String str5 = "Capítulo " + it;
                if (focusedItem == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z8 = z2;
                imageVector = arrowBack2;
                str = str5;
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3 | $composer2.changed(it);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv3 = () -> {
                        return EpisodeNeighbours$lambda$1$0$0$0(r0, r1);
                    };
                    imageVector = imageVector;
                    str = str;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                } else {
                    Object value$iv4 = () -> {
                        return EpisodeNeighbours$lambda$1$0$0$0(r0, r1);
                    };
                    imageVector = imageVector;
                    str = str;
                    $composer2.updateRememberedValue(value$iv4);
                    obj = value$iv4;
                }
                GlassPill(imageVector, str, (Function0) obj, false, "P", z8, $composer2, 24576, 8);
                $composer2.endReplaceGroup();
            }
            if (next == null) {
                $composer2.startReplaceGroup(1244408404);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1244408405);
                it2 = next.intValue();
                ImageVector arrowForward2 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Rounded.INSTANCE);
                String str6 = "Capítulo " + it2;
                if (focusedItem == nextIndex) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z9 = z4;
                imageVector2 = arrowForward2;
                str2 = str6;
                if (($dirty & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z5 | $composer2.changed(it2);
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv5 = () -> {
                        return EpisodeNeighbours$lambda$1$1$0$0(r0, r1);
                    };
                    imageVector2 = imageVector2;
                    str2 = str2;
                    $composer2.updateRememberedValue(value$iv5);
                    obj2 = value$iv5;
                } else {
                    Object value$iv6 = () -> {
                        return EpisodeNeighbours$lambda$1$1$0$0(r0, r1);
                    };
                    imageVector2 = imageVector2;
                    str2 = str2;
                    $composer2.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                }
                GlassPill(imageVector2, str2, (Function0) obj2, true, "N", z9, $composer2, 27648, 0);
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
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return EpisodeNeighbours$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit EpisodeNeighbours$lambda$1$0$0$0(Function1 $onNavigate, int $it) {
        $onNavigate.invoke(Integer.valueOf($it));
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeNeighbours$lambda$1$1$0$0(Function1 $onNavigate, int $it) {
        $onNavigate.invoke(Integer.valueOf($it));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2068141558, startOffset = 8251, endOffset = 8609)
    @Composable
    private static void Hint(List<String> list, String label, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(list, "keys");
        Intrinsics.checkNotNullParameter(label, "label");
        Composer $composer2 = $composer.startRestartGroup(-2068141558);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2068141558, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.Hint (LanguageChrome.kt:183)");
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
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
            $composer2.startReplaceGroup(-733628940);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                KeyCapKt.KeyCap((String) it.next(), null, 14.0f, $composer2, 384, 2);
            }
            $composer2.endReplaceGroup();
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return Hint$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }
}
