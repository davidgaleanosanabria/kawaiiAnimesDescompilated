/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.input.pointer.AwaitPointerEventScope
 *  androidx.compose.ui.input.pointer.PointerEvent
 *  androidx.compose.ui.input.pointer.PointerEventPass
 *  androidx.compose.ui.input.pointer.PointerEventType
 *  androidx.compose.ui.input.pointer.PointerIcon
 *  androidx.compose.ui.input.pointer.PointerIcon_desktopKt
 *  androidx.compose.ui.input.pointer.PointerInputChange
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.LayoutModifierKt
 *  androidx.compose.ui.layout.Measurable
 *  androidx.compose.ui.layout.MeasureResult
 *  androidx.compose.ui.layout.MeasureScope
 *  androidx.compose.ui.layout.Placeable
 *  androidx.compose.ui.layout.Placeable$PlacementScope
 *  androidx.compose.ui.unit.Constraints
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIcon_desktopKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.home.HomeLayoutSupportKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u0001H\u0001b\u0002\b\u0003b\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u00a2\u0006\u0002\u0010\u0002\u001a\u001b\u0010\u0007\u001a\u00020\b*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u00a2\u0006\u0004\b\u000b\u0010\f\u001a\u001a\u0010\u0011\u001a\u00020\b*\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0000\"\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0014"}, d2={"HeroPlaceholder", "", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "bleedHorizontally", "Landroidx/compose/ui/Modifier;", "bleed", "Landroidx/compose/ui/unit/Dp;", "bleedHorizontally-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "BlankCursor", "Landroidx/compose/ui/input/pointer/PointerIcon;", "getBlankCursor", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "detectMouseUse", "onUse", "Lkotlin/Function0;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nHomeLayoutSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeLayoutSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeLayoutSupportKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,65:1\n142#2:66\n*S KotlinDebug\n*F\n+ 1 HomeLayoutSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeLayoutSupportKt\n*L\n33#1:66\n*E\n"})
public final class HomeLayoutSupportKt {
    private static final PointerIcon BlankCursor;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1168256100, startOffset=1067, endOffset=1297)
    public static final void HeroPlaceholder(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(1168256100)).shouldExecute($changed != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1168256100, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HeroPlaceholder (HomeLayoutSupport.kt:27)");
            }
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)HomeScreenKt.getHERO_PLACEHOLDER_HEIGHT()), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f)))), (long)ColorKt.Color((long)4279374362L), null, (int)2, null), (Composer)$composer, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeLayoutSupportKt.HeroPlaceholder$lambda$0((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final Modifier bleedHorizontally-3ABfNKs(Modifier $this$bleedHorizontally_u2d3ABfNKs, float bleed) {
        void var1_1;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$bleedHorizontally_u2d3ABfNKs, (String)"$this$bleedHorizontally");
        return LayoutModifierKt.layout((Modifier)modifier, (arg_0, arg_1, arg_2) -> HomeLayoutSupportKt.bleedHorizontally_3ABfNKs$lambda$0((float)var1_1, arg_0, arg_1, arg_2));
    }

    public static final PointerIcon getBlankCursor() {
        return BlankCursor;
    }

    /*
     * WARNING - void declaration
     */
    public static final Modifier detectMouseUse(Modifier $this$detectMouseUse, Function0<Unit> onUse) {
        void var1_1;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$detectMouseUse, (String)"<this>");
        Intrinsics.checkNotNullParameter(onUse, (String)"onUse");
        return SuspendingPointerInputFilterKt.pointerInput((Modifier)modifier, (Object)Unit.INSTANCE, (PointerInputEventHandler)new PointerInputEventHandler((Function0<Unit>)var1_1){
            private /* synthetic */ Function0<Unit> $onUse;
            {
                void var1_1;
                this.$onUse = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                void var2_2;
                Object object = $this$invoke.awaitPointerEventScope((Function2)new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(this.$onUse, null){
                    private Offset L$1$5f790d9c;
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ Function0<Unit> $onUse;
                    {
                        void var2_2;
                        void var1_1;
                        this.$onUse = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_4 = (AwaitPointerEventScope)this.L$0;
                        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                last = null;
lbl7:
                                // 5 sources

                                while (true) {
                                    this.L$0 = $this$awaitPointerEventScope;
                                    this.L$1$5f790d9c = last;
                                    this.label = 1;
                                    v0 = $this$awaitPointerEventScope.awaitPointerEvent(PointerEventPass.Initial, (Continuation)this);
                                    if (v0 == var4_5) {
                                        return var4_5;
                                    }
                                    ** GOTO lbl19
                                    break;
                                }
                            }
                            case 1: {
                                last = this.L$1$5f790d9c;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl19:
                                // 2 sources

                                event = (PointerEvent)v0;
                                v1 = (PointerInputChange)CollectionsKt.firstOrNull((List)event.getChanges());
                                if (v1 != null) ** GOTO lbl23
                                ** GOTO lbl7
lbl23:
                                // 1 sources

                                position = v1.getPosition-F1C5BW0();
                                event = event.getType-7fucELk();
                                if (!PointerEventType.equals-impl0((int)event, (int)PointerEventType.Companion.getMove-7fucELk())) ** GOTO lbl32
                                previous = last;
                                if (previous != null && Offset.getDistance-impl((long)Offset.minus-MK-Hz9U((long)position, (long)var1_3.unbox-impl())) > 2.0f) {
                                    this.$onUse.invoke();
                                }
                                last = Offset.box-impl((long)position);
                                ** GOTO lbl7
lbl32:
                                // 1 sources

                                if (!PointerEventType.equals-impl0((int)var1_2, (int)PointerEventType.Companion.getPress-7fucELk()) && !PointerEventType.equals-impl0((int)var1_2, (int)PointerEventType.Companion.getScroll-7fucELk())) ** GOTO lbl7
                                this.$onUse.invoke();
                                ** continue;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        detectMouseUse.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }, (Continuation)var2_2);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        });
    }

    private static final Unit HeroPlaceholder$lambda$0(int $$changed, Composer $composer, int $force) {
        int n;
        HomeLayoutSupportKt.HeroPlaceholder($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit bleedHorizontally_3ABfNKs$lambda$0$0(Placeable $placeable, int $extra, Placeable.PlacementScope $this$layout) {
        void var1_1;
        Placeable placeable;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$layout, (String)"$this$layout");
        Placeable.PlacementScope.place$default((Placeable.PlacementScope)var2_2, (Placeable)placeable, (int)(-var1_1), (int)0, (float)0.0f, (int)4, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final MeasureResult bleedHorizontally_3ABfNKs$lambda$0(float $bleed, MeasureScope $this$layout, Measurable measurable, Constraints constraints) {
        void var0_1;
        void var2_3;
        void var3_4;
        void var1_2;
        Intrinsics.checkNotNullParameter((Object)$this$layout, (String)"$this$layout");
        Intrinsics.checkNotNullParameter((Object)measurable, (String)"measurable");
        int extra = $this$layout.roundToPx-0680j_4($bleed);
        Placeable placeable = measurable.measure-BRTryo0(Constraints.copy-Zbe2FdA$default((long)constraints.unbox-impl(), (int)0, (int)(Constraints.getMaxWidth-impl((long)constraints.unbox-impl()) + (extra << 1)), (int)0, (int)0, (int)12, null));
        return MeasureScope.layout$default((MeasureScope)var1_2, (int)Constraints.getMaxWidth-impl((long)var3_4.unbox-impl()), (int)placeable.getHeight(), null, arg_0 -> HomeLayoutSupportKt.bleedHorizontally_3ABfNKs$lambda$0$0((Placeable)var2_3, (int)var0_1, arg_0), (int)4, null);
    }

    static {
        Cursor cursor = Toolkit.getDefaultToolkit().createCustomCursor(new BufferedImage(16, 16, 2), new Point(0, 0), "blank");
        Intrinsics.checkNotNullExpressionValue((Object)cursor, (String)"createCustomCursor(...)");
        BlankCursor = PointerIcon_desktopKt.PointerIcon((Cursor)cursor);
    }
}

