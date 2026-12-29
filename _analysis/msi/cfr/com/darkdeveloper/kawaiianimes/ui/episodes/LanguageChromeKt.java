/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
 *  androidx.compose.material.icons.automirrored.rounded.ArrowForwardKt
 *  androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeftKt
 *  androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt
 *  androidx.compose.material.icons.rounded.FileDownloadKt
 *  androidx.compose.material.icons.rounded.KeyboardArrowUpKt
 *  androidx.compose.material.icons.rounded.VideoLibraryKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\f\u001a]\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0003H\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\u001a\u001aA\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\u001f\u001aY\u0010 \u001a\u00020\u00012\b\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010$2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010%\u001a5\u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150(2\u0006\u0010\u0014\u001a\u00020\u0015H\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010)\u00a8\u0006*\u00b2\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\n\u0010-\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002"}, d2={"TopBar", "", "isPremium", "", "focusedItem", "", "onBack", "Lkotlin/Function0;", "onNavigateToAnime", "onNavigateToDownloads", "modifier", "Landroidx/compose/ui/Modifier;", "(ZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GlassPill", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "onClick", "iconAtEnd", "hint", "focused", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "ShortcutBar", "canDownload", "hasPrevious", "hasNext", "(ZZZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "EpisodeNeighbours", "previous", "next", "onNavigate", "Lkotlin/Function1;", "(Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Hint", "keys", "", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "fill", "scale", ""})
