package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastDevicePreference.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\nÊ\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference;", "", "<init>", "()V", "identity", "", "value", "sameReceiver", "", "first", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "second", "choices", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference$Choices;", "devices", "", "lastDevice", "Choices", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCastDevicePreference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastDevicePreference.kt\ncom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1#2:39\n1855#3,8:40\n296#3,2:48\n296#3,2:50\n*S KotlinDebug\n*F\n+ 1 CastDevicePreference.kt\ncom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference\n*L\n21#1:40,8\n26#1:48,2\n23#1:50,2\n*E\n"})
public final class CastDevicePreference {
    public static final CastDevicePreference INSTANCE = new CastDevicePreference();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: CastDevicePreference.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference$Choices.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference$Choices;", "", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "lastDevice", "<init>", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;)V", "getDevices", "()Ljava/util/List;", "getLastDevice", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Choices {
        private final List<CastDevice> devices;
        private final CastDevice lastDevice;

        @JvmField
        private static int $stable;

        private List<CastDevice> component1() {
            return this.devices;
        }

        private CastDevice component2() {
            return this.lastDevice;
        }

        private static Choices copy(List<CastDevice> devices, CastDevice lastDevice) {
            Intrinsics.checkNotNullParameter(devices, "devices");
            return new Choices(devices, lastDevice);
        }

        public final String toString() {
            return "Choices(devices=" + this.devices + ", lastDevice=" + this.lastDevice + ")";
        }

        public final int hashCode() {
            return (this.devices.hashCode() * 31) + (this.lastDevice == null ? 0 : this.lastDevice.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Choices)) {
                return false;
            }
            Choices choices = (Choices) other;
            return Intrinsics.areEqual(this.devices, choices.devices) && Intrinsics.areEqual(this.lastDevice, choices.lastDevice);
        }

        static {
            int i = CastDevice.$stable;
        }

        public Choices(List<CastDevice> list, CastDevice lastDevice) {
            Intrinsics.checkNotNullParameter(list, "devices");
            this.devices = list;
            this.lastDevice = lastDevice;
        }

        public final List<CastDevice> getDevices() {
            return this.devices;
        }

        public final CastDevice getLastDevice() {
            return this.lastDevice;
        }

