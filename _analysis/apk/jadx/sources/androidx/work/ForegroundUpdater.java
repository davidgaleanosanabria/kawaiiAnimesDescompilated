package androidx.work;

import android.content.Context;
import defpackage.gb6;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface ForegroundUpdater {
    gb6 setForegroundAsync(Context context, UUID uuid, ForegroundInfo foregroundInfo);
}
