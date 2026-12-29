package defpackage;

import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import org.koin.core.parameter.ParametersHolderKt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d92 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ GenreResultsKey E;

    public /* synthetic */ d92(GenreResultsKey genreResultsKey, byte b) {
        this.D = b;
        this.E = genreResultsKey;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        GenreResultsKey genreResultsKey = this.E;
        switch (b) {
            case 0:
                break;
        }
        return ParametersHolderKt.parametersOf(genreResultsKey);
    }
}
