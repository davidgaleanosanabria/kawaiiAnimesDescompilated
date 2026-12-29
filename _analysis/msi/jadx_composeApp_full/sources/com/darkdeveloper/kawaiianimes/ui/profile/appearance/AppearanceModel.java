package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.ui.profile.AppearanceEditorKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileFrameOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: AppearanceLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J \u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010#\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rÊ\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel;", "", "<init>", "()V", "FRAME_COLUMNS", "", "COLOR", "Lkotlin/text/Regex;", "palettes", "", "Lkotlin/Pair;", "", "getPalettes", "()Ljava/util/List;", "effects", "getEffects", "frames", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileFrameOption;", "premium", "", "colorsValid", "draft", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "busy", "canChangePhoto", "styleRow", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "paletteRow", "effectRow", "colorRow", "apply", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "control", "withColor", "index", "color", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAppearanceLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n777#2:129\n873#2,2:130\n1945#2,3:132\n1745#2:136\n1820#2,3:137\n1745#2:140\n1820#2,3:141\n1745#2:144\n1820#2,3:145\n2208#2,3:148\n296#2,2:151\n1#3:135\n*S KotlinDebug\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel\n*L\n51#1:129\n51#1:130,2\n53#1:132,3\n57#1:136\n57#1:137,3\n80#1:140\n80#1:141,3\n83#1:144\n83#1:145,3\n86#1:148,3\n110#1:151,2\n*E\n"})
public final class AppearanceModel {
    private static int FRAME_COLUMNS = 5;

    @JvmField
    private static int $stable;
    public static final AppearanceModel INSTANCE = new AppearanceModel();
    private static final Regex COLOR = new Regex("^#[0-9a-fA-F]{6}$");
    private static final List<Pair<String, List<String>>> palettes = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Sakura", CollectionsKt.listOf(new String[]{"#F48FB1", "#C3B1ED"})), TuplesKt.to("Oro", CollectionsKt.listOf(new String[]{"#FFE3A3", "#DBA854"})), TuplesKt.to("Océano", CollectionsKt.listOf(new String[]{"#80E8DF", "#93BFFF"})), TuplesKt.to("Aurora", CollectionsKt.listOf(new String[]{"#A9E9CD", "#C3B1ED", "#F4B4D2"})), TuplesKt.to("Blanco", CollectionsKt.listOf(new String[]{"#FFFFFF", "#C7D2E5"}))});
    private static final List<Pair<String, String>> effects = CollectionsKt.listOf(new Pair[]{TuplesKt.to("none", "Sin efecto"), TuplesKt.to("shimmer", "Destello"), TuplesKt.to("flow", "Fluido"), TuplesKt.to("pulse", "Resplandor")});

