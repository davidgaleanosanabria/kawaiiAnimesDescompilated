package androidx.room.concurrent;

import defpackage.sd4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"Landroidx/room/concurrent/CloseBarrier;", "Lkotlin/Function0;", "Loab;", "action", "ifNotClosed", "(Landroidx/room/concurrent/CloseBarrier;Lsd4;)V", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CloseBarrierKt {
    public static final void ifNotClosed(CloseBarrier closeBarrier, sd4 sd4Var) {
        closeBarrier.getClass();
        sd4Var.getClass();
        if (closeBarrier.block$room_runtime_release()) {
            try {
                sd4Var.invoke();
            } finally {
                closeBarrier.unblock$room_runtime_release();
            }
        }
    }
}