        private static /* synthetic */ Choices copy$default$3c0d9b27(Choices choices, List list, CastDevice castDevice, int i) {
            if ((i & 1) != 0) {
                list = choices.devices;
            }
            if ((i & 2) != 0) {
                castDevice = choices.lastDevice;
            }
            List list2 = list;
            Intrinsics.checkNotNullParameter(list2, "devices");
            return new Choices(list2, castDevice);
        }
    }

    private CastDevicePreference() {
    }

    private static String identity(String value) {
        String lowerCase = StringsKt.trim(value).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String it = StringsKt.removePrefix(lowerCase, "uuid:");
        return new Regex("[0-9a-f]{32}").matches(StringsKt.replace$default(it, "-", "", false, 4, (Object) null)) ? StringsKt.replace$default(it, "-", "", false, 4, (Object) null) : it;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    private boolean sameReceiver(CastDevice first, CastDevice second) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        String address = first.getAddress();
        if (address != null) {
            String string = StringsKt.trim(address).toString();
            if (string != null) {
                String strRemoveSurrounding = StringsKt.removeSurrounding(string, "[", "]");
                if (strRemoveSurrounding != null) {
                    String lowerCase = strRemoveSurrounding.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        str = lowerCase.length() > 0 ? lowerCase : null;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        String a = str;
        String address2 = second.getAddress();
        if (address2 != null) {
            String string2 = StringsKt.trim(address2).toString();
            if (string2 != null) {
                String strRemoveSurrounding2 = StringsKt.removeSurrounding(string2, "[", "]");
                if (strRemoveSurrounding2 != null) {
                    String lowerCase2 = strRemoveSurrounding2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 != null) {
                        str2 = lowerCase2.length() > 0 ? lowerCase2 : null;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
            } else {
                str2 = null;
            }
        } else {
            str2 = null;
        }
        String b = str2;
        if (a != null && b != null) {
            return Intrinsics.areEqual(a, b);
        }
        String id = identity(first.getStableId());
        return (id.length() > 0) && Intrinsics.areEqual(id, identity(second.getStableId()));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    public static Choices choices(List<CastDevice> devices, CastDevice lastDevice) {
        CastDevice castDevice;
        CastDevice castDeviceChoices$preferred;
        Object obj;
        Intrinsics.checkNotNullParameter(devices, "devices");
        List<CastDevice> $this$distinctBy$iv = devices;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            CastDevice it = (CastDevice) e$iv;
            if (set$iv.add(TuplesKt.to(it.getType(), it.getStableId()))) {
                list$iv.add(e$iv);
            }
        }
        final ArrayList unique = list$iv;
        if (lastDevice != null) {
            Iterator it2 = unique.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object element$iv = it2.next();
                    CastDevice it3 = (CastDevice) element$iv;
                    if (it3.getType() == lastDevice.getType() && Intrinsics.areEqual(it3.getStableId(), lastDevice.getStableId())) {
                        obj = element$iv;
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            castDevice = (CastDevice) obj;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            CastDevice p0 = castDevice;
            castDeviceChoices$preferred = choices$preferred(unique, p0);
            if (castDeviceChoices$preferred == null) {
                castDeviceChoices$preferred = lastDevice;
            }
        } else {
            castDeviceChoices$preferred = lastDevice;
        }
        final CastDevice preferredLast = castDeviceChoices$preferred;
        final Comparator comparator = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference$choices$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                CastDevice it4 = (CastDevice) t;
                CastDevice.DeviceType type = it4.getType();
                CastDevice castDevice2 = preferredLast;
                Boolean boolValueOf = Boolean.valueOf((type == (castDevice2 != null ? castDevice2.getType() : null) && Intrinsics.areEqual(it4.getStableId(), preferredLast.getStableId())) ? false : true);
                CastDevice it5 = (CastDevice) t2;
                CastDevice.DeviceType type2 = it5.getType();
                CastDevice castDevice3 = preferredLast;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf((type2 == (castDevice3 != null ? castDevice3.getType() : null) && Intrinsics.areEqual(it5.getStableId(), preferredLast.getStableId())) ? false : true));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference$choices$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare == 0) {
                    CastDevice it4 = (CastDevice) t;
                    String lowerCase = CastDevicePreference.choices$preferred(unique, it4).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String str = lowerCase;
                    CastDevice it5 = (CastDevice) t2;
                    String lowerCase2 = CastDevicePreference.choices$preferred(unique, it5).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(str, lowerCase2);
                }
                return previousCompare;
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference$choices$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                CastDevice it4 = (CastDevice) t2;
                return ComparisonsKt.compareValues(((CastDevice) t).getType() == CastDevice.DeviceType.CHROMECAST ? (Comparable) 0 : (Comparable) 1, it4.getType() == CastDevice.DeviceType.CHROMECAST ? (Comparable) 0 : (Comparable) 1);
            }
        };
        final Comparator comparator4 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference$choices$$inlined$thenBy$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator3.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                String lowerCase = ((CastDevice) t).getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str = lowerCase;
                CastDevice it4 = (CastDevice) t2;
                String lowerCase2 = it4.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(str, lowerCase2);
            }
        };
        List sorted = CollectionsKt.sortedWith(unique, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference$choices$$inlined$thenBy$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator4.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                CastDevice it4 = (CastDevice) t2;
                return ComparisonsKt.compareValues(((CastDevice) t).getStableId(), it4.getStableId());
            }
        });
        return new Choices(sorted, preferredLast);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CastDevice choices$preferred(List<CastDevice> list, CastDevice device) {
        Object obj;
        if (device.getType() == CastDevice.DeviceType.DLNA) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    CastDevice it2 = (CastDevice) element$iv;
                    if (it2.getType() == CastDevice.DeviceType.CHROMECAST && INSTANCE.sameReceiver(device, it2)) {
                        obj = element$iv;
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            CastDevice castDevice = (CastDevice) obj;
            if (castDevice != null) {
                return castDevice;
            }
        }
        return device;
    }
}
