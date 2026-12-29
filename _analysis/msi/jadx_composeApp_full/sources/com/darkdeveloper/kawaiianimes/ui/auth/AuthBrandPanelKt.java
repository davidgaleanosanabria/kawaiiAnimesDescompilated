package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.core.AnimationSpecKt;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Iterator;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AuthBrandPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthBrandPanelKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\f\u001a'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0007H\u0003b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\u0013\u001a\u0014\u0010\u0014\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0003b\u0002\b\r¢\u0006\u0002\u0010\u001a\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"PanelBase", "Landroidx/compose/ui/graphics/Color;", "J", "GLOW_CYCLE_MS", "", "Perks", "", "Lcom/darkdeveloper/kawaiianimes/ui/auth/Perk;", "AuthBrandPanel", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PerkRow", "perk", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/Perk;Landroidx/compose/runtime/Composer;I)V", "drawGlow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "phase", "", "rememberLogo", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAuthBrandPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthBrandPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthBrandPanelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1047#2,6:126\n1047#2,3:308\n1050#2,3:312\n70#3:132\n68#3,8:133\n77#3:208\n70#3:244\n68#3,8:245\n77#3:279\n81#4,6:141\n88#4,6:156\n81#4,6:174\n88#4,6:189\n96#4:203\n96#4:207\n81#4,6:221\n88#4,6:236\n81#4,6:253\n88#4,6:268\n96#4:278\n96#4:282\n402#5,9:147\n411#5:162\n402#5,9:180\n411#5:195\n412#5,2:201\n412#5,2:205\n402#5,9:227\n411#5:242\n402#5,9:259\n411#5:274\n412#5,2:276\n412#5,2:280\n142#6:163\n142#6:164\n142#6:196\n142#6:197\n142#6:198\n142#6:209\n142#6:243\n142#6:275\n87#7:165\n85#7,8:166\n94#7:204\n2199#8,2:199\n99#9:210\n95#9,10:211\n106#9:283\n57#10:284\n61#10:287\n57#10:293\n57#10:296\n61#10:299\n57#10:305\n60#11:285\n70#11:288\n53#11,3:290\n60#11:294\n60#11:297\n70#11:300\n53#11,3:302\n60#11:306\n23#12:286\n23#12:295\n23#12:298\n23#12:307\n30#13:289\n30#13:301\n1#14:311\n*S KotlinDebug\n*F\n+ 1 AuthBrandPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthBrandPanelKt\n*L\n70#1:126,6\n120#1:308,3\n120#1:312,3\n67#1:132\n67#1:133,8\n67#1:208\n92#1:244\n92#1:245,8\n92#1:279\n67#1:141,6\n67#1:156,6\n73#1:174,6\n73#1:189,6\n73#1:203\n67#1:207\n91#1:221,6\n91#1:236,6\n92#1:253,6\n92#1:268,6\n92#1:278\n91#1:282\n67#1:147,9\n67#1:162\n73#1:180,9\n73#1:195\n73#1:201,2\n67#1:205,2\n91#1:227,9\n91#1:242\n92#1:259,9\n92#1:274\n92#1:276,2\n91#1:280,2\n74#1:163\n75#1:164\n78#1:196\n80#1:197\n83#1:198\n91#1:209\n93#1:243\n96#1:275\n73#1:165\n73#1:166,8\n73#1:204\n84#1:199,2\n91#1:210\n91#1:211,10\n91#1:283\n106#1:284\n106#1:287\n107#1:293\n113#1:296\n113#1:299\n114#1:305\n106#1:285\n106#1:288\n106#1:290,3\n107#1:294\n113#1:297\n113#1:300\n113#1:302,3\n114#1:306\n106#1:286\n107#1:295\n113#1:298\n114#1:307\n106#1:289\n113#1:301\n*E\n"})
public final class AuthBrandPanelKt {
    private static final int GLOW_CYCLE_MS = 20000;
    private static final long PanelBase = ColorKt.Color(4278848015L);
    private static final List<Perk> Perks = CollectionsKt.listOf(new Perk[]{new Perk(SyncKt.getSync(Icons.Rounded.INSTANCE), "Tus listas y tu progreso, sincronizados"), new Perk(PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE), "Retoma justo donde lo dejaste"), new Perk(DownloadKt.getDownload(Icons.Rounded.INSTANCE), "Descarga y mira sin conexión")});

    private static final Unit AuthBrandPanel$lambda$2(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        AuthBrandPanel($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PerkRow$lambda$1(Perk $perk, int $$changed, Composer $composer, int $force) {
        PerkRow($perk, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:32:0x015b  */
    /* JADX WARN: Code duplicated, block: B:35:0x016f  */
    /* JADX WARN: Code duplicated, block: B:36:0x017b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0255  */
    /* JADX WARN: Code duplicated, block: B:42:0x0269  */
    /* JADX WARN: Code duplicated, block: B:43:0x0275  */
    /* JADX WARN: Code duplicated, block: B:46:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x03d6 A[LOOP:0: B:49:0x03cc->B:51:0x03d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x040d  */
    /* JADX WARN: Code duplicated, block: B:58:0x041d  */
    /* JADX WARN: Code duplicated, block: B:61:0x042c A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1643476249, startOffset = 2454, endOffset = 3697)
    @Composable
    public static final void AuthBrandPanel(Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State phase;
        ImageBitmap logo;
        Modifier modifier2;
        boolean invalid$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Iterator<T> it;
        Composer $composer2 = $composer.startRestartGroup(-1643476249);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if (($dirty & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1643476249, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthBrandPanel (AuthBrandPanel.kt:57)");
                }
                phase = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("authGlow", $composer2, 6, 0), 0.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(GLOW_CYCLE_MS, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "authGlowPhase", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                logo = rememberLogo($composer2, 0);
                modifier2 = BackgroundKt.background-bw27NRU$default(modifier, PanelBase, (Shape) null, 2, (Object) null);
                invalid$iv = $composer2.changed(phase);
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return AuthBrandPanel$lambda$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv = DrawModifierKt.drawBehind(modifier2, (Function1) obj);
                Alignment contentAlignment$iv = Alignment.Companion.getCenterStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(80.0f), 0.0f, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                if (logo == null) {
                    $composer2.startReplaceGroup(-2038144051);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-2038144050);
                    ImageKt.Image-5h-nEew(logo, (String) null, ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(80.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22.0f))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, $composer2, 48, 248);
                    $composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk("Kawaii Animes", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(46), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                TextKt.Text-Nvy7gAk("Todo tu anime, sin interrupciones.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), $composer2, 6);
                $composer2.startReplaceGroup(-1866847326);
                it = Perks.iterator();
                while (it.hasNext()) {
                    PerkRow((Perk) it.next(), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return AuthBrandPanel$lambda$2(r1, r2, r3, v3, v4);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($dirty & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 1) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1643476249, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthBrandPanel (AuthBrandPanel.kt:57)");
            }
            phase = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("authGlow", $composer2, 6, 0), 0.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(GLOW_CYCLE_MS, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "authGlowPhase", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
            logo = rememberLogo($composer2, 0);
            modifier2 = BackgroundKt.background-bw27NRU$default(modifier, PanelBase, (Shape) null, 2, (Object) null);
            invalid$iv = $composer2.changed(phase);
            Object it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv2 = (v1) -> {
                    return AuthBrandPanel$lambda$0$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                Object value$iv3 = (v1) -> {
                    return AuthBrandPanel$lambda$0$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            }
            Modifier modifier$iv3 = DrawModifierKt.drawBehind(modifier2, (Function1) obj);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenterStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(80.0f), 0.0f, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            if (logo == null) {
                $composer2.startReplaceGroup(-2038144051);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-2038144050);
                ImageKt.Image-5h-nEew(logo, (String) null, ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(80.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22.0f))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, $composer2, 48, 248);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Kawaii Animes", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(46), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk("Todo tu anime, sin interrupciones.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), $composer2, 6);
            $composer2.startReplaceGroup(-1866847326);
            it = Perks.iterator();
            while (it.hasNext()) {
                PerkRow((Perk) it.next(), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return AuthBrandPanel$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1999261477, startOffset = 3719, endOffset = 4295)
    @Composable
    private static final void PerkRow(Perk perk, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1999261477);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(perk) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1999261477, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PerkRow (AuthBrandPanel.kt:89)");
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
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
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(38.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(perk.getIcon(), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504, 0);
            $composer2.endNode();
            TextKt.Text-Nvy7gAk(perk.getText(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return PerkRow$lambda$1(r1, r2, v2, v3);
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void drawGlow(DrawScope $this$drawGlow, float f) {
        Brush.Companion companion = Brush.Companion;
        DesktopColors desktopColors = DesktopColors.INSTANCE;
        List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(DesktopColors.m960getBrand0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        $this$drawGlow.getSize-NH-jbRc();
        float x$iv = Float.intBitsToFloat((int) (0 >> 32)) * (0.18f + (0.16f * f));
        float y$iv = Float.intBitsToFloat((int) $this$drawGlow.getSize-NH-jbRc()) * (0.22f + (0.12f * f));
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        $this$drawGlow.getSize-NH-jbRc();
        DrawScope.drawRect-AsUm42w$default($this$drawGlow, Brush.Companion.radialGradient-P_Vx-Ks$default(companion, listListOf, j, Float.intBitsToFloat((int) (f >> 32)) * 0.8f, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        Brush.Companion companion2 = Brush.Companion;
        DesktopColors desktopColors2 = DesktopColors.INSTANCE;
        List listListOf2 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(DesktopColors.m961getViolet0d7_KjU(), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        $this$drawGlow.getSize-NH-jbRc();
        float x$iv2 = Float.intBitsToFloat((int) (0 >> 32)) * (0.86f - (0.22f * f));
        float y$iv2 = Float.intBitsToFloat((int) $this$drawGlow.getSize-NH-jbRc()) * (0.88f - (0.12f * f));
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        long j2 = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        $this$drawGlow.getSize-NH-jbRc();
        DrawScope.drawRect-AsUm42w$default($this$drawGlow, Brush.Companion.radialGradient-P_Vx-Ks$default(companion2, listListOf2, j2, Float.intBitsToFloat((int) (f >> 32)) * 0.75f, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
    }

    @FunctionKeyMeta(key = -144499095, startOffset = 4943, endOffset = 5157)
    @Composable
    private static final ImageBitmap rememberLogo(Composer $composer, int $changed) {
        Object it$iv;
        Object obj;
        ImageBitmap imageBitmap;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-144499095, 0, -1, "com.darkdeveloper.kawaiianimes.ui.auth.rememberLogo (AuthBrandPanel.kt:119)");
        }
        Object objRememberedValue = $composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            try {
                Result.Companion companion = Result.Companion;
                InputStream resourceAsStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("icon.png");
                if (resourceAsStream != null) {
                    InputStream inputStream = resourceAsStream;
                    try {
                        BufferedImage bufferedImage = ImageIO.read(inputStream);
                        Intrinsics.checkNotNullExpressionValue(bufferedImage, "read(...)");
                        ImageBitmap composeImageBitmap = DesktopImageConverters_desktopKt.toComposeImageBitmap(bufferedImage);
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        imageBitmap = composeImageBitmap;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        throw th;
                    }
                } else {
                    imageBitmap = null;
                }
                it$iv = Result.constructor-impl(imageBitmap);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                it$iv = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Object value$iv = (ImageBitmap) (Result.isFailure-impl(it$iv) ? null : it$iv);
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = objRememberedValue;
        }
        return (ImageBitmap) obj;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [float, long] */
    private static final Unit AuthBrandPanel$lambda$0$0(State $phase, DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        ?? FloatValue = ((Number) $phase.getValue()).floatValue();
        Brush.Companion companion = Brush.Companion;
        DesktopColors desktopColors = DesktopColors.INSTANCE;
        List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(DesktopColors.m960getBrand0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        $this$drawBehind.getSize-NH-jbRc();
        long j = Offset.constructor-impl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (0 >> 32)) * (0.18f + (0.16f * FloatValue)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) $this$drawBehind.getSize-NH-jbRc()) * (0.22f + (0.12f * FloatValue)))) & 4294967295L));
        $this$drawBehind.getSize-NH-jbRc();
        DrawScope.drawRect-AsUm42w$default($this$drawBehind, Brush.Companion.radialGradient-P_Vx-Ks$default(companion, listListOf, j, Float.intBitsToFloat((int) (FloatValue >> 32)) * 0.8f, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        Brush.Companion companion2 = Brush.Companion;
        DesktopColors desktopColors2 = DesktopColors.INSTANCE;
        List listListOf2 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(DesktopColors.m961getViolet0d7_KjU(), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        $this$drawBehind.getSize-NH-jbRc();
        long j2 = Offset.constructor-impl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (0 >> 32)) * (0.86f - (0.22f * FloatValue)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) $this$drawBehind.getSize-NH-jbRc()) * (0.88f - (0.12f * FloatValue)))) & 4294967295L));
        $this$drawBehind.getSize-NH-jbRc();
        DrawScope.drawRect-AsUm42w$default($this$drawBehind, Brush.Companion.radialGradient-P_Vx-Ks$default(companion2, listListOf2, j2, Float.intBitsToFloat((int) (FloatValue >> 32)) * 0.75f, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        return Unit.INSTANCE;
    }
}
