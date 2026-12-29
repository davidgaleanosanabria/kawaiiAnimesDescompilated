/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.ui.profile.AppearanceEditorKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileFrameOption;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceLayout;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceOutcome;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceTarget;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.ControlGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J \u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010#\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R)\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00ca\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006&"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel;", "", "<init>", "()V", "FRAME_COLUMNS", "", "COLOR", "Lkotlin/text/Regex;", "palettes", "", "Lkotlin/Pair;", "", "getPalettes", "()Ljava/util/List;", "effects", "getEffects", "frames", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileFrameOption;", "premium", "", "colorsValid", "draft", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "busy", "canChangePhoto", "styleRow", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "paletteRow", "effectRow", "colorRow", "apply", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceOutcome;", "control", "withColor", "index", "color", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAppearanceLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n777#2:129\n873#2,2:130\n1945#2,3:132\n1745#2:136\n1820#2,3:137\n1745#2:140\n1820#2,3:141\n1745#2:144\n1820#2,3:145\n2208#2,3:148\n296#2,2:151\n1#3:135\n*S KotlinDebug\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModel\n*L\n51#1:129\n51#1:130,2\n53#1:132,3\n57#1:136\n57#1:137,3\n80#1:140\n80#1:141,3\n83#1:144\n83#1:145,3\n86#1:148,3\n110#1:151,2\n*E\n"})
public final class AppearanceModel {
    public static final AppearanceModel INSTANCE = new AppearanceModel();
    private static int FRAME_COLUMNS = 5;
    private static final Regex COLOR = new Regex("^#[0-9a-fA-F]{6}$");
    private static final List<Pair<String, List<String>>> palettes;
    private static final List<Pair<String, String>> effects;
    @JvmField
    private static int $stable;

    private AppearanceModel() {
    }

    private static List<Pair<String, List<String>>> getPalettes() {
        return palettes;
    }

    private static List<Pair<String, String>> getEffects() {
        return effects;
    }

