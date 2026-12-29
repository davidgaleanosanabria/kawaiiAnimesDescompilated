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
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIcon_desktopKt;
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
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HomeLayoutSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeLayoutSupportKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u0001H\u0001b\u0002\b\u0003b\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\u0010\u0002\u001a\u001b\u0010\u0007\u001a\u00020\b*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001a\u0010\u0011\u001a\u00020\b*\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0000\"\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"HeroPlaceholder", "", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "bleedHorizontally", "Landroidx/compose/ui/Modifier;", "bleed", "Landroidx/compose/ui/unit/Dp;", "bleedHorizontally-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "BlankCursor", "Landroidx/compose/ui/input/pointer/PointerIcon;", "getBlankCursor", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "detectMouseUse", "onUse", "Lkotlin/Function0;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nHomeLayoutSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeLayoutSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeLayoutSupportKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,65:1\n142#2:66\n*S KotlinDebug\n*F\n+ 1 HomeLayoutSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeLayoutSupportKt\n*L\n33#1:66\n*E\n"})
public final class HomeLayoutSupportKt {
    private static final PointerIcon BlankCursor;

    private static final Unit HeroPlaceholder$lambda$0(int $$changed, Composer $composer, int $force) {
        HeroPlaceholder($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1168256100, startOffset = 1067, endOffset = 1297)
    @Composable
    public static final void HeroPlaceholder(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1168256100);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1168256100, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.HeroPlaceholder (HomeLayoutSupport.kt:27)");
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), HomeScreenKt.getHERO_PLACEHOLDER_HEIGHT()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), ColorKt.Color(4279374362L), (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return HeroPlaceholder$lambda$0(r1, v1, v2);
            });
        }
    }

    /* JADX INFO: renamed from: bleedHorizontally-3ABfNKs, reason: not valid java name */
    public static final Modifier m1258bleedHorizontally3ABfNKs(Modifier $this$bleedHorizontally_u2d3ABfNKs, float bleed) {
        Intrinsics.checkNotNullParameter($this$bleedHorizontally_u2d3ABfNKs, "$this$bleedHorizontally");
        return LayoutModifierKt.layout($this$bleedHorizontally_u2d3ABfNKs, (v1, v2, v3) -> {
            return bleedHorizontally_3ABfNKs$lambda$0(r1, v1, v2, v3);
        });
    }

    private static final MeasureResult bleedHorizontally_3ABfNKs$lambda$0(float $bleed, MeasureScope $this$layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int extra = $this$layout.roundToPx-0680j_4($bleed);
        Placeable placeable = measurable.measure-BRTryo0(Constraints.copy-Zbe2FdA$default(constraints.unbox-impl(), 0, Constraints.getMaxWidth-impl(constraints.unbox-impl()) + (extra << 1), 0, 0, 12, (Object) null));
        return MeasureScope.layout$default($this$layout, Constraints.getMaxWidth-impl(constraints.unbox-impl()), placeable.getHeight(), (Map) null, (v2) -> {
            return bleedHorizontally_3ABfNKs$lambda$0$0(r4, r5, v2);
        }, 4, (Object) null);
    }

    private static final Unit bleedHorizontally_3ABfNKs$lambda$0$0(Placeable $placeable, int $extra, Placeable.PlacementScope $this$layout) {
        Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
        Placeable.PlacementScope.place$default($this$layout, $placeable, -$extra, 0, 0.0f, 4, (Object) null);
        return Unit.INSTANCE;
    }

    public static final PointerIcon getBlankCursor() {
        return BlankCursor;
    }

    static {
        Cursor cursorCreateCustomCursor = Toolkit.getDefaultToolkit().createCustomCursor(new BufferedImage(16, 16, 2), new Point(0, 0), "blank");
        Intrinsics.checkNotNullExpressionValue(cursorCreateCustomCursor, "createCustomCursor(...)");
        BlankCursor = PointerIcon_desktopKt.PointerIcon(cursorCreateCustomCursor);
    }

    public static final Modifier detectMouseUse(Modifier $this$detectMouseUse, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter($this$detectMouseUse, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onUse");
        return SuspendingPointerInputFilterKt.pointerInput($this$detectMouseUse, Unit.INSTANCE, new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeLayoutSupportKt.detectMouseUse.1

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeLayoutSupportKt$detectMouseUse$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: HomeLayoutSupport.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeLayoutSupportKt$detectMouseUse$1$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
            @DebugMetadata(f = "HomeLayoutSupport.kt", l = {52}, nl = {53}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$awaitPointerEventScope", "last"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeLayoutSupportKt$detectMouseUse$1$1", v = 2)
            static final class C00281 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                private Offset L$1$5f790d9c;
                private int label;
                private /* synthetic */ Object L$0;
                private /* synthetic */ Function0<Unit> $onUse;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00281(Function0<Unit> function0, Continuation<? super C00281> continuation) {
                    super(2, continuation);
                    this.$onUse = function0;
                }

                public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                    Continuation<Unit> c00281 = new C00281(this.$onUse, continuation);
                    c00281.L$0 = value;
                    return c00281;
                }

                private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                    return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:12:0x0072  */
                /* JADX WARN: Code duplicated, block: B:16:0x0090  */
                /* JADX WARN: Code duplicated, block: B:18:0x0096  */
                /* JADX WARN: Code duplicated, block: B:22:0x00ba  */
                /* JADX WARN: Code duplicated, block: B:24:0x00c7  */
                /* JADX WARN: Code duplicated, block: B:26:0x00d4  */
                /* JADX WARN: Code duplicated, block: B:7:0x0050  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x006f -> B:5:0x002e). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00b1 -> B:5:0x002e). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d1 -> B:5:0x002e). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x00c7
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    /*
                        Method dump skipped, instruction units count: 235
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.home.HomeLayoutSupportKt.AnonymousClass1.C00281.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                }
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new C00281(function0, null), continuation);
                return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
            }
        });
    }
}