@SourceDebugExtension(value={"SMAP\nLanguageChrome.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageChrome.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageChromeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,190:1\n142#2:191\n142#2:224\n142#2:272\n142#2:279\n142#2:280\n142#2:309\n142#2:310\n142#2:315\n142#2:316\n142#2:317\n142#2:318\n142#2:347\n142#2:385\n142#2:427\n142#2:473\n99#3:192\n96#3,9:193\n99#3:225\n95#3,10:226\n106#3:261\n106#3:265\n99#3,6:281\n106#3:314\n99#3,6:319\n99#3:348\n95#3,10:349\n106#3:384\n99#3:386\n95#3,10:387\n106#3:422\n106#3:426\n99#3,6:428\n106#3:472\n99#3:474\n95#3,10:475\n106#3:512\n81#4,6:202\n88#4,6:217\n81#4,6:236\n88#4,6:251\n96#4:260\n96#4:264\n81#4,6:287\n88#4,6:302\n96#4:313\n81#4,6:325\n88#4,6:340\n81#4,6:359\n88#4,6:374\n96#4:383\n81#4,6:397\n88#4,6:412\n96#4:421\n96#4:425\n81#4,6:434\n88#4,6:449\n96#4:471\n81#4,6:485\n88#4,6:500\n96#4:511\n402#5,9:208\n411#5:223\n402#5,9:242\n411#5,3:257\n412#5,2:262\n402#5,9:293\n411#5:308\n412#5,2:311\n402#5,9:331\n411#5:346\n402#5,9:365\n411#5,3:380\n402#5,9:403\n411#5,3:418\n412#5,2:423\n402#5,9:440\n411#5:455\n412#5,2:469\n402#5,9:491\n411#5:506\n412#5,2:509\n1047#6,6:266\n1047#6,6:273\n1047#6,6:457\n1047#6,6:463\n1#7:456\n2199#8,2:507\n85#9:513\n85#9:514\n85#9:515\n*S KotlinDebug\n*F\n+ 1 LanguageChrome.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageChromeKt\n*L\n62#1:191\n73#1:224\n126#1:272\n128#1:279\n130#1:280\n132#1:309\n134#1:310\n143#1:315\n145#1:316\n146#1:317\n147#1:318\n157#1:347\n162#1:385\n177#1:427\n185#1:473\n59#1:192\n59#1:193,9\n73#1:225\n73#1:226,10\n73#1:261\n59#1:265\n118#1:281,6\n118#1:314\n141#1:319,6\n157#1:348\n157#1:349,10\n157#1:384\n162#1:386\n162#1:387,10\n162#1:422\n141#1:426\n177#1:428,6\n177#1:472\n185#1:474\n185#1:475,10\n185#1:512\n59#1:202,6\n59#1:217,6\n73#1:236,6\n73#1:251,6\n73#1:260\n59#1:264\n118#1:287,6\n118#1:302,6\n118#1:313\n141#1:325,6\n141#1:340,6\n157#1:359,6\n157#1:374,6\n157#1:383\n162#1:397,6\n162#1:412,6\n162#1:421\n141#1:425\n177#1:434,6\n177#1:449,6\n177#1:471\n185#1:485,6\n185#1:500,6\n185#1:511\n59#1:208,9\n59#1:223\n73#1:242,9\n73#1:257,3\n59#1:262,2\n118#1:293,9\n118#1:308\n118#1:311,2\n141#1:331,9\n141#1:346\n157#1:365,9\n157#1:380,3\n162#1:403,9\n162#1:418,3\n141#1:423,2\n177#1:440,9\n177#1:455\n177#1:469,2\n185#1:491,9\n185#1:506\n185#1:509,2\n120#1:266,6\n127#1:273,6\n178#1:457,6\n179#1:463,6\n186#1:507,2\n103#1:513\n108#1:514\n113#1:515\n*E\n"})
public final class LanguageChromeKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=37800326, startOffset=2502, endOffset=3843)
    public static final void TopBar(boolean isPremium2, int focusedItem, Function0<Unit> onBack, Function0<Unit> onNavigateToAnime, Function0<Unit> onNavigateToDownloads, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block25: {
            int n2;
            int n3;
            block24: {
                block23: {
                    Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                    Intrinsics.checkNotNullParameter(onNavigateToAnime, (String)"onNavigateToAnime");
                    Intrinsics.checkNotNullParameter(onNavigateToDownloads, (String)"onNavigateToDownloads");
                    $composer = $composer.startRestartGroup(37800326);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(isPremium2) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(focusedItem) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onNavigateToAnime) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onNavigateToDownloads) ? 16384 : 8192;
                    }
                    if ((n & 0x20) == 0) break block23;
                    n3 = $dirty;
                    n2 = 196608;
                    break block24;
                }
                if (($changed & 0x30000) != 0) break block25;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void modifier$iv$iv;
            void horizontalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)37800326, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.TopBar (LanguageChrome.kt:57)");
            }
            Modifier modifier2 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)24.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            Object localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv22 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$TopBar_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            ImageVector compositeKeyHash$iv$iv22 = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
            localMap$iv$iv = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_back(Res.string.INSTANCE), (Composer)$composer3, (int)0);
            boolean $this$Layout_u24lambda_u240$iv$iv22 = focusedItem == 0;
            LanguageChromeKt.GlassPill(compositeKeyHash$iv$iv22, (String)localMap$iv$iv, onBack, false, "Esc", $this$Layout_u24lambda_u240$iv$iv22, (Composer)$composer3, 0x6000 | 0x380 & $dirty, 8);
            SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$TopBar_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer3, (int)0);
            localMap$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            $composer$iv2 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv2, (int)6);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            ImageVector imageVector = VideoLibraryKt.getVideoLibrary((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getLanguage_go_to_anime(Res.string.INSTANCE), (Composer)$composer2, (int)0);
            boolean bl = focusedItem == 1;
            LanguageChromeKt.GlassPill(imageVector, string2, onNavigateToAnime, false, "A", bl, (Composer)$composer2, 0x6000 | 0x380 & $dirty >> 3, 8);
            if (isPremium2) {
                $composer2.startReplaceGroup(1175097028);
                imageVector = FileDownloadKt.getFileDownload((Icons.Rounded)Icons.Rounded.INSTANCE);
                string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), (Composer)$composer2, (int)0);
                bl = focusedItem == 2;
                LanguageChromeKt.GlassPill(imageVector, string2, onNavigateToDownloads, false, "M", bl, (Composer)$composer2, 0x6000 | 0x380 & $dirty >> 6, 8);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1175387684);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageChromeKt.TopBar$lambda$1(bl, (int)var1_1, (Function0)var2_2, (Function0)var3_3, onNavigateToDownloads, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1704943781, startOffset=3866, endOffset=5671)
    private static void GlassPill(ImageVector icon, String label, Function0<Unit> onClick, boolean iconAtEnd, String hint, boolean focused, Composer $composer, int $changed, int n) {
        int $dirty;
        block44: {
            int n2;
            int n3;
            block43: {
                block42: {
                    block41: {
                        int n4;
                        int n5;
                        block40: {
                            block39: {
                                block38: {
                                    int n6;
                                    int n7;
                                    block37: {
                                        block36: {
                                            Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
                                            Intrinsics.checkNotNullParameter((Object)label, (String)"label");
                                            Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                                            $composer = $composer.startRestartGroup(1704943781);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed((Object)icon) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changed((Object)label) ? 32 : 16;
                                            }
                                            if (($changed & 0x180) == 0) {
                                                $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
                                            }
                                            if ((n & 8) == 0) break block36;
                                            n7 = $dirty;
                                            n6 = 3072;
                                            break block37;
                                        }
                                        if (($changed & 0xC00) != 0) break block38;
                                        n7 = $dirty;
                                        n6 = $composer.changed(iconAtEnd) ? 2048 : 1024;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x10) == 0) break block39;
                                n5 = $dirty;
                                n4 = 24576;
                                break block40;
                            }
                            if (($changed & 0x6000) != 0) break block41;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)hint) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block42;
                    n3 = $dirty;
                    n2 = 196608;
                    break block43;
                }
                if (($changed & 0x30000) != 0) break block44;
                n3 = $dirty;
                n2 = $composer.changed(focused) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Modifier modifier;
            long l;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            Object object2;
            Function1 value$iv422;
            Composer $this$cache$iv;
            if ((n & 8) != 0) {
                iconAtEnd = false;
            }
            if ((n & 0x10) != 0) {
                hint = null;
            }
            if ((n & 0x20) != 0) {
                focused = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1704943781, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.GlassPill (LanguageChrome.kt:101)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)180, (int)0, null, (int)6, null)), (String)"pillRing", null, (Composer)$composer, (int)432, (int)8);
            State fill$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.22f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)180, (int)0, null, (int)6, null)), (String)"pillFill", null, (Composer)$composer, (int)432, (int)8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.06f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"pillScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = (Modifier)Modifier.Companion;
            Composer composer = $composer;
            boolean invalid$iv322 = $composer.changed((Object)scale$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv322 || it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv322 = modifier2;
                value$iv422 = arg_0 -> LanguageChromeKt.GlassPill$lambda$3$0(scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv422);
                object2 = value$iv422;
            } else {
                object2 = it$iv;
            }
            value$iv422 = (Function1)object2;
            Modifier modifier3 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)value$iv422), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)LanguageChromeKt.GlassPill$lambda$1((State<Color>)fill$delegate), null, (int)2, null), (float)(focused ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)LanguageChromeKt.GlassPill$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape()));
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier3 = invalid$iv322 = modifier3;
                MutableInteractionSource value$iv32 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv32);
                object = value$iv32;
            } else {
                object = it$iv;
            }
            value$iv422 = (MutableInteractionSource)object;
            fill$delegate = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier3, (MutableInteractionSource)value$iv422, null, (boolean)false, null, null, onClick, (int)28, null);
            float value$iv422 = Dp.constructor-impl((float)18.0f);
            float $this$cache$iv32 = hint != null ? Dp.constructor-impl((float)12.0f) : Dp.constructor-impl((float)18.0f);
            float invalid$iv322 = Dp.constructor-impl((float)10.0f);
            float value$iv32 = Dp.constructor-impl((float)10.0f);
            Modifier value$iv32 = PaddingKt.padding-qDBjuR0((Modifier)fill$delegate, (float)value$iv422, (float)invalid$iv322, (float)$this$cache$iv32, (float)value$iv32);
            fill$delegate = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical value$iv422 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Modifier $this$cache$iv32 = value$iv32;
            Arrangement.Horizontal invalid$iv322 = (Arrangement.Horizontal)value$iv422;
            value$iv32 = fill$delegate;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            verticalAlignment$iv = modifier$iv;
            fill$delegate = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            $composer$iv = ComposeUiNode.Companion.getConstructor();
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
            if (!iconAtEnd) {
                $composer2.startReplaceGroup(-312121785);
                l = Color.Companion.getWhite-0d7_KjU();
                modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
                IconKt.Icon-ww6aTOc((ImageVector)icon, null, (Modifier)modifier, (long)l, (Composer)$composer2, (int)(0xDB0 | 0xE & $dirty), (int)0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-312035295);
                $composer2.endReplaceGroup();
            }
            l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)14);
            modifier = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l, null, (long)l2, null, (FontWeight)modifier, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty >> 3), (int)27648, (int)237482);
            if (iconAtEnd) {
                $composer2.startReplaceGroup(-311886681);
                l = Color.Companion.getWhite-0d7_KjU();
                modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
                IconKt.Icon-ww6aTOc((ImageVector)icon, null, (Modifier)modifier, (long)l, (Composer)$composer2, (int)(0xDB0 | 0xE & $dirty), (int)0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-311800191);
                $composer2.endReplaceGroup();
            }
            if (hint != null) {
                $composer2.startReplaceGroup(-287151843);
                KeyCapKt.KeyCap(hint, null, 12.0f, (Composer)$composer2, 0x180 | 0xE & $dirty >> 12, 2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-311745631);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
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
            ImageVector imageVector;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageChromeKt.GlassPill$lambda$6(imageVector, (String)var1_1, (Function0)var2_2, (boolean)var3_3, hint, focused, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-801631094, startOffset=5694, endOffset=7463)
    public static final void ShortcutBar(boolean canDownload, boolean hasPrevious, boolean hasNext, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty2;
        block30: {
            int n2;
            int n3;
            block29: {
                block28: {
                    $composer = $composer.startRestartGroup(-801631094);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= $composer.changed(canDownload) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changed(hasPrevious) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty2 |= $composer.changed(hasNext) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block28;
                    n3 = $dirty2;
                    n2 = 3072;
                    break block29;
                }
                if (($changed & 0xC00) != 0) break block30;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x493) != 1170, $dirty2 & 1)) {
            Arrangement.Horizontal $composer2;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            Modifier verticalAlignment$iv;
            void $composer3;
            Arrangement.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv2;
            void verticalAlignment$iv2;
            void horizontalArrangement$iv;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-801631094, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.ShortcutBar (LanguageChrome.kt:139)");
            }
            Modifier $dirty2 = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f)))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f)))), (float)Dp.constructor-impl((float)26.0f), (float)Dp.constructor-impl((float)14.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)28.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"ATAJOS", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.6), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)0x6186186, (int)0, (int)261802);
            measurePolicy$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical compositeKeyHash$iv$iv22 = Alignment.Companion.getCenterVertically();
            void $composer$iv3 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            verticalAlignment$iv = modifier$iv;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCapIcon(KeyboardArrowLeftKt.getKeyboardArrowLeft((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE), "Izquierda", null, 14.0f, (Composer)$composer2, 3120, 4);
            KeyCapKt.KeyCapIcon(KeyboardArrowRightKt.getKeyboardArrowRight((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE), "Derecha", null, 14.0f, (Composer)$composer2, 3120, 4);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)14);
            materialized$iv$iv2 = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)"Elegir", null, (long)l, null, (long)l2, null, (FontWeight)materialized$iv$iv2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)27648, (int)237482);
            $composer$iv$iv$iv2.endNode();
            $composer2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            materialized$iv$iv2 = Alignment.Companion.getCenterVertically();
            $composer$iv3 = $composer3;
            modifier$iv = (Modifier)Modifier.Companion;
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            verticalAlignment$iv = modifier$iv;
            $composer$iv$iv2 = $composer$iv3;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv4 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCapIcon(KeyboardArrowUpKt.getKeyboardArrowUp((Icons.Rounded)Icons.Rounded.INSTANCE), "Arriba", null, 14.0f, (Composer)$composer2, 3120, 4);
            l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            l2 = TextUnitKt.getSp((int)14);
            FontWeight fontWeight = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)"Men\u00fa", null, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)27648, (int)237482);
            $composer$iv$iv$iv2.endNode();
            LanguageChromeKt.Hint(CollectionsKt.listOf((Object)"Enter"), "Reproducir", (Composer)$composer3, 54);
            if (canDownload) {
                $composer3.startReplaceGroup(-385201460);
                LanguageChromeKt.Hint(CollectionsKt.listOf((Object)"D"), "Descargar", (Composer)$composer3, 54);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(943685460);
                $composer3.endReplaceGroup();
            }
            if (hasPrevious) {
                $composer3.startReplaceGroup(-385199669);
                LanguageChromeKt.Hint(CollectionsKt.listOf((Object)"P"), "Anterior", (Composer)$composer3, 54);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(943740020);
                $composer3.endReplaceGroup();
            }
            if (hasNext) {
                $composer3.startReplaceGroup(-385198036);
                LanguageChromeKt.Hint(CollectionsKt.listOf((Object)"N"), "Siguiente", (Composer)$composer3, 54);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(943791604);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageChromeKt.ShortcutBar$lambda$1(bl, (boolean)var1_1, (boolean)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=465118800, startOffset=7486, endOffset=8228)
    public static final void EpisodeNeighbours(Integer previous, Integer next, int focusedItem, Function1<? super Integer, Unit> onNavigate, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block29: {
            int n2;
            int n3;
            block28: {
                block27: {
                    Intrinsics.checkNotNullParameter(onNavigate, (String)"onNavigate");
                    $composer = $composer.startRestartGroup(465118800);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)previous) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)next) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(focusedItem) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onNavigate) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block27;
                    n3 = $dirty;
                    n2 = 24576;
                    break block28;
                }
                if (($changed & 0x6000) != 0) break block29;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object it$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)465118800, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNeighbours (LanguageChrome.kt:173)");
            }
            if (previous == null && next == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageChromeKt.EpisodeNeighbours$lambda$0(previous, next, focusedItem, onNavigate, modifier, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            int nextIndex = previous != null ? 1 : 0;
            Modifier modifier2 = modifier;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int $changed$iv = 0x1B0 | 0xE & $dirty >> 12;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            Object localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            if (previous == null) {
                $composer2.startReplaceGroup(1244237873);
                $composer2.endReplaceGroup();
            } else {
                Object object;
                void $this$cache$iv;
                $composer2.startReplaceGroup(1244237874);
                int it2 = ((Number)previous).intValue();
                ImageVector compositeKeyHash$iv$iv2 = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                localMap$iv$iv = "Cap\u00edtulo " + it2;
                boolean bl = focusedItem == 0;
                Object object2 = compositeKeyHash$iv$iv2;
                Object object3 = localMap$iv$iv;
                compositeKeyHash$iv$iv2 = $composer2;
                boolean invalid$iv2 = ($dirty & 0x1C00) == 2048 | $composer.changed(it2);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    Object invalid$iv2 = object3;
                    it$iv = object2;
                    Function0 it2 = () -> LanguageChromeKt.EpisodeNeighbours$lambda$1$0$0$0(onNavigate, it2);
                    object2 = it$iv;
                    object3 = invalid$iv2;
                    Function0 value$iv = it2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Function0 value$iv = (Function0)object;
                LanguageChromeKt.GlassPill(object2, (String)object3, (Function0<Unit>)value$iv, false, "P", bl, (Composer)$composer2, 24576, 8);
                $composer2.endReplaceGroup();
            }
            if (next == null) {
                $composer2.startReplaceGroup(1244408404);
                $composer2.endReplaceGroup();
            } else {
                Object object;
                $composer2.startReplaceGroup(1244408405);
                int it3 = ((Number)next).intValue();
                ImageVector $this$cache$iv = ArrowForwardKt.getArrowForward((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                String invalid$iv2 = "Cap\u00edtulo " + it3;
                boolean bl = focusedItem == nextIndex;
                Object object4 = $this$cache$iv;
                String string2 = invalid$iv2;
                $this$cache$iv = $composer2;
                boolean invalid$iv22 = ($dirty & 0x1C00) == 2048 | $composer.changed(it3);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                    String string3 = string2;
                    it$iv = object4;
                    Function0 it3 = () -> LanguageChromeKt.EpisodeNeighbours$lambda$1$1$0$0(onNavigate, it3);
                    object4 = it$iv;
                    string2 = string3;
                    Function0 value$iv = it3;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Function0 function02 = (Function0)object;
                LanguageChromeKt.GlassPill(object4, string2, (Function0<Unit>)function02, true, "N", bl, (Composer)$composer2, 27648, 0);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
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
            Integer n4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageChromeKt.EpisodeNeighbours$lambda$2(n4, (Integer)var1_1, (int)var2_2, (Function1)var3_3, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2068141558, startOffset=8251, endOffset=8609)
    private static void Hint(List<String> keys, String label, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter(keys, (String)"keys");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        $composer = $composer.startRestartGroup(-2068141558);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(keys) : $composer.changedInstance(keys)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)label) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2068141558, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.Hint (LanguageChrome.kt:183)");
            }
            Object object = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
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
            $composer2.startReplaceGroup(-733628940);
            object = keys;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2 = object.next();
                object2 = (String)object2;
                KeyCapKt.KeyCap((String)object2, null, 14.0f, (Composer)$composer2, 384, 2);
            }
            $composer2.endReplaceGroup();
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)14);
            FontWeight fontWeight = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty >> 3), (int)27648, (int)237482);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            List<String> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageChromeKt.Hint$lambda$1(list, (String)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final long GlassPill$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long GlassPill$lambda$1(State<Color> $fill$delegate) {
        State<Color> state2 = $fill$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float GlassPill$lambda$2(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit TopBar$lambda$1(boolean $isPremium, int $focusedItem, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageChromeKt.TopBar($isPremium, (int)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onNavigateToDownloads, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GlassPill$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(LanguageChromeKt.GlassPill$lambda$2((State<Float>)$scale$delegate));
        var1_1.setScaleY(LanguageChromeKt.GlassPill$lambda$2((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GlassPill$lambda$6(ImageVector $icon, String $label, Function0 $onClick, boolean $iconAtEnd, String $hint, boolean $focused, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageChromeKt.GlassPill($icon, (String)var1_1, (Function0<Unit>)var2_2, (boolean)var3_3, $hint, $focused, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ShortcutBar$lambda$1(boolean $canDownload, boolean $hasPrevious, boolean $hasNext, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageChromeKt.ShortcutBar($canDownload, (boolean)var1_1, (boolean)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeNeighbours$lambda$0(Integer $previous, Integer $next, int $focusedItem, Function1 $onNavigate, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageChromeKt.EpisodeNeighbours($previous, (Integer)var1_1, (int)var2_2, (Function1<? super Integer, Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeNeighbours$lambda$1$0$0$0(Function1 $onNavigate, int $it) {
        void var1_1;
        $onNavigate.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeNeighbours$lambda$1$1$0$0(Function1 $onNavigate, int $it) {
        void var1_1;
        $onNavigate.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeNeighbours$lambda$2(Integer $previous, Integer $next, int $focusedItem, Function1 $onNavigate, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageChromeKt.EpisodeNeighbours($previous, (Integer)var1_1, (int)var2_2, (Function1<? super Integer, Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Hint$lambda$1(List $keys, String $label, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        LanguageChromeKt.Hint($keys, (String)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }
}