    /*
     * WARNING - void declaration
     */
    private static List<ProfileFrameOption> frames(boolean premium2) {
        void var1_2;
        Iterator iterator;
        if (premium2) {
            return AppearanceEditorKt.getProfileFrameOptions();
        }
        Iterable premium2 = AppearanceEditorKt.getProfileFrameOptions();
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var2_3;
            void var3_4;
            Object element$iv$iv = iterator.next();
            ProfileFrameOption it = (ProfileFrameOption)element$iv$iv;
            if (!ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(var3_4.getId())) continue;
            destination$iv$iv.add(var2_3);
        }
        return (List)var1_2;
    }

    private static boolean colorsValid(ProfileAppearance draft) {
        Intrinsics.checkNotNullParameter((Object)draft, (String)"draft");
        Iterator $this$all$iv = draft.getNameColors();
        if (!($this$all$iv instanceof Collection) || !((Collection)((Object)$this$all$iv)).isEmpty()) {
            Iterator iterator;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object t = iterator.next();
                String it = (String)t;
                if (COLOR.matches((CharSequence)t)) continue;
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public final AppearanceLayout layout(ProfileAppearance draft, boolean premium, boolean busy, boolean canChangePhoto2) {
        List list;
        void var3_4;
        void var2_2;
        void $this$layout_u24lambda_u242;
        Collection collection;
        Object $this$mapTo$iv$iv;
        void $this$map$iv;
        Object object;
        List list2;
        Intrinsics.checkNotNullParameter((Object)draft, (String)"draft");
        Object[] objectArray = new AppearanceControl(AppearanceTarget.Photo, "photo", "Cambiar imagen", false, !busy, null, 40);
        Object object2 = canChangePhoto2 ? objectArray : null;
        boolean bl = premium;
        if (bl) {
            list2 = AppearanceEditorKt.getProfileFrameOptions();
        } else {
            Object canChangePhoto2 = AppearanceEditorKt.getProfileFrameOptions();
            objectArray = new ArrayList();
            canChangePhoto2 = canChangePhoto2.iterator();
            while (canChangePhoto2.hasNext()) {
                Object e = canChangePhoto2.next();
                object = (ProfileFrameOption)e;
                if (!ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(((ProfileFrameOption)object).getId())) continue;
                objectArray.add(e);
            }
            list2 = (List)objectArray;
        }
        objectArray = list2;
        object = object2;
        void canChangePhoto2 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
        while ($this$mapTo$iv$iv.hasNext()) {
            void it;
            Object item$iv$iv = $this$mapTo$iv$iv.next();
            item$iv$iv = (ProfileFrameOption)item$iv$iv;
            collection = destination$iv$iv;
            collection.add(new AppearanceControl(AppearanceTarget.Frame, it.getId(), it.getName(), Intrinsics.areEqual((Object)it.getId(), (Object)draft.getAvatarFrameId()), !busy, null, 32));
        }
        objectArray = CollectionsKt.createListBuilder();
        $this$mapTo$iv$iv = objectArray;
        collection = (List)destination$iv$iv;
        if (premium) {
            boolean bl2 = busy;
            ProfileAppearance profileAppearance = draft;
            Object[] objectArray2 = new AppearanceControl[2];
            Object[] objectArray3 = objectArray2;
            objectArray2[0] = new AppearanceControl(AppearanceTarget.Style, "solid", "S\u00f3lido", Intrinsics.areEqual((Object)profileAppearance.getNameStyleId(), (Object)"solid"), !bl2, null, 32);
            objectArray3[1] = new AppearanceControl(AppearanceTarget.Style, "gradient", "Degradado", Intrinsics.areEqual((Object)profileAppearance.getNameStyleId(), (Object)"gradient"), !bl2, null, 32);
            $this$layout_u24lambda_u242.add(new ControlGroup("Estilo del nombre", CollectionsKt.listOf((Object)CollectionsKt.listOf((Object[])objectArray3))));
        }
        $this$layout_u24lambda_u242.add(new ControlGroup("Paleta", CollectionsKt.listOf(AppearanceModel.paletteRow(busy))));
        $this$layout_u24lambda_u242.add(new ControlGroup("Colores", CollectionsKt.listOf(AppearanceModel.colorRow(draft, premium, busy))));
        if (var2_2 != false) {
            $this$layout_u24lambda_u242.add(new ControlGroup("Efecto", CollectionsKt.listOf(AppearanceModel.effectRow(draft, busy))));
            $this$layout_u24lambda_u242.add(new ControlGroup(null, CollectionsKt.listOf((Object)CollectionsKt.listOf((Object)new AppearanceControl(AppearanceTarget.Animations, "animations", "Animaciones", draft.getAnimationsEnabled(), !busy, null, 32)))));
        }
        List list3 = CollectionsKt.build((List)objectArray);
        Object[] objectArray4 = new AppearanceControl[3];
        objectArray = objectArray4;
        objectArray4[0] = new AppearanceControl(AppearanceTarget.Reset, "reset", "Restablecer", false, !busy, null, 40);
        objectArray[1] = new AppearanceControl(AppearanceTarget.Cancel, "cancel", "Cancelar", false, !busy, null, 40);
        objectArray[2] = new AppearanceControl(AppearanceTarget.Save, "save", "Guardar", false, var3_4 == false && AppearanceModel.colorsValid((ProfileAppearance)((Object)list)), null, 40);
        list = CollectionsKt.listOf((Object[])objectArray);
        List list4 = list3;
        Collection collection2 = collection;
        Object object3 = object;
        return new AppearanceLayout((AppearanceControl)object3, (List<AppearanceControl>)collection2, list4, list);
    }

    /*
     * WARNING - void declaration
     */
    private static List<AppearanceControl> styleRow(ProfileAppearance draft, boolean busy) {
        void var1_1;
        ProfileAppearance profileAppearance;
        Object[] objectArray = new AppearanceControl[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new AppearanceControl(AppearanceTarget.Style, "solid", "S\u00f3lido", Intrinsics.areEqual((Object)draft.getNameStyleId(), (Object)"solid"), !busy, null, 32);
        objectArray2[1] = new AppearanceControl(AppearanceTarget.Style, "gradient", "Degradado", Intrinsics.areEqual((Object)profileAppearance.getNameStyleId(), (Object)"gradient"), var1_1 == false, null, 32);
        return CollectionsKt.listOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static List<AppearanceControl> paletteRow(boolean busy) {
        void var1_1;
        Iterable $this$map$iv = palettes;
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            Object item$iv$iv = object.next();
            item$iv$iv = (Pair)item$iv$iv;
            Collection collection = destination$iv$iv;
            String name = (String)item$iv$iv.component1();
            List colors = (List)item$iv$iv.component2();
            String string2 = name;
            collection.add(new AppearanceControl(AppearanceTarget.Palette, string2, string2, false, !busy, (String)CollectionsKt.first((List)var3_3), 8));
        }
        return (List)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static List<AppearanceControl> effectRow(ProfileAppearance draft, boolean busy) {
        void var2_2;
        Iterable $this$map$iv = effects;
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            Object item$iv$iv = object.next();
            item$iv$iv = (Pair)item$iv$iv;
            Collection collection = destination$iv$iv;
            String id = (String)item$iv$iv.component1();
            String label = (String)item$iv$iv.component2();
            collection.add(new AppearanceControl(AppearanceTarget.Effect, id, label, Intrinsics.areEqual((Object)draft.getNameEffectId(), (Object)id), !busy, null, 32));
        }
        return (List)var2_2;
    }

    /*
     * WARNING - void declaration
     */
    private static List<AppearanceControl> colorRow(ProfileAppearance draft, boolean premium, boolean busy) {
        void var1_1;
        List list;
        List $this$colorRow_u24lambda_u240 = list = CollectionsKt.createListBuilder();
        Iterable $this$forEachIndexed$iv = draft.getNameColors();
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            void color;
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            item$iv = (String)item$iv;
            int index = n;
            $this$colorRow_u24lambda_u240.add(new AppearanceControl(AppearanceTarget.Color, String.valueOf(index), (String)color, false, !busy, (String)color, 8));
        }
        if (var1_1 != false && Intrinsics.areEqual((Object)draft.getNameStyleId(), (Object)"gradient")) {
            void var2_2;
            ProfileAppearance profileAppearance;
            $this$colorRow_u24lambda_u240.add(new AppearanceControl(AppearanceTarget.ToggleThird, "third", profileAppearance.getNameColors().size() == 2 ? "+ Tercer color" : "\u2212 Quitar tercero", false, var2_2 == false, null, 40));
        }
        return CollectionsKt.build((List)list);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static AppearanceOutcome apply(AppearanceControl control, ProfileAppearance draft, boolean premium) {
        Intrinsics.checkNotNullParameter((Object)control, (String)"control");
        Intrinsics.checkNotNullParameter((Object)draft, (String)"draft");
        if (!control.getEnabled()) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[control.getTarget().ordinal()]) {
            case 1: {
                return AppearanceOutcome.ChangePhoto.INSTANCE;
            }
            case 2: {
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, control.getId(), null, null, null, false, 30));
            }
            case 3: {
                if (Intrinsics.areEqual((Object)control.getId(), (Object)"solid")) {
                    v0 = draft;
                    v1 = null;
                    v2 = "solid";
                    v3 = CollectionsKt.listOf((Object)CollectionsKt.first(draft.getNameColors()));
                } else {
                    v0 = draft;
                    v1 = null;
                    v2 = "gradient";
                    if (draft.getNameColors().size() >= 2) {
                        v3 = draft.getNameColors();
                    } else {
                        v4 = new String[2];
                        control = v4;
                        v4[0] = CollectionsKt.first(draft.getNameColors());
                        control[1] = "#B39DDB";
                        v3 = CollectionsKt.listOf((Object[])control);
                    }
                }
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(v0, v1, v2, v3, null, false, 25));
            }
            case 4: {
                premium = AppearanceModel.palettes;
                premium = premium.iterator();
                while (premium.hasNext()) {
                    element$iv = premium.next();
                    var4_5 = (Pair)element$iv;
                    if (!Intrinsics.areEqual((Object)var4_5.getFirst(), (Object)control.getId())) continue;
                    v5 = var3_4;
                    ** GOTO lbl39
                }
                v5 = null;
lbl39:
                // 2 sources

                if ((v6 /* !! */  = (Pair)v5) == null || (v6 /* !! */  = (List)v6 /* !! */ .getSecond()) == null) {
                    return null;
                }
                colors = v6 /* !! */ ;
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, (List)(Intrinsics.areEqual((Object)draft.getNameStyleId(), (Object)"solid") != false ? CollectionsKt.take((Iterable)((Iterable)colors), (int)1) : var0), null, false, 27));
            }
            case 5: {
                return new AppearanceOutcome.PickColor(Integer.parseInt(var0.getId()));
            }
            case 6: {
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, draft.getNameColors().size() == 2 ? CollectionsKt.plus((Collection)draft.getNameColors(), (Object)"#FFFFFF") : CollectionsKt.take((Iterable)draft.getNameColors(), (int)2), null, false, 27));
            }
            case 7: {
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, null, var0.getId(), false, 23));
            }
            case 8: {
                return new AppearanceOutcome.Draft(ProfileAppearance.copy$default$42ed7c4f(draft, null, null, null, null, var1_1.getAnimationsEnabled() == false, 15));
            }
            case 9: {
                return new AppearanceOutcome.Draft(new ProfileAppearance(null, null, null, null, false, 31).forMembership((boolean)var2_2));
            }
            case 10: {
                return AppearanceOutcome.Cancel.INSTANCE;
            }
            case 11: {
                return AppearanceOutcome.Save.INSTANCE;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public static ProfileAppearance withColor(ProfileAppearance draft, int index, String color) {
        void it;
        List list;
        Intrinsics.checkNotNullParameter((Object)draft, (String)"draft");
        Intrinsics.checkNotNullParameter((Object)color, (String)"color");
        ProfileAppearance profileAppearance = list;
        list = CollectionsKt.toMutableList((Collection)profileAppearance.getNameColors());
        List list2 = list;
        ProfileAppearance profileAppearance2 = profileAppearance;
        boolean bl = index >= 0 ? index < ((Collection)it).size() : false;
        if (bl) {
            void var2_2;
            void var1_1;
            list2.set((int)var1_1, var2_2);
        }
        return ProfileAppearance.copy$default$42ed7c4f(profileAppearance2, null, null, list, null, false, 27);
    }

    static {
        Object[] objectArray = new Pair[5];
        Object[] objectArray2 = objectArray;
        Object[] objectArray3 = new String[2];
        Object[] objectArray4 = objectArray3;
        objectArray3[0] = "#F48FB1";
        objectArray4[1] = "#C3B1ED";
        objectArray[0] = TuplesKt.to((Object)"Sakura", (Object)CollectionsKt.listOf((Object[])objectArray4));
        String[] stringArray = new String[2];
        objectArray4 = stringArray;
        stringArray[0] = "#FFE3A3";
        objectArray4[1] = "#DBA854";
        objectArray2[1] = TuplesKt.to((Object)"Oro", (Object)CollectionsKt.listOf((Object[])objectArray4));
        String[] stringArray2 = new String[2];
        objectArray4 = stringArray2;
        stringArray2[0] = "#80E8DF";
        objectArray4[1] = "#93BFFF";
        objectArray2[2] = TuplesKt.to((Object)"Oc\u00e9ano", (Object)CollectionsKt.listOf((Object[])objectArray4));
        String[] stringArray3 = new String[3];
        objectArray4 = stringArray3;
        stringArray3[0] = "#A9E9CD";
        objectArray4[1] = "#C3B1ED";
        objectArray4[2] = "#F4B4D2";
        objectArray2[3] = TuplesKt.to((Object)"Aurora", (Object)CollectionsKt.listOf((Object[])objectArray4));
        String[] stringArray4 = new String[2];
        objectArray4 = stringArray4;
        stringArray4[0] = "#FFFFFF";
        objectArray4[1] = "#C7D2E5";
        objectArray2[4] = TuplesKt.to((Object)"Blanco", (Object)CollectionsKt.listOf((Object[])objectArray4));
        palettes = CollectionsKt.listOf((Object[])objectArray2);
        Pair[] pairArray = new Pair[4];
        objectArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)"none", (Object)"Sin efecto");
        objectArray2[1] = TuplesKt.to((Object)"shimmer", (Object)"Destello");
        objectArray2[2] = TuplesKt.to((Object)"flow", (Object)"Fluido");
        objectArray2[3] = TuplesKt.to((Object)"pulse", (Object)"Resplandor");
        effects = CollectionsKt.listOf((Object[])objectArray2);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AppearanceTarget.values().length];
            try {
                nArray[AppearanceTarget.Photo.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Frame.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Style.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Palette.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Color.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.ToggleThird.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Effect.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Animations.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Reset.ordinal()] = 9;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Cancel.ordinal()] = 10;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceTarget.Save.ordinal()] = 11;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

