/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.DurationBasedAnimationSpec
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.InfiniteRepeatableSpec
 *  androidx.compose.animation.core.InfiniteTransition
 *  androidx.compose.animation.core.InfiniteTransitionKt
 *  androidx.compose.animation.core.RepeatMode
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ImageKt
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
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material.icons.rounded.PlayCircleKt
 *  androidx.compose.material.icons.rounded.SyncKt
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
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
 *  androidx.compose.ui.graphics.ImageBitmap
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.PlayCircleKt;
import androidx.compose.material.icons.rounded.SyncKt;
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
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.auth.Perk;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.InputStream;
import java.util.List;
import javax.imageio.ImageIO;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\f\u001a'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0007H\u0003b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\u0013\u001a\u0014\u0010\u0014\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0003b\u0002\b\r\u00a2\u0006\u0002\u0010\u001a\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"PanelBase", "Landroidx/compose/ui/graphics/Color;", "J", "GLOW_CYCLE_MS", "", "Perks", "", "Lcom/darkdeveloper/kawaiianimes/ui/auth/Perk;", "AuthBrandPanel", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PerkRow", "perk", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/Perk;Landroidx/compose/runtime/Composer;I)V", "drawGlow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "phase", "", "rememberLogo", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAuthBrandPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthBrandPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthBrandPanelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1047#2,6:126\n1047#2,3:308\n1050#2,3:312\n70#3:132\n68#3,8:133\n77#3:208\n70#3:244\n68#3,8:245\n77#3:279\n81#4,6:141\n88#4,6:156\n81#4,6:174\n88#4,6:189\n96#4:203\n96#4:207\n81#4,6:221\n88#4,6:236\n81#4,6:253\n88#4,6:268\n96#4:278\n96#4:282\n402#5,9:147\n411#5:162\n402#5,9:180\n411#5:195\n412#5,2:201\n412#5,2:205\n402#5,9:227\n411#5:242\n402#5,9:259\n411#5:274\n412#5,2:276\n412#5,2:280\n142#6:163\n142#6:164\n142#6:196\n142#6:197\n142#6:198\n142#6:209\n142#6:243\n142#6:275\n87#7:165\n85#7,8:166\n94#7:204\n2199#8,2:199\n99#9:210\n95#9,10:211\n106#9:283\n57#10:284\n61#10:287\n57#10:293\n57#10:296\n61#10:299\n57#10:305\n60#11:285\n70#11:288\n53#11,3:290\n60#11:294\n60#11:297\n70#11:300\n53#11,3:302\n60#11:306\n23#12:286\n23#12:295\n23#12:298\n23#12:307\n30#13:289\n30#13:301\n1#14:311\n*S KotlinDebug\n*F\n+ 1 AuthBrandPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthBrandPanelKt\n*L\n70#1:126,6\n120#1:308,3\n120#1:312,3\n67#1:132\n67#1:133,8\n67#1:208\n92#1:244\n92#1:245,8\n92#1:279\n67#1:141,6\n67#1:156,6\n73#1:174,6\n73#1:189,6\n73#1:203\n67#1:207\n91#1:221,6\n91#1:236,6\n92#1:253,6\n92#1:268,6\n92#1:278\n91#1:282\n67#1:147,9\n67#1:162\n73#1:180,9\n73#1:195\n73#1:201,2\n67#1:205,2\n91#1:227,9\n91#1:242\n92#1:259,9\n92#1:274\n92#1:276,2\n91#1:280,2\n74#1:163\n75#1:164\n78#1:196\n80#1:197\n83#1:198\n91#1:209\n93#1:243\n96#1:275\n73#1:165\n73#1:166,8\n73#1:204\n84#1:199,2\n91#1:210\n91#1:211,10\n91#1:283\n106#1:284\n106#1:287\n107#1:293\n113#1:296\n113#1:299\n114#1:305\n106#1:285\n106#1:288\n106#1:290,3\n107#1:294\n113#1:297\n113#1:300\n113#1:302,3\n114#1:306\n106#1:286\n107#1:295\n113#1:298\n114#1:307\n106#1:289\n113#1:301\n*E\n"})
public final class AuthBrandPanelKt {
    private static final long PanelBase = ColorKt.Color((long)0xFF0A0A0FL);
    private static final int GLOW_CYCLE_MS = 20000;
    private static final List<Perk> Perks;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1643476249, startOffset=2454, endOffset=3697)
    public static final void AuthBrandPanel(Modifier modifier, Composer $composer, int $changed, int n) {
        void var1_1;
        int $dirty2;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    $composer = $composer.startRestartGroup(-1643476249);
                    $dirty2 = $changed;
                    if ((n & 1) == 0) break block21;
                    n3 = $dirty2;
                    n2 = 6;
                    break block22;
                }
                if (($changed & 6) != 0) break block23;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 4 : 2;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            Object object;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            void $composer2;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            Object object2;
            Function1 value$iv;
            Alignment $this$cache$iv;
            if ((n & 1) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1643476249, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.AuthBrandPanel (AuthBrandPanel.kt:57)");
            }
            InfiniteTransition $dirty2 = InfiniteTransitionKt.rememberInfiniteTransition((String)"authGlow", (Composer)$composer, (int)6, (int)0);
            State phase = InfiniteTransitionKt.animateFloat((InfiniteTransition)$dirty2, (float)0.0f, (float)1.0f, (InfiniteRepeatableSpec)AnimationSpecKt.infiniteRepeatable-9IiC70o$default((DurationBasedAnimationSpec)((DurationBasedAnimationSpec)AnimationSpecKt.tween$default((int)20000, (int)0, (Easing)EasingKt.getLinearEasing(), (int)2, null)), (RepeatMode)RepeatMode.Reverse, (long)0L, (int)4, null), (String)"authGlowPhase", (Composer)$composer, (int)(0x61B0 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9), (int)0);
            ImageBitmap logo = AuthBrandPanelKt.rememberLogo($composer, 0);
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)modifier, (long)PanelBase, null, (int)2, null);
            Object object3 = $composer;
            boolean invalid$iv = $composer.changed((Object)phase);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                value$iv = arg_0 -> AuthBrandPanelKt.AuthBrandPanel$lambda$0$0(phase, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            value$iv = (Function1)object2;
            value$iv = DrawModifierKt.drawBehind((Modifier)modifier2, (Function1)value$iv);
            $this$cache$iv = Alignment.Companion.getCenterStart();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)80.0f), (float)0.0f, (int)2, null);
            Arrangement.Vertical compositeKeyHash$iv$iv22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            void $composer$iv3 = $composer2;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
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
                void factory$iv$iv$iv;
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
            $composer$iv2 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (logo == null) {
                $composer2.startReplaceGroup(-2038144051);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-2038144050);
                object = logo;
                ImageKt.Image-5h-nEew((ImageBitmap)object, null, (Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)80.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)22.0f)))), null, null, (float)0.0f, null, (int)0, (Composer)$composer2, (int)48, (int)248);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)"Kawaii Animes", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)46), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)"Todo tu anime, sin interrupciones.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.72f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)18), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f)), (Composer)$composer2, (int)6);
            $composer2.startReplaceGroup(-1866847326);
            object = Perks;
            object = object.iterator();
            while (object.hasNext()) {
                object3 = object.next();
                object3 = (Perk)object3;
                AuthBrandPanelKt.PerkRow((Perk)object3, (Composer)$composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Modifier modifier3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthBrandPanelKt.AuthBrandPanel$lambda$2(modifier3, (int)var2_2, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1999261477, startOffset=3719, endOffset=4295)
    private static final void PerkRow(Perk perk, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-1999261477);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)perk) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_4;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1999261477, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PerkRow (AuthBrandPanel.kt:89)");
            }
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)38.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getCenter();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
                void factory$iv$iv$iv;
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
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImageVector imageVector = perk.getIcon();
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier, (long)l, (Composer)$composer2, (int)3504, (int)0);
            $composer$iv$iv$iv2.endNode();
            TextKt.Text-Nvy7gAk((String)perk.getText(), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)15), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)var3_4, (int)1597824, (int)0, (int)262058);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Perk perk2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthBrandPanelKt.PerkRow$lambda$1(perk2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawGlow(DrawScope $this$drawGlow, float phase) {
        DrawScope drawScope;
        long l;
        void var3_23;
        void var2_8;
        void var1_1;
        void val1$iv$iv322;
        void x$iv322;
        long l2;
        long l3;
        Object[] objectArray = new Color[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        long l4 = l3 = $this$drawGlow.getSize-NH-jbRc();
        int n = (int)(l3 >> 32);
        float f = Float.intBitsToFloat(n) * (0.18f + 0.16f * phase);
        long l5 = l2 = $this$drawGlow.getSize-NH-jbRc();
        int n2 = (int)l2;
        float y$iv = Float.intBitsToFloat(n2) * (0.22f + 0.12f * phase);
        void var5_11 = x$iv322;
        float val2$iv$iv22 = y$iv;
        long v1$iv$iv22 = Float.floatToRawIntBits((float)val1$iv$iv322);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv22);
        long val1$iv$iv322 = x$iv322 = $this$drawGlow.getSize-NH-jbRc();
        int v1$iv$iv22 = (int)(x$iv322 >> 32);
        DrawScope.drawRect-AsUm42w$default((DrawScope)$this$drawGlow, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)Offset.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)(Float.intBitsToFloat(v1$iv$iv22) * 0.8f), (int)0, (int)8, null), (long)0L, (long)0L, (float)0.0f, null, null, (int)0, (int)126, null);
        Object[] objectArray3 = new Color[2];
        Object[] x$iv322 = objectArray3;
        objectArray3[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getViolet-0d7_KjU(), (float)0.28f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        x$iv322[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        val1$iv$iv322 = x$iv322 = $this$drawGlow.getSize-NH-jbRc();
        v1$iv$iv22 = (int)(x$iv322 >> 32);
        float x$iv322 = Float.intBitsToFloat(v1$iv$iv22) * (0.86f - 0.22f * phase);
        long val2$iv$iv22 = y$iv = $this$drawGlow.getSize-NH-jbRc();
        n2 = (int)y$iv;
        y$iv = Float.intBitsToFloat(n2) * (0.88f - 0.12f * var1_1);
        void val1$iv$iv322 = var2_8;
        void val2$iv$iv = var3_23;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv322);
        v2$iv$iv = Float.floatToRawIntBits((float)val2$iv$iv);
        long l6 = l = drawScope.getSize-NH-jbRc();
        int n3 = (int)(l >> 32);
        DrawScope.drawRect-AsUm42w$default((DrawScope)$this$drawGlow, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])x$iv322), (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)(Float.intBitsToFloat(n3) * 0.75f), (int)0, (int)8, null), (long)0L, (long)0L, (float)0.0f, null, null, (int)0, (int)126, null);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-144499095, startOffset=4943, endOffset=5157)
    private static final ImageBitmap rememberLogo(Composer $composer, int $changed) {
        void v4;
        Composer composer;
        block10: {
            void var1_2;
            block7: {
                Composer $this$cache$iv;
                Object it$iv2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-144499095, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.rememberLogo (AuthBrandPanel.kt:119)");
                }
                if ((it$iv2 = ($this$cache$iv = $composer).rememberedValue()) != Composer.Companion.getEmpty()) break block7;
                try {
                    InputStream inputStream;
                    block9: {
                        block8: {
                            InputStream inputStream2;
                            InputStream inputStream3 = Thread.currentThread().getContextClassLoader().getResourceAsStream("icon.png");
                            if (inputStream3 == null) break block8;
                            it$iv2 = inputStream3;
                            Throwable throwable = null;
                            try {
                                inputStream2 = (InputStream)it$iv2;
                                BufferedImage bufferedImage = ImageIO.read(inputStream2);
                                Intrinsics.checkNotNullExpressionValue((Object)bufferedImage, (String)"read(...)");
                                inputStream2 = DesktopImageConverters_desktopKt.toComposeImageBitmap((BufferedImage)bufferedImage);
                            }
                            catch (Throwable throwable2) {
                                try {
                                    Throwable throwable3 = throwable2;
                                    throwable = throwable2;
                                    throw throwable3;
                                }
                                catch (Throwable throwable4) {
                                    CloseableKt.closeFinally((Closeable)it$iv2, (Throwable)throwable);
                                    throw throwable4;
                                }
                            }
                            CloseableKt.closeFinally((Closeable)it$iv2, null);
                            inputStream = inputStream2;
                            break block9;
                        }
                        inputStream = null;
                    }
                    it$iv2 = Result.constructor-impl(inputStream);
                }
                catch (Throwable it$iv2) {
                    it$iv2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)it$iv2));
                }
                ImageBitmap value$iv = (ImageBitmap)(Result.isFailure-impl((Object)it$iv2) ? null : it$iv2);
                composer.updateRememberedValue((Object)value$iv);
                v4 = var1_2;
                break block10;
            }
            v4 = var1_2;
        }
        ImageBitmap imageBitmap = (ImageBitmap)v4;
        composer = imageBitmap;
        composer = imageBitmap;
        return imageBitmap;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthBrandPanel$lambda$0$0(State $phase, DrawScope $this$drawBehind) {
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)$this$drawBehind, (String)"$this$drawBehind");
        float f = ((Number)state2.getValue()).floatValue();
        state2 = var1_1;
        Object[] objectArray = new Color[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        long l7 = l6 = state2.getSize-NH-jbRc();
        int n = (int)(l6 >> 32);
        float f2 = Float.intBitsToFloat(n) * (0.18f + 0.16f * f);
        long l8 = l5 = state2.getSize-NH-jbRc();
        int n2 = (int)l5;
        float f3 = Float.intBitsToFloat(n2) * (0.22f + 0.12f * f);
        float f4 = f2;
        float f5 = f3;
        long l9 = Float.floatToRawIntBits(f4);
        long l10 = Float.floatToRawIntBits(f5);
        long l11 = l4 = state2.getSize-NH-jbRc();
        int n3 = (int)(l4 >> 32);
        DrawScope.drawRect-AsUm42w$default((DrawScope)state2, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)Offset.constructor-impl((long)(l9 << 32 | l10 & 0xFFFFFFFFL)), (float)(Float.intBitsToFloat(n3) * 0.8f), (int)0, (int)8, null), (long)0L, (long)0L, (float)0.0f, null, null, (int)0, (int)126, null);
        Object[] objectArray3 = new Color[2];
        Object[] objectArray4 = objectArray3;
        objectArray3[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getViolet-0d7_KjU(), (float)0.28f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray4[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        l11 = l3 = state2.getSize-NH-jbRc();
        n3 = (int)(l3 >> 32);
        float f6 = Float.intBitsToFloat(n3) * (0.86f - 0.22f * f);
        long l12 = l2 = state2.getSize-NH-jbRc();
        n2 = (int)l2;
        float f7 = Float.intBitsToFloat(n2) * (0.88f - 0.12f * f);
        float f8 = f6;
        float f9 = f7;
        long l13 = Float.floatToRawIntBits(f8);
        l10 = Float.floatToRawIntBits(f9);
        long l14 = l = state2.getSize-NH-jbRc();
        int n4 = (int)(l >> 32);
        DrawScope.drawRect-AsUm42w$default((DrawScope)state2, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray4), (long)Offset.constructor-impl((long)(l13 << 32 | l10 & 0xFFFFFFFFL)), (float)(Float.intBitsToFloat(n4) * 0.75f), (int)0, (int)8, null), (long)0L, (long)0L, (float)0.0f, null, null, (int)0, (int)126, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthBrandPanel$lambda$2(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        void var3_3;
        AuthBrandPanelKt.AuthBrandPanel($modifier, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)), (int)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PerkRow$lambda$1(Perk $perk, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AuthBrandPanelKt.PerkRow($perk, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    static {
        Object[] objectArray = new Perk[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new Perk(SyncKt.getSync((Icons.Rounded)Icons.Rounded.INSTANCE), "Tus listas y tu progreso, sincronizados");
        objectArray2[1] = new Perk(PlayCircleKt.getPlayCircle((Icons.Rounded)Icons.Rounded.INSTANCE), "Retoma justo donde lo dejaste");
        objectArray2[2] = new Perk(DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE), "Descarga y mira sin conexi\u00f3n");
        Perks = CollectionsKt.listOf((Object[])objectArray2);
    }
}

