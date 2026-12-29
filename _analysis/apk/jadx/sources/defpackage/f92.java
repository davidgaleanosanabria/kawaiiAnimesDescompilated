package defpackage;

import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import org.koin.core.parameter.ParametersHolderKt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f92 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ AnimeDetailKey E;

    public /* synthetic */ f92(AnimeDetailKey animeDetailKey, byte b) {
        this.D = b;
        this.E = animeDetailKey;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        AnimeDetailKey animeDetailKey = this.E;
        switch (b) {
            case 0:
                break;
        }
        return ParametersHolderKt.parametersOf(animeDetailKey);
    }
}
