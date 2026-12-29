package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.BlockKt;
import androidx.compose.material.icons.rounded.ComputerKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.ForumKt;
import androidx.compose.material.icons.rounded.ScienceKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_desktopMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: ProfilePremiumCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfilePremiumCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0010H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u0012\u001aQ\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00112\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u001d\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0010\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"PremiumBenefits", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumBenefit;", "getPremiumBenefits", "()Ljava/util/List;", "Bronze", "Landroidx/compose/ui/graphics/Color;", "J", "Gold", "CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ProfilePremiumCard", "", "animationsEnabled", "", "onBenefit", "Lkotlin/Function1;", "", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PremiumBenefitsModal", "visible", "selected", "onSelect", "onDismiss", "Lkotlin/Function0;", "(ZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "hovered"})
@SourceDebugExtension({"SMAP\nProfilePremiumCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePremiumCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfilePremiumCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1047#2,6:147\n1047#2,6:154\n1047#2,6:162\n1047#2,6:200\n1047#2,6:387\n1047#2,6:470\n142#3:153\n142#3:160\n142#3:161\n142#3:206\n142#3:270\n142#3:306\n142#3:311\n142#3:340\n142#3:353\n142#3:368\n142#3:386\n142#3:393\n142#3:394\n142#3:423\n142#3:429\n142#3:430\n142#3:477\n70#4:168\n67#4,9:169\n77#4:352\n81#5,6:178\n88#5,6:193\n81#5,6:216\n88#5,6:231\n81#5,6:248\n88#5,6:263\n81#5,6:280\n88#5,6:295\n96#5:304\n96#5:309\n81#5,6:318\n88#5,6:333\n96#5:343\n96#5:347\n96#5:351\n81#5,6:401\n88#5,6:416\n96#5:426\n81#5,6:442\n88#5,6:457\n96#5:466\n402#6,9:184\n411#6:199\n402#6,9:222\n411#6:237\n402#6,9:254\n411#6:269\n402#6,9:286\n411#6,3:301\n412#6,2:307\n402#6,9:324\n411#6:339\n412#6,2:341\n412#6,2:345\n412#6,2:349\n402#6,9:407\n411#6:422\n412#6,2:424\n402#6,9:448\n411#6,3:463\n87#7:207\n85#7,8:208\n87#7:271\n85#7,8:272\n94#7:305\n94#7:348\n87#7:431\n83#7,10:432\n94#7:467\n99#8:238\n96#8,9:239\n106#8:310\n99#8,6:312\n106#8:344\n99#8,6:395\n106#8:427\n85#9:354\n57#10:355\n61#10:362\n57#10:369\n57#10:376\n61#10:379\n60#11:356\n53#11,3:359\n70#11:363\n53#11,3:365\n60#11:370\n53#11,3:373\n60#11:377\n70#11:380\n53#11,3:381\n23#12:357\n23#12:364\n23#12:371\n23#12:378\n30#13:358\n30#13:372\n2208#14,2:384\n2210#14:428\n2208#14,2:468\n2210#14:476\n*S KotlinDebug\n*F\n+ 1 ProfilePremiumCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfilePremiumCardKt\n*L\n75#1:147,6\n84#1:154,6\n90#1:162,6\n92#1:200,6\n116#1:387,6\n136#1:470,6\n83#1:153\n85#1:160\n88#1:161\n104#1:206\n106#1:270\n111#1:306\n113#1:311\n126#1:340\n134#1:353\n96#1:368\n115#1:386\n116#1:393\n117#1:394\n118#1:423\n137#1:429\n138#1:430\n70#1:477\n82#1:168\n82#1:169,9\n82#1:352\n82#1:178,6\n82#1:193,6\n104#1:216,6\n104#1:231,6\n105#1:248,6\n105#1:263,6\n106#1:280,6\n106#1:295,6\n106#1:304\n105#1:309\n123#1:318,6\n123#1:333,6\n123#1:343\n104#1:347\n82#1:351\n115#1:401,6\n115#1:416,6\n115#1:426\n138#1:442,6\n138#1:457,6\n138#1:466\n82#1:184,9\n82#1:199\n104#1:222,9\n104#1:237\n105#1:254,9\n105#1:269\n106#1:286,9\n106#1:301,3\n105#1:307,2\n123#1:324,9\n123#1:339\n123#1:341,2\n104#1:345,2\n82#1:349,2\n115#1:407,9\n115#1:422\n115#1:424,2\n138#1:448,9\n138#1:463,3\n104#1:207\n104#1:208,8\n106#1:271\n106#1:272,8\n106#1:305\n104#1:348\n138#1:431\n138#1:432,10\n138#1:467\n105#1:238\n105#1:239,9\n105#1:310\n123#1:312,6\n123#1:344\n115#1:395,6\n115#1:427\n76#1:354\n95#1:355\n96#1:362\n99#1:369\n101#1:376\n101#1:379\n95#1:356\n96#1:359,3\n96#1:363\n96#1:365,3\n99#1:370\n101#1:373,3\n101#1:377\n101#1:380\n101#1:381,3\n95#1:357\n96#1:364\n99#1:371\n101#1:378\n96#1:358\n101#1:372\n114#1:384,2\n114#1:428\n135#1:468,2\n135#1:476\n*E\n"})
public final class ProfilePremiumCardKt {
    private static final List<PremiumBenefit> PremiumBenefits = CollectionsKt.listOf(new PremiumBenefit[]{new PremiumBenefit("Offline", "Descargas para ver sin conexión", "Guarda capítulos dentro de la app y míralos sin conexión a Internet.", DownloadKt.getDownload(Icons.Rounded.INSTANCE)), new PremiumBenefit("Sin anuncios", "Reproducción sin anuncios", "Disfruta de tus capítulos sin los anuncios de la app.", BlockKt.getBlock(Icons.Rounded.INSTANCE)), new PremiumBenefit("Discord", "Rango Premium en Discord", "Tu membresía incluye un rango especial en el servidor de Discord de Kawaii Animes.", ForumKt.getForum(Icons.Rounded.INSTANCE)), new PremiumBenefit("Betas", "Acceso anticipado a betas", "Prueba las nuevas versiones antes de su lanzamiento general.", ScienceKt.getScience(Icons.Rounded.INSTANCE)), new PremiumBenefit("PC sin puntos", "App de PC sin gastar puntos", "Reproduce en la app de PC con tu membresía Premium, sin desbloquear capítulos con puntos.", ComputerKt.getComputer(Icons.Rounded.INSTANCE))});
    private static final long Bronze = ColorKt.Color(4282131976L);
    private static final long Gold = ColorKt.Color(4293709703L);
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f));

    private static final Unit ProfilePremiumCard$lambda$5(boolean $animationsEnabled, Function1 $onBenefit, int $$changed, Composer $composer, int $force) {
        ProfilePremiumCard($animationsEnabled, $onBenefit, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumBenefitsModal$lambda$1(boolean $visible, int $selected, Function1 $onSelect, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        PremiumBenefitsModal($visible, $selected, $onSelect, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    public static final List<PremiumBenefit> getPremiumBenefits() {
        return PremiumBenefits;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1548362908, startOffset = 3886, endOffset = 7901)
    @Composable
    public static final void ProfilePremiumCard(boolean animationsEnabled, Function1<? super Integer, Unit> function1, Composer $composer, int $changed) {
        Object obj;
        State state;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(function1, "onBenefit");
        Composer $composer2 = $composer.startRestartGroup(1548362908);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(animationsEnabled) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1548362908, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfilePremiumCard (ProfilePremiumCard.kt:73)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableInteractionSource interaction = (MutableInteractionSource) obj;
            State tilt = AnimateAsStateKt.animateFloatAsState((((Boolean) HoverInteractionKt.collectIsHoveredAsState((InteractionSource) interaction, $composer2, 6).getValue()).booleanValue() && animationsEnabled) ? -3.0f : 0.0f, AnimationSpecKt.tween$default(350, 0, (Easing) null, 6, (Object) null), 0.0f, "goldCardTilt", (Function1) null, $composer2, 3120, 20);
            if (animationsEnabled) {
                $composer2.startReplaceGroup(-669009163);
                State stateAnimateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("goldFoil", $composer2, 6, 0), -1.0f, 2.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(6500, 0, EasingKt.getLinearEasing(), 2, (Object) null), (RepeatMode) null, 0L, 6, (Object) null), "goldFoilSweep", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                $composer2.endReplaceGroup();
                state = stateAnimateFloat;
            } else {
                $composer2.startReplaceGroup(-668832991);
                $composer2.endReplaceGroup();
                state = null;
            }
            State sweep = state;
            Modifier modifier = SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(340.0f)), Dp.constructor-impl(220.0f));
            boolean invalid$iv = $composer2.changed(tilt);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v1) -> {
                    return ProfilePremiumCard$lambda$2$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifierHoverable$default = HoverableKt.hoverable$default(BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj2), Dp.constructor-impl(18.0f), CardShape, false, ColorKt.Color(4288309275L), ColorKt.Color(4288309275L), 4, (Object) null), CardShape), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4290215468L)), Color.box-impl(ColorKt.Color(4294567854L)), Color.box-impl(ColorKt.Color(4293379192L)), Color.box-impl(ColorKt.Color(4294962618L)), Color.box-impl(ColorKt.Color(4289623592L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1.0f), ColorKt.Color(4294962112L), CardShape), interaction, false, 2, (Object) null);
            MutableInteractionSource mutableInteractionSource = interaction;
            Indication indication = null;
            boolean z = false;
            String str = null;
            Role role = null;
            boolean invalid$iv2 = ($dirty & 112) == 32;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = () -> {
                    return ProfilePremiumCard$lambda$3$0(r0);
                };
                modifierHoverable$default = modifierHoverable$default;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifierHoverable$default, mutableInteractionSource, indication, z, str, role, (Function0) obj3, 28, (Object) null);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$ProfilePremiumCard_u24lambda_u244 = BoxScopeInstance.INSTANCE;
            Modifier modifierMatchParentSize = $this$ProfilePremiumCard_u24lambda_u244.matchParentSize(Modifier.Companion);
            boolean invalid$iv3 = $composer2.changed(sweep);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v1) -> {
                    return ProfilePremiumCard$lambda$4$0$0(r0, v1);
                };
                modifierMatchParentSize = modifierMatchParentSize;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            CanvasKt.Canvas(modifierMatchParentSize, (Function1) obj4, $composer2, 0);
            Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs($this$ProfilePremiumCard_u24lambda_u244.matchParentSize(Modifier.Companion), Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
            Modifier modifier$iv4 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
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
            TextKt.Text-Nvy7gAk("KAWAII ANIMES", (Modifier) null, Color.copy-wmQWz5c$default(Bronze, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(2), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
            TextKt.Text-Nvy7gAk("PREMIUM", (Modifier) null, Bronze, (TextAutoSize) null, TextUnitKt.getSp(27), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
            TextKt.Text-Nvy7gAk("Tu pase a una experiencia especial", (Modifier) null, Color.copy-wmQWz5c$default(Bronze, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            $composer2.endNode();
            ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_desktopMainKt.getPremium_medallion(Res.drawable.INSTANCE), $composer2, 0), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(68.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer2, 432 | Painter.$stable, 120);
            $composer2.endNode();
            FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f)), (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1915597925, true, (v1, v2, v3) -> {
                return ProfilePremiumCard$lambda$4$1$1(r8, v1, v2, v3);
            }, $composer2, 54), $composer2, 1573296, 57);
            Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Explora tus beneficios  →", (Modifier) null, Bronze, (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk("B", PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Bronze, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4.0f))), Dp.constructor-impl(5.0f), Dp.constructor-impl(2.0f)), Bronze, (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262056);
            $composer2.endNode();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ProfilePremiumCard$lambda$5(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit ProfilePremiumCard$lambda$2$0(State $tilt, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setRotationY(((Number) $tilt.getValue()).floatValue());
        $this$graphicsLayer.setRotationX(((Number) $tilt.getValue()).floatValue() * (-0.35f));
        $this$graphicsLayer.setCameraDistance(14.0f * $this$graphicsLayer.getDensity());
        return Unit.INSTANCE;
    }

    private static final Unit ProfilePremiumCard$lambda$3$0(Function1 $onBenefit) {
        $onBenefit.invoke(0);
        return Unit.INSTANCE;
    }

    private static final Unit ProfilePremiumCard$lambda$4$0$0(State $sweep, DrawScope $this$Canvas) {
        long j;
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        for (int i = 0; i < 9; i++) {
            int index = i;
            float start = Float.intBitsToFloat((int) ($this$Canvas.getSize-NH-jbRc() >> 32)) * (0.5f + (index * 0.09f));
            long j2 = Color.copy-wmQWz5c$default(Bronze, 0.055f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long v1$iv$iv = Float.floatToRawIntBits(start);
            long v2$iv$iv = Float.floatToRawIntBits(0.0f);
            j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float x$iv = start - Float.intBitsToFloat((int) $this$Canvas.getSize-NH-jbRc());
            float y$iv = Float.intBitsToFloat((int) $this$Canvas.getSize-NH-jbRc());
            long v1$iv$iv2 = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
            DrawScope.drawLine-NGM6Ib0$default($this$Canvas, j2, j, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), $this$Canvas.toPx-0680j_4(Dp.constructor-impl(1.0f)), 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
        }
        if ($sweep != null) {
            $this$Canvas.getSize-NH-jbRc();
            float x = Float.intBitsToFloat((int) (j >> 32)) * ((Number) $sweep.getValue()).floatValue();
            Brush.Companion companion = Brush.Companion;
            List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
            long v1$iv$iv3 = Float.floatToRawIntBits(x);
            long v2$iv$iv3 = Float.floatToRawIntBits(0.0f);
            long j3 = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
            long j4 = $this$Canvas.getSize-NH-jbRc();
            float x$iv2 = j4 + (Float.intBitsToFloat((int) (j4 >> 32)) * 0.35f);
            float y$iv2 = Float.intBitsToFloat((int) $this$Canvas.getSize-NH-jbRc());
            long v1$iv$iv4 = Float.floatToRawIntBits(x$iv2);
            long v2$iv$iv4 = Float.floatToRawIntBits(y$iv2);
            DrawScope.drawRect-AsUm42w$default($this$Canvas, Brush.Companion.linearGradient-mHitzGk$default(companion, listListOf, j3, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1915597925, startOffset = 6707, endOffset = 7372)
    @Composable
    private static final Unit ProfilePremiumCard$lambda$4$1$1(Function1 $onBenefit, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1915597925, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfilePremiumCard.<anonymous>.<anonymous>.<anonymous> (ProfilePremiumCard.kt:113)");
            }
            Iterable $this$forEachIndexed$iv = PremiumBenefits;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PremiumBenefit benefit = (PremiumBenefit) item$iv;
                Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), Color.copy-wmQWz5c$default(Bronze, 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                boolean z = false;
                String str = null;
                Role role = null;
                MutableInteractionSource mutableInteractionSource = null;
                boolean invalid$iv = $composer.changed($onBenefit) | $composer.changed(index);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return ProfilePremiumCard$lambda$4$1$1$0$0$0(r0, r1);
                    };
                    modifier = modifier;
                    z = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifier, z, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null), Dp.constructor-impl(7.0f), Dp.constructor-impl(5.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
                IconKt.Icon-ww6aTOc(benefit.getIcon(), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), Bronze, $composer, 3504, 0);
                TextKt.Text-Nvy7gAk(benefit.getShortName(), (Modifier) null, Bronze, (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262058);
                $composer.endNode();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfilePremiumCard$lambda$4$1$1$0$0$0(Function1 $onBenefit, int $index) {
        $onBenefit.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -314737305, startOffset = 7924, endOffset = 8793)
    @Composable
    public static final void PremiumBenefitsModal(boolean visible, int selected, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-314737305);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-314737305, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumBenefitsModal (ProfilePremiumCard.kt:132)");
            }
            DesktopScreenModalKt.m970DesktopModalPfoAEA0(visible, "Tus beneficios Premium", "↑ ↓  Explorar beneficios · Esc  Cerrar", function0, null, Dp.constructor-impl(520.0f), ComposableLambdaKt.rememberComposableLambda(350416723, true, (v2, v3, v4) -> {
                return PremiumBenefitsModal$lambda$0(r8, r9, v2, v3, v4);
            }, $composer2, 54), $composer2, 1769904 | (14 & $dirty) | (7168 & $dirty), 16);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return PremiumBenefitsModal$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 350416723, startOffset = 8153, endOffset = 8791)
    @Composable
    private static final Unit PremiumBenefitsModal$lambda$0(int $selected, Function1 $onSelect, ColumnScope $this$DesktopModal, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$DesktopModal, "$this$DesktopModal");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(350416723, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumBenefitsModal.<anonymous> (ProfilePremiumCard.kt:134)");
            }
            Iterable $this$forEachIndexed$iv = PremiumBenefits;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PremiumBenefit benefit = (PremiumBenefit) item$iv;
                boolean z = $selected == index;
                boolean z2 = $selected == index;
                long j = Gold;
                boolean invalid$iv = $composer.changed($onSelect) | $composer.changed(index);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    boolean z3 = z;
                    Object value$iv = () -> {
                        return PremiumBenefitsModal$lambda$0$0$0$0(r0, r1);
                    };
                    z = z3;
                    z2 = z2;
                    j = j;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                DesktopScreenModalKt.m971ModalRowFU0evQE(z, z2, j, (Function0) obj, null, ComposableLambdaKt.rememberComposableLambda(1875022741, true, (v3, v4, v5) -> {
                    return PremiumBenefitsModal$lambda$0$0$1(r7, r8, r9, v3, v4, v5);
                }, $composer, 54), $composer, 196992, 16);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumBenefitsModal$lambda$0$0$0$0(Function1 $onSelect, int $index) {
        $onSelect.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1875022741, startOffset = 8344, endOffset = 8775)
    @Composable
    private static final Unit PremiumBenefitsModal$lambda$0$0$1(PremiumBenefit $benefit, int $selected, int $index, RowScope $this$ModalRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$ModalRow, "$this$ModalRow");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1875022741, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumBenefitsModal.<anonymous>.<anonymous>.<anonymous> (ProfilePremiumCard.kt:136)");
            }
            IconKt.Icon-ww6aTOc($benefit.getIcon(), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), Gold, $composer, 3504, 0);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(5.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($benefit.getTitle(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262058);
            if ($selected == $index) {
                $composer.startReplaceGroup(-780657318);
                TextKt.Text-Nvy7gAk($benefit.getDetail(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1569502839);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
