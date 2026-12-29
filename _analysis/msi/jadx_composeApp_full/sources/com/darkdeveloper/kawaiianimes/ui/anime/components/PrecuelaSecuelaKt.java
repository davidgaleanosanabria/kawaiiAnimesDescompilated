package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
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
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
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
import coil3.compose.SingletonSubcomposeAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PrecuelaSecuela.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/PrecuelaSecuelaKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001aQ\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"PrecuelaSecuela", "", "prequel", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "sequel", "onAnimeClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PreSecuelaItem", "anime", "onClick", "Lkotlin/Function0;", "title", "", "color", "Landroidx/compose/ui/graphics/Color;", "PreSecuelaItem-yrwZFoE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPrecuelaSecuela.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrecuelaSecuela.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/PrecuelaSecuelaKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,152:1\n142#2:153\n142#2:270\n142#2:281\n142#2:320\n142#2:321\n142#2:356\n142#2:365\n99#3,6:154\n106#3:280\n81#4,6:160\n88#4,6:175\n81#4,6:191\n88#4,6:206\n96#4:221\n81#4,6:232\n88#4,6:247\n96#4:262\n96#4:279\n81#4,6:291\n88#4,6:306\n81#4,6:328\n88#4,6:343\n96#4:359\n96#4:363\n402#5,9:166\n411#5:181\n402#5,9:197\n411#5:212\n412#5,2:219\n402#5,9:238\n411#5:253\n412#5,2:260\n412#5,2:277\n402#5,9:297\n411#5:312\n402#5,9:334\n411#5:349\n412#5,2:357\n412#5,2:361\n70#6:182\n68#6,8:183\n77#6:222\n70#6:223\n68#6,8:224\n77#6:263\n70#6:282\n68#6,8:283\n77#6:364\n1047#7,6:213\n1047#7,6:254\n1047#7,6:264\n1047#7,6:271\n1047#7,6:314\n1047#7,6:350\n1#8:313\n87#9,6:322\n94#9:360\n61#10:366\n57#10:373\n61#10:376\n70#11:367\n53#11,3:370\n60#11:374\n70#11:377\n53#11,3:379\n23#12:368\n23#12:375\n30#13:369\n30#13:378\n*S KotlinDebug\n*F\n+ 1 PrecuelaSecuela.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/PrecuelaSecuelaKt\n*L\n54#1:153\n83#1:270\n108#1:281\n120#1:320\n129#1:321\n147#1:356\n139#1:365\n49#1:154,6\n49#1:280\n49#1:160,6\n49#1:175,6\n58#1:191,6\n58#1:206,6\n58#1:221\n67#1:232,6\n67#1:247,6\n67#1:262\n49#1:279\n103#1:291,6\n103#1:306,6\n124#1:328,6\n124#1:343,6\n124#1:359\n103#1:363\n49#1:166,9\n49#1:181\n58#1:197,9\n58#1:212\n58#1:219,2\n67#1:238,9\n67#1:253\n67#1:260,2\n49#1:277,2\n103#1:297,9\n103#1:312\n124#1:334,9\n124#1:349\n124#1:357,2\n103#1:361,2\n58#1:182\n58#1:183,8\n58#1:222\n67#1:223\n67#1:224,8\n67#1:263\n103#1:282\n103#1:283,8\n103#1:364\n61#1:213,6\n70#1:254,6\n78#1:264,6\n86#1:271,6\n118#1:314,6\n138#1:350,6\n124#1:322,6\n124#1:360\n142#1:366\n143#1:373\n143#1:376\n142#1:367\n142#1:370,3\n143#1:374\n143#1:377\n143#1:379,3\n142#1:368\n143#1:375\n142#1:369\n143#1:378\n*E\n"})
public final class PrecuelaSecuelaKt {
    private static final Unit PrecuelaSecuela$lambda$0(Anime $prequel, Anime $sequel, Function1 $onAnimeClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        PrecuelaSecuela($prequel, $sequel, $onAnimeClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PrecuelaSecuela$lambda$2(Anime $prequel, Anime $sequel, Function1 $onAnimeClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        PrecuelaSecuela($prequel, $sequel, $onAnimeClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PreSecuelaItem_yrwZFoE$lambda$1(Anime $anime, Function0 $onClick, Modifier $modifier, String $title, long $color, int $$changed, int $$default, Composer $composer, int $force) {
        m781PreSecuelaItemyrwZFoE($anime, $onClick, $modifier, $title, $color, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:128:0x0569  */
    /* JADX WARN: Code duplicated, block: B:130:0x056d  */
    /* JADX WARN: Code duplicated, block: B:169:0x06de  */
    /* JADX WARN: Code duplicated, block: B:173:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:176:0x0710  */
    /* JADX WARN: Code duplicated, block: B:179:0x0724 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01df  */
    /* JADX WARN: Code duplicated, block: B:98:0x03d2  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 178754828, startOffset = 1637, endOffset = 3463)
    @Composable
    private static void PrecuelaSecuela(Anime prequel, Anime sequel, Function1<? super Anime, Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Composer $composer2 = $composer.startRestartGroup(178754828);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(prequel) : $composer2.changedInstance(prequel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(sequel) : $composer2.changedInstance(sequel) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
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
                    ComposerKt.traceEventStart(178754828, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.PrecuelaSecuela (PrecuelaSecuela.kt:45)");
                }
                if (prequel == null || sequel != null) {
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal center = Arrangement.INSTANCE.getCenter();
                    Modifier modifier$iv = ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(15));
                    Arrangement.Horizontal horizontalArrangement$iv = center;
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
                    if (prequel != null || sequel != null) {
                        if (sequel != null || prequel != null) {
                            if (prequel != null || sequel == null) {
                                $composer2.startReplaceGroup(-1514618886);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(-1515145514);
                                Anime anime = prequel;
                                boolean invalid$iv = (($dirty & 896) == 256) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(prequel)));
                                Object it$iv = $composer2.rememberedValue();
                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = () -> {
                                        return PrecuelaSecuela$lambda$1$2$0(r0, r1);
                                    };
                                    anime = anime;
                                    $composer2.updateRememberedValue(value$iv);
                                    obj = value$iv;
                                } else {
                                    obj = it$iv;
                                }
                                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                long j = Color.Companion.getCyan-0d7_KjU();
                                int i4 = Anime.$stable;
                                m781PreSecuelaItemyrwZFoE(anime, (Function0) obj, modifierWeight$default, "PRECUELA", j, $composer2, 27648 | (14 & $dirty), 0);
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9.0f)), $composer2, 6);
                                Anime anime2 = sequel;
                                boolean invalid$iv2 = (($dirty & 896) == 256) | (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(sequel)));
                                Object it$iv2 = $composer2.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = () -> {
                                        return PrecuelaSecuela$lambda$1$3$0(r0, r1);
                                    };
                                    anime2 = anime2;
                                    $composer2.updateRememberedValue(value$iv2);
                                    obj2 = value$iv2;
                                } else {
                                    obj2 = it$iv2;
                                }
                                Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                long j2 = Color.Companion.getMagenta-0d7_KjU();
                                int i5 = Anime.$stable;
                                m781PreSecuelaItemyrwZFoE(anime2, (Function0) obj2, modifierWeight$default2, "SECUELA", j2, $composer2, 27648 | (14 & ($dirty >> 3)), 0);
                                $composer2.endReplaceGroup();
                            }
                        } else {
                            $composer2.startReplaceGroup(-1515537726);
                            Modifier modifier$iv2 = SizeKt.fillMaxWidth(Modifier.Companion, 0.7f);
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
                            Anime anime3 = sequel;
                            boolean invalid$iv3 = (($dirty & 896) == 256) | (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(sequel)));
                            Object it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = () -> {
                                    return PrecuelaSecuela$lambda$1$1$0$0(r0, r1);
                                };
                                anime3 = anime3;
                                $composer2.updateRememberedValue(value$iv3);
                                obj3 = value$iv3;
                            } else {
                                obj3 = it$iv3;
                            }
                            long j3 = Color.Companion.getMagenta-0d7_KjU();
                            int i6 = Anime.$stable;
                            m781PreSecuelaItemyrwZFoE(anime3, (Function0) obj3, null, "SECUELA", j3, $composer2, 27648 | (14 & ($dirty >> 3)), 4);
                            $composer2.endNode();
                            $composer2.endReplaceGroup();
                        }
                    } else {
                        $composer2.startReplaceGroup(-1515923614);
                        Modifier modifier$iv3 = SizeKt.fillMaxWidth(Modifier.Companion, 0.7f);
                        Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        Anime anime4 = prequel;
                        boolean invalid$iv4 = (($dirty & 896) == 256) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(prequel)));
                        Object it$iv4 = $composer2.rememberedValue();
                        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv4 = () -> {
                                return PrecuelaSecuela$lambda$1$0$0$0(r0, r1);
                            };
                            anime4 = anime4;
                            $composer2.updateRememberedValue(value$iv4);
                            obj4 = value$iv4;
                        } else {
                            obj4 = it$iv4;
                        }
                        long j4 = Color.Companion.getCyan-0d7_KjU();
                        int i7 = Anime.$stable;
                        m781PreSecuelaItemyrwZFoE(anime4, (Function0) obj4, null, "PRECUELA", j4, $composer2, 27648 | (14 & $dirty), 4);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier2 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v6, v7) -> {
                            return PrecuelaSecuela$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return PrecuelaSecuela$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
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
                ComposerKt.traceEventStart(178754828, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.PrecuelaSecuela (PrecuelaSecuela.kt:45)");
            }
            if (prequel == null) {
            }
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal center2 = Arrangement.INSTANCE.getCenter();
            Modifier modifier$iv4 = ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(15));
            Arrangement.Horizontal horizontalArrangement$iv2 = center2;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (prequel != null) {
                if (sequel != null) {
                    if (prequel != null) {
                        $composer2.startReplaceGroup(-1514618886);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1514618886);
                        $composer2.endReplaceGroup();
                    }
                } else if (prequel != null) {
                    $composer2.startReplaceGroup(-1514618886);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1514618886);
                    $composer2.endReplaceGroup();
                }
            } else if (sequel != null) {
                if (prequel != null) {
                    $composer2.startReplaceGroup(-1514618886);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1514618886);
                    $composer2.endReplaceGroup();
                }
            } else if (prequel != null) {
                $composer2.startReplaceGroup(-1514618886);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1514618886);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return PrecuelaSecuela$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final Unit PrecuelaSecuela$lambda$1$0$0$0(Function1 $onAnimeClick, Anime $prequel) {
        $onAnimeClick.invoke($prequel);
        return Unit.INSTANCE;
    }

    private static final Unit PrecuelaSecuela$lambda$1$1$0$0(Function1 $onAnimeClick, Anime $sequel) {
        $onAnimeClick.invoke($sequel);
        return Unit.INSTANCE;
    }

    private static final Unit PrecuelaSecuela$lambda$1$2$0(Function1 $onAnimeClick, Anime $prequel) {
        $onAnimeClick.invoke($prequel);
        return Unit.INSTANCE;
    }

    private static final Unit PrecuelaSecuela$lambda$1$3$0(Function1 $onAnimeClick, Anime $sequel) {
        $onAnimeClick.invoke($sequel);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:105:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:108:0x04fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code duplicated, block: B:57:0x0197  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x021d  */
    /* JADX WARN: Code duplicated, block: B:67:0x022a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0232  */
    /* JADX WARN: Code duplicated, block: B:70:0x023d  */
    /* JADX WARN: Code duplicated, block: B:73:0x025b  */
    /* JADX WARN: Code duplicated, block: B:74:0x025f  */
    /* JADX WARN: Code duplicated, block: B:80:0x027f  */
    /* JADX WARN: Code duplicated, block: B:84:0x039b  */
    /* JADX WARN: Code duplicated, block: B:87:0x03af  */
    /* JADX WARN: Code duplicated, block: B:88:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0445  */
    /* JADX WARN: Code duplicated, block: B:92:0x0449  */
    /* JADX WARN: Code duplicated, block: B:97:0x0465  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1837958730, startOffset = 3485, endOffset = 5376)
    @Composable
    /* JADX INFO: renamed from: PreSecuelaItem-yrwZFoE, reason: not valid java name */
    private static final void m781PreSecuelaItemyrwZFoE(Anime anime, Function0<Unit> function0, Modifier modifier, String title, long color, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        String banner;
        String poster;
        String str;
        String name;
        Modifier modifier2;
        boolean z2;
        String str2;
        Role role;
        MutableInteractionSource mutableInteractionSource;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        Function0 factory$iv$iv$iv2;
        Modifier modifier3;
        boolean z4;
        boolean invalid$iv2;
        Object obj2;
        int i4;
        int i5;
        Composer $composer2 = $composer.startRestartGroup(1837958730);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($changed & 3072) == 0) {
                int i6 = $dirty;
                if ($composer2.changed(title)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                $dirty = i6 | i5;
            }
            if (($changed & 24576) == 0) {
                int i7 = $dirty;
                if ($composer2.changed(color)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                $dirty = i7 | i4;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1837958730, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.PreSecuelaItem (PrecuelaSecuela.kt:101)");
                }
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                Modifier modifier$iv = BorderKt.border-xT4_qwU(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape(15)), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(15));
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
                banner = anime.getBanner();
                if (banner != null) {
                    str = "https://image.tmdb.org/t/p/w780" + banner;
                    if (str == null) {
                        poster = anime.getPoster();
                        if (poster != null) {
                            str = "https://image.tmdb.org/t/p/w342" + poster;
                        } else {
                            str = null;
                        }
                    }
                } else {
                    poster = anime.getPoster();
                    if (poster != null) {
                        str = "https://image.tmdb.org/t/p/w342" + poster;
                    } else {
                        str = null;
                    }
                }
                name = anime.getName();
                modifier2 = Modifier.Companion;
                z2 = false;
                str2 = null;
                role = null;
                mutableInteractionSource = null;
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    String str3 = str;
                    Object value$iv = () -> {
                        return PreSecuelaItem_yrwZFoE$lambda$0$2$0(r0);
                    };
                    str = str3;
                    name = name;
                    modifier2 = modifier2;
                    z2 = false;
                    str2 = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-nc27qi8(str, name, AspectRatioKt.aspectRatio$default(SizeKt.heightIn-VpY3zN4(SizeKt.fillMaxWidth$default(ClickableKt.clickable-oSLSa3U$default(modifier2, z2, str2, role, mutableInteractionSource, (Function0) obj, 15, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f), Dp.constructor-impl(48.0f)), 1.5f, false, 2, (Object) null), (Function1) null, (Function4) null, (Function4) null, (Function4) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 0, 48, 63480);
                Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(AspectRatioKt.aspectRatio$default(SizeKt.heightIn-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f), Dp.constructor-impl(48.0f)), 1.5f, false, 2, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = center;
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge();
                long j = Color.Companion.getWhite-0d7_KjU();
                modifier3 = Modifier.Companion;
                if (($dirty & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z4;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v1) -> {
                        return PreSecuelaItem_yrwZFoE$lambda$0$3$0$0(r0, v1);
                    };
                    modifier3 = modifier3;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                TextKt.Text-Nvy7gAk(title, PaddingKt.padding-3ABfNKs(DrawModifierKt.drawBehind(modifier3, (Function1) obj2), Dp.constructor-impl(4.0f)), j, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, labelLarge, $composer2, 384 | (14 & ($dirty >> 9)), 0, 131064);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return PreSecuelaItem_yrwZFoE$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($changed & 3072) == 0) {
            int i8 = $dirty;
            if ($composer2.changed(title)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            $dirty = i8 | i5;
        }
        if (($changed & 24576) == 0) {
            int i9 = $dirty;
            if ($composer2.changed(color)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            $dirty = i9 | i4;
        }
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1837958730, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.PreSecuelaItem (PrecuelaSecuela.kt:101)");
            }
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            Modifier modifier$iv3 = BorderKt.border-xT4_qwU(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape(15)), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(15));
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
            banner = anime.getBanner();
            if (banner != null) {
                str = "https://image.tmdb.org/t/p/w780" + banner;
                if (str == null) {
                    poster = anime.getPoster();
                    if (poster != null) {
                        str = "https://image.tmdb.org/t/p/w342" + poster;
                    } else {
                        str = null;
                    }
                }
            } else {
                poster = anime.getPoster();
                if (poster != null) {
                    str = "https://image.tmdb.org/t/p/w342" + poster;
                } else {
                    str = null;
                }
            }
            name = anime.getName();
            modifier2 = Modifier.Companion;
            z2 = false;
            str2 = null;
            role = null;
            mutableInteractionSource = null;
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z3;
            Object it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv) {
                String str4 = str;
                Object value$iv3 = () -> {
                    return PreSecuelaItem_yrwZFoE$lambda$0$2$0(r0);
                };
                str = str4;
                name = name;
                modifier2 = modifier2;
                z2 = false;
                str2 = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                String str5 = str;
                Object value$iv4 = () -> {
                    return PreSecuelaItem_yrwZFoE$lambda$0$2$0(r0);
                };
                str = str5;
                name = name;
                modifier2 = modifier2;
                z2 = false;
                str2 = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-nc27qi8(str, name, AspectRatioKt.aspectRatio$default(SizeKt.heightIn-VpY3zN4(SizeKt.fillMaxWidth$default(ClickableKt.clickable-oSLSa3U$default(modifier2, z2, str2, role, mutableInteractionSource, (Function0) obj, 15, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f), Dp.constructor-impl(48.0f)), 1.5f, false, 2, (Object) null), (Function1) null, (Function4) null, (Function4) null, (Function4) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 0, 48, 63480);
            Arrangement.Vertical center2 = Arrangement.INSTANCE.getCenter();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(AspectRatioKt.aspectRatio$default(SizeKt.heightIn-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f), Dp.constructor-impl(48.0f)), 1.5f, false, 2, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = center2;
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
            TextStyle labelLarge2 = MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge();
            long j2 = Color.Companion.getWhite-0d7_KjU();
            modifier3 = Modifier.Companion;
            if (($dirty & 57344) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv2 = z4;
            Object it$iv4 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv5 = (v1) -> {
                    return PreSecuelaItem_yrwZFoE$lambda$0$3$0$0(r0, v1);
                };
                modifier3 = modifier3;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                Object value$iv6 = (v1) -> {
                    return PreSecuelaItem_yrwZFoE$lambda$0$3$0$0(r0, v1);
                };
                modifier3 = modifier3;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            }
            TextKt.Text-Nvy7gAk(title, PaddingKt.padding-3ABfNKs(DrawModifierKt.drawBehind(modifier3, (Function1) obj2), Dp.constructor-impl(4.0f)), j2, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, labelLarge2, $composer2, 384 | (14 & ($dirty >> 9)), 0, 131064);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return PreSecuelaItem_yrwZFoE$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit PreSecuelaItem_yrwZFoE$lambda$0$2$0(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit PreSecuelaItem_yrwZFoE$lambda$0$3$0$0(long $color, DrawScope drawScope) {
        Intrinsics.checkNotNullParameter(drawScope, "$this$drawBehind");
        float borderSize = drawScope.toPx-0680j_4(Dp.constructor-impl(2.0f));
        float val2$iv$iv = Float.intBitsToFloat((int) drawScope.getSize-NH-jbRc());
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        drawScope.getSize-NH-jbRc();
        float x$iv = Float.intBitsToFloat((int) (drawScope >> 32));
        float y$iv = Float.intBitsToFloat((int) drawScope.getSize-NH-jbRc());
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
        DrawScope.drawLine-NGM6Ib0$default(drawScope, $color, j, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), borderSize, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
        return Unit.INSTANCE;
    }
}
