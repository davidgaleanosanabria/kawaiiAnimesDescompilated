package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsContent.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ%\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0013J7\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011¢\u0006\u0002\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsContent;", "", "<init>", "()V", "perks", "", "", "getPerks", "()Ljava/util/List;", "steps", "Lcom/darkdeveloper/kawaiianimes/ui/points/UsageStep;", "dailyLimit", "", "(Ljava/lang/Integer;)Ljava/util/List;", "displayedPoints", "statePoints", "serverLoaded", "", "cached", "(IZLjava/lang/Integer;)I", "daily", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "earned", "limit", "refreshing", "premium", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZZ)Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPointsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class PointsContent {
    public static final PointsContent INSTANCE = new PointsContent();
    private static final List<String> perks = CollectionsKt.listOf(new String[]{"Sin anuncios en los capítulos", "Sin bloqueos: todo el contenido disponible"});

    @JvmField
    private static int $stable;

    private PointsContent() {
    }

    public static List<String> getPerks() {
        return perks;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028 A[PHI: r0 r1 r2
  0x0028: PHI (r0v2 com.darkdeveloper.kawaiianimes.ui.points.UsageStep[]) = 
  (r0v1 com.darkdeveloper.kawaiianimes.ui.points.UsageStep[])
  (r0v11 com.darkdeveloper.kawaiianimes.ui.points.UsageStep[])
 binds: [B:3:0x000b, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x0028: PHI (r1v2 char) = (r1v1 char), (r1v7 char) binds: [B:3:0x000b, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x0028: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v7 java.lang.String) binds: [B:3:0x000b, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    public static List<UsageStep> steps(Integer dailyLimit) {
        String str;
        UsageStep[] usageStepArr = new UsageStep[4];
        char c = 0;
        String str2 = "Ganar puntos";
        if (dailyLimit != null) {
            int it = dailyLimit.intValue();
            usageStepArr = usageStepArr;
            c = 0;
            str2 = "Ganar puntos";
            str = ", hasta " + it + " al día";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        usageStepArr[c] = new UsageStep(str2, "Mira un anuncio con recompensa desde tu móvil Android y suma 1 punto" + str, "+1 punto", PointsIcon.Earn);
        usageStepArr[1] = new UsageStep("En escritorio", "Gasta 1 punto para desbloquear un capítulo sin esperar", "−1 punto", PointsIcon.Desktop);
        usageStepArr[2] = new UsageStep("En móvil y TV", "Gasta 1 punto para saltarte el anuncio de un capítulo", "−1 punto", PointsIcon.Phone);
        usageStepArr[3] = new UsageStep("Sincronización", "El saldo se comparte entre tus plataformas. Si no ves un cambio, pulsa Sincronizar", "Automática", PointsIcon.Sync);
        return CollectionsKt.listOf(usageStepArr);
    }

    public static int displayedPoints(int statePoints, boolean serverLoaded, Integer cached) {
        return (serverLoaded || statePoints != 0 || cached == null) ? statePoints : cached.intValue();
    }

    public static DailyProgress daily(Integer earned, Integer limit, boolean refreshing, boolean serverLoaded, boolean premium) {
        if (premium) {
            return DailyProgress.NotNeeded.INSTANCE;
        }
        if (earned == null || limit == null || limit.intValue() <= 0) {
            return (refreshing || !serverLoaded) ? DailyProgress.Loading.INSTANCE : DailyProgress.Unavailable.INSTANCE;
        }
        return new DailyProgress.Known(earned.intValue(), limit.intValue());
    }
}
