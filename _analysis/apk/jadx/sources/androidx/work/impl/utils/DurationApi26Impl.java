package androidx.work.impl.utils;

import java.time.Duration;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toMillisCompat", "", "Ljava/time/Duration;", "work-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DurationApi26Impl {
    public static final long toMillisCompat(Duration duration) {
        duration.getClass();
        return duration.toMillis();
    }
}
