package androidx.room.concurrent;

import defpackage.sd4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007*\f\b\u0000\u0010\b\"\u00020\u00012\u00020\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"T", "", "Landroidx/room/concurrent/SynchronizedObject;", "lock", "Lkotlin/Function0;", "block", "synchronized", "(Ljava/lang/Object;Lsd4;)Ljava/lang/Object;", "SynchronizedObject", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Synchronized_jvmAndroidKt {
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m14synchronized(Object obj, sd4 sd4Var) {
        T t;
        obj.getClass();
        sd4Var.getClass();
        synchronized (obj) {
            t = (T) sd4Var.invoke();
        }
        return t;
    }
}
