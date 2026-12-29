package androidx.work;

import defpackage.sd4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\u001a)\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\t\u001a)\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a1\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\t\u001a)\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0006\u001a1\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"", "tag", "Lkotlin/Function0;", "block", "Loab;", "logd", "(Ljava/lang/String;Lsd4;)V", "", "t", "(Ljava/lang/String;Ljava/lang/Throwable;Lsd4;)V", "logi", "loge", "work-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LoggerExtKt {
    public static final void logd(String str, Throwable th, sd4 sd4Var) {
        str.getClass();
        th.getClass();
        sd4Var.getClass();
        Logger.get().debug(str, (String) sd4Var.invoke(), th);
    }

    public static final void loge(String str, Throwable th, sd4 sd4Var) {
        str.getClass();
        th.getClass();
        sd4Var.getClass();
        Logger.get().error(str, (String) sd4Var.invoke(), th);
    }

    public static final void logi(String str, Throwable th, sd4 sd4Var) {
        str.getClass();
        th.getClass();
        sd4Var.getClass();
        Logger.get().info(str, (String) sd4Var.invoke(), th);
    }

    public static final void logd(String str, sd4 sd4Var) {
        str.getClass();
        sd4Var.getClass();
        Logger.get().debug(str, (String) sd4Var.invoke());
    }

    public static final void loge(String str, sd4 sd4Var) {
        str.getClass();
        sd4Var.getClass();
        Logger.get().error(str, (String) sd4Var.invoke());
    }

    public static final void logi(String str, sd4 sd4Var) {
        str.getClass();
        sd4Var.getClass();
        Logger.get().info(str, (String) sd4Var.invoke());
    }
}
