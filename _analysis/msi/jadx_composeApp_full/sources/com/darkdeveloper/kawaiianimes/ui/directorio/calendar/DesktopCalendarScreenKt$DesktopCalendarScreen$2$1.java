package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCalendarScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreenKt$DesktopCalendarScreen$2$1", v = 2)
@SourceDebugExtension({"SMAP\nDesktopCalendarScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n3076#2,3:211\n*S KotlinDebug\n*F\n+ 1 DesktopCalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$2$1\n*L\n73#1:211,3\n*E\n"})
final class DesktopCalendarScreenKt$DesktopCalendarScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ List<Anime> $animes;
    private /* synthetic */ MutableState<Integer> $focusedId$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCalendarScreenKt$DesktopCalendarScreen$2$1(List<Anime> list, MutableState<Integer> mutableState, Continuation<? super DesktopCalendarScreenKt$DesktopCalendarScreen$2$1> continuation) {
        super(2, continuation);
        this.$animes = list;
        this.$focusedId$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCalendarScreenKt$DesktopCalendarScreen$2$1(this.$animes, this.$focusedId$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (!this.$animes.isEmpty()) {
            Iterable $this$none$iv = this.$animes;
            MutableState<Integer> mutableState = this.$focusedId$delegate;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        int id = ((Anime) it.next()).getId();
                        Integer numDesktopCalendarScreen$lambda$14 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$14(mutableState);
                        if (numDesktopCalendarScreen$lambda$14 != null && id == numDesktopCalendarScreen$lambda$14.intValue()) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
            if (z) {
                this.$focusedId$delegate.setValue(Boxing.boxInt(((Anime) CollectionsKt.first(this.$animes)).getId()));
            }
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
