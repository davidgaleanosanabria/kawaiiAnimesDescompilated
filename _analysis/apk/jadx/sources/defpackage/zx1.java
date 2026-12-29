package defpackage;

import com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadsKey;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zx1 implements sd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ zx1(byte b) {
        this.D = b;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                return oabVar;
            case 1:
                long j = n02.t;
                return new s02(j, n02.j, n02.u, n02.k, n02.e, n02.w, n02.l, n02.x, n02.m, n02.A, n02.p, n02.B, n02.q, n02.a, n02.g, n02.y, n02.n, n02.z, n02.o, j, n02.f, n02.d, n02.b, n02.h, n02.c, n02.i, n02.r, n02.s, n02.v);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return oabVar;
            case 8:
                return new hz5(2);
            case 9:
            case 10:
                return null;
            case 11:
                throw new IllegalStateException("CompositionLocal LocalOwner not present".toString());
            case 12:
                throw rz1.g("Unexpected call to default provider");
            case 13:
                return oabVar;
            case 14:
                return DebugKey._init_$_anonymous_();
            case 15:
            case 16:
                return oabVar;
            case 17:
                return new LinkedHashMap();
            case 18:
            case 19:
                return null;
            case 20:
                return dx5.a("io.ktor.client.plugins.SaveBody");
            case 21:
                return DownloadsKey._init_$_anonymous_();
            case 22:
                return new mh3("drawable:profile_frame_archangel_illustrated", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/profile_frame_archangel_illustrated.webp"));
            case 23:
                return new mh3("drawable:profile_frame_attack_on_titan_illustrated", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/profile_frame_attack_on_titan_illustrated.webp"));
            case 24:
                return new mh3("drawable:christmas_bethlehem_sky_landscape", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/christmas_bethlehem_sky_landscape.webp"));
            case 25:
                return new mh3("drawable:profile_frame_basic_air", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/profile_frame_basic_air.webp"));
            case 26:
                return new mh3("drawable:profile_frame_basic_bosque_en_flor", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/profile_frame_basic_bosque_en_flor.webp"));
            case 27:
                return new mh3("drawable:profile_frame_basic_corona_solar", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/profile_frame_basic_corona_solar.webp"));
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                return new mh3("drawable:profile_frame_basic_cristal_electrico", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/profile_frame_basic_cristal_electrico.webp"));
            default:
                return new mh3("drawable:profile_frame_basic_earth", rz1.t(-1L, -1L, "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/profile_frame_basic_earth.webp"));
        }
    }
}
