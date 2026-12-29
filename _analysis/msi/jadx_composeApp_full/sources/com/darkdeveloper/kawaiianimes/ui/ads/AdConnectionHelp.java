package com.darkdeveloper.kawaiianimes.ui.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: AdConnectionHelp.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/ads/AdConnectionHelp.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\b\u0012\b\b\t\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/ads/AdConnectionHelp;", "", "<init>", "()V", "BLOCKED_TITLE", "", "STEPS", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class AdConnectionHelp {
    private static AdConnectionHelp INSTANCE;
    private static String BLOCKED_TITLE = "La conexión de anuncios está bloqueada";
    private static String STEPS = "1. Si usas AdAway u otro bloqueador, excluye Kawaii Animes del filtro o pausa el bloqueo.\n\n2. Si tu DNS privado filtra anuncios, cambia a uno sin filtrado. Después vuelve a Kawaii.";

    @JvmField
    private static int $stable;

    static {
        new AdConnectionHelp();
    }

    private AdConnectionHelp() {
    }
}
