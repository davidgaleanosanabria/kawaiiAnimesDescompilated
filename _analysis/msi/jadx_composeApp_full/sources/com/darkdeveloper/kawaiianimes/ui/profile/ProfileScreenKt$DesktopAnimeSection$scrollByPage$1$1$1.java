package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.lazy.LazyListState;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$DesktopAnimeSection$scrollByPage$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ProfileScreen.kt", l = {913}, nl = {914}, i = {0, 0}, s = {"I$0", "I$1"}, n = {"visibleCount", "target"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreenKt$DesktopAnimeSection$scrollByPage$1$1$1", v = 2)
final class ProfileScreenKt$DesktopAnimeSection$scrollByPage$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int I$1;
    private int label;
    private /* synthetic */ LazyListState $listState;
    private /* synthetic */ int $direction;
    private /* synthetic */ List<ProfileAnimeItem> $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileScreenKt$DesktopAnimeSection$scrollByPage$1$1$1(LazyListState $listState, int $direction, List<ProfileAnimeItem> list, Continuation<? super ProfileScreenKt$DesktopAnimeSection$scrollByPage$1$1$1> continuation) {
        super(2, continuation);
        this.$listState = $listState;
        this.$direction = $direction;
        this.$items = list;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ProfileScreenKt$DesktopAnimeSection$scrollByPage$1$1$1(this.$listState, this.$direction, this.$items, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int iCoerceAtMost;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int visibleCount = RangesKt.coerceAtLeast(this.$listState.getLayoutInfo().getVisibleItemsInfo().size(), 1);
                if (this.$direction < 0) {
                    iCoerceAtMost = RangesKt.coerceAtLeast(this.$listState.getFirstVisibleItemIndex() - visibleCount, 0);
                } else {
                    iCoerceAtMost = RangesKt.coerceAtMost(this.$listState.getFirstVisibleItemIndex() + visibleCount, CollectionsKt.getLastIndex(this.$items));
                }
                int target = iCoerceAtMost;
                this.I$0 = visibleCount;
                this.I$1 = target;
                this.label = 1;
                if (LazyListState.animateScrollToItem$default(this.$listState, target, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = this.I$1;
                int i2 = this.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