    /* JADX INFO: compiled from: AppearanceLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppearanceTarget.values().length];
            try {
                iArr[AppearanceTarget.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppearanceTarget.Frame.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppearanceTarget.Style.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppearanceTarget.Palette.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppearanceTarget.Color.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AppearanceTarget.ToggleThird.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AppearanceTarget.Effect.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AppearanceTarget.Animations.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AppearanceTarget.Reset.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AppearanceTarget.Cancel.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AppearanceTarget.Save.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AppearanceModel() {
    }

    private static List<Pair<String, List<String>>> getPalettes() {
        return palettes;
    }

    private static List<Pair<String, String>> getEffects() {
        return effects;
    }

    private static List<ProfileFrameOption> frames(boolean premium) {
        if (premium) {
            return AppearanceEditorKt.getProfileFrameOptions();
        }
        Iterable $this$filterTo$iv$iv = AppearanceEditorKt.getProfileFrameOptions();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ProfileFrameOption it = (ProfileFrameOption) element$iv$iv;
            ProfileAppearance.Companion companion = ProfileAppearance.INSTANCE;
            if (ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(it.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    private static boolean colorsValid(ProfileAppearance draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Iterable<String> $this$all$iv = draft.getNameColors();
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            for (String it : $this$all$iv) {
                if (!COLOR.matches(it)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final AppearanceLayout layout(ProfileAppearance draft, boolean premium, boolean busy, boolean canChangePhoto) {
        ArrayList profileFrameOptions;
        Intrinsics.checkNotNullParameter(draft, "draft");
        AppearanceControl appearanceControl = canChangePhoto ? new AppearanceControl(AppearanceTarget.Photo, "photo", "Cambiar imagen", false, !busy, null, 40) : null;
        if (premium) {
            profileFrameOptions = AppearanceEditorKt.getProfileFrameOptions();
        } else {
            List<ProfileFrameOption> profileFrameOptions2 = AppearanceEditorKt.getProfileFrameOptions();
            ArrayList arrayList = new ArrayList();
            for (Object obj : profileFrameOptions2) {
                ProfileFrameOption profileFrameOption = (ProfileFrameOption) obj;
                ProfileAppearance.Companion companion = ProfileAppearance.INSTANCE;
                if (ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(profileFrameOption.getId())) {
                    arrayList.add(obj);
                }
            }
            profileFrameOptions = arrayList;
        }
        Iterable $this$map$iv = profileFrameOptions;
        AppearanceControl appearanceControl2 = appearanceControl;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProfileFrameOption it = (ProfileFrameOption) item$iv$iv;
            destination$iv$iv.add(new AppearanceControl(AppearanceTarget.Frame, it.getId(), it.getName(), Intrinsics.areEqual(it.getId(), draft.getAvatarFrameId()), !busy, null, 32));
        }
        ArrayList arrayList2 = (List) destination$iv$iv;
        List $this$layout_u24lambda_u242 = CollectionsKt.createListBuilder();
        if (premium) {
            AppearanceControl[] appearanceControlArr = new AppearanceControl[2];
            appearanceControlArr[0] = new AppearanceControl(AppearanceTarget.Style, "solid", "Sólido", Intrinsics.areEqual(draft.getNameStyleId(), "solid"), !busy, null, 32);
            appearanceControlArr[1] = new AppearanceControl(AppearanceTarget.Style, "gradient", "Degradado", Intrinsics.areEqual(draft.getNameStyleId(), "gradient"), !busy, null, 32);
            $this$layout_u24lambda_u242.add(new ControlGroup("Estilo del nombre", CollectionsKt.listOf(CollectionsKt.listOf(appearanceControlArr))));
        }
        $this$layout_u24lambda_u242.add(new ControlGroup("Paleta", CollectionsKt.listOf(paletteRow(busy))));
        $this$layout_u24lambda_u242.add(new ControlGroup("Colores", CollectionsKt.listOf(colorRow(draft, premium, busy))));
        if (premium) {
            $this$layout_u24lambda_u242.add(new ControlGroup("Efecto", CollectionsKt.listOf(effectRow(draft, busy))));
            $this$layout_u24lambda_u242.add(new ControlGroup(null, CollectionsKt.listOf(CollectionsKt.listOf(new AppearanceControl(AppearanceTarget.Animations, "animations", "Animaciones", draft.getAnimationsEnabled(), !busy, null, 32)))));
        }
        Unit unit = Unit.INSTANCE;
        List listBuild = CollectionsKt.build($this$layout_u24lambda_u242);
        AppearanceControl[] appearanceControlArr2 = new AppearanceControl[3];
        appearanceControlArr2[0] = new AppearanceControl(AppearanceTarget.Reset, "reset", "Restablecer", false, !busy, null, 40);
        appearanceControlArr2[1] = new AppearanceControl(AppearanceTarget.Cancel, "cancel", "Cancelar", false, !busy, null, 40);
        appearanceControlArr2[2] = new AppearanceControl(AppearanceTarget.Save, "save", "Guardar", false, !busy && colorsValid(draft), null, 40);
        return new AppearanceLayout(appearanceControl2, arrayList2, listBuild, CollectionsKt.listOf(appearanceControlArr2));
    }

    private static List<AppearanceControl> styleRow(ProfileAppearance draft, boolean busy) {
        AppearanceControl[] appearanceControlArr = new AppearanceControl[2];
        appearanceControlArr[0] = new AppearanceControl(AppearanceTarget.Style, "solid", "Sólido", Intrinsics.areEqual(draft.getNameStyleId(), "solid"), !busy, null, 32);
        appearanceControlArr[1] = new AppearanceControl(AppearanceTarget.Style, "gradient", "Degradado", Intrinsics.areEqual(draft.getNameStyleId(), "gradient"), !busy, null, 32);
        return CollectionsKt.listOf(appearanceControlArr);
    }

    private static List<AppearanceControl> paletteRow(boolean busy) {
        Iterable $this$map$iv = palettes;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            String name = (String) pair.component1();
            List colors = (List) pair.component2();
            destination$iv$iv.add(new AppearanceControl(AppearanceTarget.Palette, name, name, false, !busy, (String) CollectionsKt.first(colors), 8));
        }
        return (List) destination$iv$iv;
    }

    private static List<AppearanceControl> effectRow(ProfileAppearance draft, boolean busy) {
        Iterable $this$map$iv = effects;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            String id = (String) pair.component1();
            String label = (String) pair.component2();
            destination$iv$iv.add(new AppearanceControl(AppearanceTarget.Effect, id, label, Intrinsics.areEqual(draft.getNameEffectId(), id), !busy, null, 32));
        }
        return (List) destination$iv$iv;
    }

    private static List<AppearanceControl> colorRow(ProfileAppearance draft, boolean premium, boolean busy) {
        List $this$colorRow_u24lambda_u240 = CollectionsKt.createListBuilder();
        Iterable $this$forEachIndexed$iv = draft.getNameColors();
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String color = (String) item$iv;
            $this$colorRow_u24lambda_u240.add(new AppearanceControl(AppearanceTarget.Color, String.valueOf(index), color, false, !busy, color, 8));
        }
        if (premium && Intrinsics.areEqual(draft.getNameStyleId(), "gradient")) {
            $this$colorRow_u24lambda_u240.add(new AppearanceControl(AppearanceTarget.ToggleThird, "third", draft.getNameColors().size() == 2 ? "+ Tercer color" : "− Quitar tercero", false, !busy, null, 40));
        }
        return CollectionsKt.build($this$colorRow_u24lambda_u240);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static AppearanceOutcome apply(AppearanceControl control, ProfileAppearance draft, boolean premium) throws NoWhenBranchMatchedException {
        Object obj;
        List colors;
        ProfileAppearance profileAppearance;
        String str;
        String str2;
        List<String> nameColors;
        Intrinsics.checkNotNullParameter(control, "control");
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (!control.getEnabled()) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[control.getTarget().ordinal()]) {
            case 1:
                return AppearanceOutcome.ChangePhoto.INSTANCE;
            case 2:
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, control.getId(), null, null, null, false, 30));
            case 3:
                if (Intrinsics.areEqual(control.getId(), "solid")) {
                    profileAppearance = draft;
                    str = null;
                    str2 = "solid";
                    nameColors = CollectionsKt.listOf(CollectionsKt.first(draft.getNameColors()));
                } else {
                    profileAppearance = draft;
                    str = null;
                    str2 = "gradient";
                    nameColors = draft.getNameColors().size() >= 2 ? draft.getNameColors() : CollectionsKt.listOf(new String[]{CollectionsKt.first(draft.getNameColors()), "#B39DDB"});
                }
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(profileAppearance, str, str2, nameColors, null, false, 25));
            case 4:
                Iterator<T> it = palettes.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (Intrinsics.areEqual(((Pair) element$iv).getFirst(), control.getId())) {
                            obj = element$iv;
                        }
                    } else {
                        obj = null;
                    }
                }
                Pair pair = (Pair) obj;
                if (pair == null || (colors = (List) pair.getSecond()) == null) {
                    return null;
                }
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, Intrinsics.areEqual(draft.getNameStyleId(), "solid") ? CollectionsKt.take(colors, 1) : colors, null, false, 27));
            case 5:
                return new AppearanceOutcome.PickColor(Integer.parseInt(control.getId()));
            case 6:
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, draft.getNameColors().size() == 2 ? CollectionsKt.plus(draft.getNameColors(), "#FFFFFF") : CollectionsKt.take(draft.getNameColors(), 2), null, false, 27));
            case 7:
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, null, control.getId(), false, 23));
            case 8:
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, null, null, !draft.getAnimationsEnabled(), 15));
            case 9:
                return new AppearanceOutcome.Draft(new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31).forMembership(premium));
            case 10:
                return AppearanceOutcome.Cancel.INSTANCE;
            case 11:
                return AppearanceOutcome.Save.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static ProfileAppearance withColor(ProfileAppearance draft, int index, String color) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(color, "color");
        List it = CollectionsKt.toMutableList(draft.getNameColors());
        boolean z = index >= 0 && index < it.size();
        if (z) {
            it.set(index, color);
        }
        Unit unit = Unit.INSTANCE;
        return ProfileAppearance.copy$default$42ed7c4f(draft, null, null, it, null, false, 27);
    }
}
