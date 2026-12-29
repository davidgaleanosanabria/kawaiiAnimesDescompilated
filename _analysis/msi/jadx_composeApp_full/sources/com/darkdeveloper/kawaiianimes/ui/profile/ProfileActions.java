package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.key.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileActions.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001f\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rÊ\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileActions;", "", "<init>", "()V", "visible", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "premium", "", "forKey", "key", "Landroidx/compose/ui/input/key/Key;", "forKey-odU-Sow", "(JZ)Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nProfileLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileActions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n777#2:127\n873#2,2:128\n296#2,2:130\n*S KotlinDebug\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileActions\n*L\n110#1:127\n110#1:128,2\n119#1:130,2\n*E\n"})
public final class ProfileActions {
    public static final ProfileActions INSTANCE = new ProfileActions();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: ProfileLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileActions$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileAction.values().length];
            try {
                iArr[ProfileAction.Points.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileAction.Settings.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileAction.Downloads.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileAction.Devices.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ProfileActions() {
    }

    public static List<ProfileAction> visible(boolean premium) {
        boolean z;
        Iterable $this$filterTo$iv$iv = ProfileAction.getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            switch (WhenMappings.$EnumSwitchMapping$0[((ProfileAction) element$iv$iv).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    z = false;
                    break;
                case 4:
                    z = premium;
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: renamed from: forKey-odU-Sow, reason: not valid java name */
    public final ProfileAction m1655forKeyodUSow(long key, boolean premium) {
        Object obj;
        if (!premium && Key.equals-impl0(key, ProfileAction.Points.m1652getKeyEK5gGoQ())) {
            return ProfileAction.Points;
        }
        for (Object element$iv : visible(premium)) {
            if (Key.equals-impl0(((ProfileAction) element$iv).m1652getKeyEK5gGoQ(), key)) {
                obj = element$iv;
                return (ProfileAction) obj;
            }
        }
        obj = null;
        return (ProfileAction) obj;
    }
}
