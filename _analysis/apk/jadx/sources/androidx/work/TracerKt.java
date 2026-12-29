package androidx.work;

import defpackage.sd4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, d2 = {"T", "Landroidx/work/Tracer;", "", "label", "Lkotlin/Function0;", "block", "traced", "(Landroidx/work/Tracer;Ljava/lang/String;Lsd4;)Ljava/lang/Object;", "work-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TracerKt {
    public static final <T> T traced(Tracer tracer, String str, sd4 sd4Var) {
        tracer.getClass();
        str.getClass();
        sd4Var.getClass();
        boolean zIsEnabled = tracer.isEnabled();
        if (zIsEnabled) {
            try {
                tracer.beginSection(str);
            } finally {
                if (zIsEnabled) {
                    tracer.endSection();
                }
            }
        }
        return (T) sd4Var.invoke();
    }
}
