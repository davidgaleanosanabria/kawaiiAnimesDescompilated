/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.points.DailyProgress;
import com.darkdeveloper.kawaiianimes.ui.points.PointsIcon;
import com.darkdeveloper.kawaiianimes.ui.points.UsageStep;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ%\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u0013J7\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsContent;", "", "<init>", "()V", "perks", "", "", "getPerks", "()Ljava/util/List;", "steps", "Lcom/darkdeveloper/kawaiianimes/ui/points/UsageStep;", "dailyLimit", "", "(Ljava/lang/Integer;)Ljava/util/List;", "displayedPoints", "statePoints", "serverLoaded", "", "cached", "(IZLjava/lang/Integer;)I", "daily", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "earned", "limit", "refreshing", "premium", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZZ)Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nPointsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class PointsContent {
    public static final PointsContent INSTANCE = new PointsContent();
    private static final List<String> perks;
    @JvmField
    private static int $stable;

    private PointsContent() {
    }

    public static List<String> getPerks() {
        return perks;
    }

    /*
     * WARNING - void declaration
     */
    public static List<UsageStep> steps(Integer dailyLimit2) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object[] objectArray;
        block3: {
            block2: {
                void var0_1;
                Object[] objectArray2 = objectArray = new UsageStep[4];
                int n = 0;
                object5 = "Ganar puntos";
                object4 = dailyLimit2;
                if (object4 == null) break block2;
                int dailyLimit2 = ((Number)object4).intValue();
                object3 = object5;
                object2 = objectArray2;
                object = ", hasta " + (int)var0_1 + " al d\u00eda";
                objectArray2 = object2;
                n = 0;
                object5 = object3;
                object4 = object;
                if (object4 != null) break block3;
            }
            object4 = "";
        }
        object = PointsIcon.Earn;
        object2 = "+1 punto";
        object3 = "Mira un anuncio con recompensa desde tu m\u00f3vil Android y suma 1 punto" + (String)object4;
        String string2 = object5;
        objectArray2[n] = new UsageStep(string2, (String)object3, (String)object2, (PointsIcon)((Object)object));
        objectArray[1] = new UsageStep("En escritorio", "Gasta 1 punto para desbloquear un cap\u00edtulo sin esperar", "\u22121 punto", PointsIcon.Desktop);
        objectArray[2] = new UsageStep("En m\u00f3vil y TV", "Gasta 1 punto para saltarte el anuncio de un cap\u00edtulo", "\u22121 punto", PointsIcon.Phone);
        objectArray[3] = new UsageStep("Sincronizaci\u00f3n", "El saldo se comparte entre tus plataformas. Si no ves un cambio, pulsa Sincronizar", "Autom\u00e1tica", PointsIcon.Sync);
        return CollectionsKt.listOf((Object[])objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public static int displayedPoints(int statePoints, boolean serverLoaded, Integer cached) {
        int n;
        if (!serverLoaded && statePoints == 0 && cached != null) {
            void var2_2;
            return var2_2.intValue();
        }
        return n;
    }

    /*
     * WARNING - void declaration
     */
    public static DailyProgress daily(Integer earned, Integer limit, boolean refreshing, boolean serverLoaded, boolean premium) {
        void var3_3;
        void var2_2;
        if (premium) {
            return DailyProgress.NotNeeded.INSTANCE;
        }
        if (earned != null && limit != null && limit > 0) {
            void var1_1;
            Integer n;
            return new DailyProgress.Known(n, var1_1.intValue());
        }
        if (var2_2 != false || var3_3 == false) {
            return DailyProgress.Loading.INSTANCE;
        }
        return DailyProgress.Unavailable.INSTANCE;
    }

    static {
        Object[] objectArray = new String[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "Sin anuncios en los cap\u00edtulos";
        objectArray2[1] = "Sin bloqueos: todo el contenido disponible";
        perks = CollectionsKt.listOf((Object[])objectArray2);
    }
}

