/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference;", "", "<init>", "()V", "identity", "", "value", "sameReceiver", "", "first", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "second", "choices", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference$Choices;", "devices", "", "lastDevice", "Choices", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nCastDevicePreference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastDevicePreference.kt\ncom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1#2:39\n1855#3,8:40\n296#3,2:48\n296#3,2:50\n*S KotlinDebug\n*F\n+ 1 CastDevicePreference.kt\ncom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference\n*L\n21#1:40,8\n26#1:48,2\n23#1:50,2\n*E\n"})
public final class CastDevicePreference {
    public static final CastDevicePreference INSTANCE = new CastDevicePreference();
    @JvmField
    private static int $stable;

    private CastDevicePreference() {
    }

    private static String identity(String value) {
        String string2;
        String string3 = ((Object)StringsKt.trim((CharSequence)value)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String it = StringsKt.removePrefix((String)string3, (CharSequence)"uuid:");
        CharSequence charSequence = StringsKt.replace$default((String)it, (String)"-", (String)"", (boolean)false, (int)4, null);
        if (new Regex("[0-9a-f]{32}").matches(charSequence)) {
            return StringsKt.replace$default((String)it, (String)"-", (String)"", (boolean)false, (int)4, null);
        }
        return string2;
    }

    /*
     * Unable to fully structure code
     */
    private boolean sameReceiver(CastDevice first, CastDevice second) {
        Intrinsics.checkNotNullParameter((Object)first, (String)"first");
        Intrinsics.checkNotNullParameter((Object)second, (String)"second");
        v0 = first.getAddress();
        if (v0 == null || (v0 = StringsKt.trim((CharSequence)v0).toString()) == null || (v0 = StringsKt.removeSurrounding((String)v0, (CharSequence)"[", (CharSequence)"]")) == null) ** GOTO lbl-1000
        v1 = v0.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toLowerCase(...)");
        v0 = v1;
        if (v1 != null) {
            var3_3 = v0;
            var4_4 = v0;
            v2 = ((CharSequence)v0).length() > 0 ? var3_3 : null;
        } else lbl-1000:
        // 2 sources

        {
            v2 = a = null;
        }
        if ((v3 = second.getAddress()) == null || (v3 = StringsKt.trim((CharSequence)v3).toString()) == null || (v3 = StringsKt.removeSurrounding((String)v3, (CharSequence)"[", (CharSequence)"]")) == null) ** GOTO lbl-1000
        v4 = v3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"toLowerCase(...)");
        v3 = v4;
        if (v4 != null) {
            var4_4 = v3;
            var5_5 = v3;
            v5 = ((CharSequence)v3).length() > 0 ? var4_4 : null;
        } else lbl-1000:
        // 2 sources

        {
            v5 = b = null;
        }
        if (a != null && b != null) {
            return Intrinsics.areEqual((Object)var3_3, b);
        }
        id = CastDevicePreference.identity(first.getStableId());
        return ((CharSequence)id).length() > 0 != false && Intrinsics.areEqual((Object)var1_1, (Object)CastDevicePreference.identity(var2_2.getStableId())) != false;
    }

    /*
     * WARNING - void declaration
     */
    public static Choices choices(List<CastDevice> devices, CastDevice lastDevice) {
        void var1_1;
        void var3_3;
        List list;
        CastDevice preferredLast;
        CastDevice castDevice;
        List unique;
        block9: {
            block8: {
                void var2_2;
                CastDevice castDevice2;
                CastDevice element$iv;
                Intrinsics.checkNotNullParameter(devices, (String)"devices");
                Object $this$distinctBy$iv = devices;
                HashSet<Pair> set$iv = new HashSet<Pair>();
                ArrayList<List> list$iv = new ArrayList<List>();
                $this$distinctBy$iv = $this$distinctBy$iv.iterator();
                while ($this$distinctBy$iv.hasNext()) {
                    List e$iv = $this$distinctBy$iv.next();
                    CastDevice it = (CastDevice)((Object)e$iv);
                    Pair key$iv = TuplesKt.to((Object)((Object)it.getType()), (Object)it.getStableId());
                    if (!set$iv.add(key$iv)) continue;
                    list$iv.add(e$iv);
                }
                unique = list$iv;
                CastDevice castDevice3 = lastDevice;
                if (castDevice3 != null) {
                    CastDevice castDevice4;
                    block7: {
                        CastDevice last = castDevice3;
                        $this$distinctBy$iv = unique;
                        Iterator iterator = $this$distinctBy$iv.iterator();
                        while (iterator.hasNext()) {
                            element$iv = iterator.next();
                            CastDevice it = element$iv;
                            if (!(it.getType() == last.getType() && Intrinsics.areEqual((Object)it.getStableId(), (Object)last.getStableId()))) continue;
                            castDevice4 = element$iv;
                            break block7;
                        }
                        castDevice4 = null;
                    }
                    castDevice2 = castDevice4;
                } else {
                    castDevice2 = null;
                }
                element$iv = castDevice2;
                castDevice = castDevice2;
                if (castDevice2 == null) break block8;
                CastDevice p0 = castDevice;
                castDevice = CastDevicePreference.choices$preferred(unique, (CastDevice)var2_2);
                if (castDevice != null) break block9;
            }
            castDevice = preferredLast;
        }
        preferredLast = castDevice;
        Comparator comparator = new Comparator(preferredLast){
            private /* synthetic */ CastDevice $preferredLast$inlined;
            {
                this.$preferredLast$inlined = castDevice;
            }

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                CastDevice it = (CastDevice)a;
                CastDevice castDevice = this.$preferredLast$inlined;
                boolean bl = it.getType() != (castDevice != null ? castDevice.getType() : null) || !Intrinsics.areEqual((Object)it.getStableId(), (Object)this.$preferredLast$inlined.getStableId());
                it = (CastDevice)((Object)comparable);
                comparable = Boolean.valueOf(bl);
                CastDevice castDevice2 = this.$preferredLast$inlined;
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Boolean.valueOf(it.getType() != (castDevice2 != null ? castDevice2.getType() : null) || !Intrinsics.areEqual((Object)var1_1.getStableId(), (Object)this.$preferredLast$inlined.getStableId())));
            }
        };
        comparator = new Comparator(comparator, list){
            private /* synthetic */ Comparator $this_thenBy;
            private /* synthetic */ List $unique$inlined;
            {
                void var1_1;
                this.$this_thenBy = var1_1;
                this.$unique$inlined = list;
            }

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                int previousCompare = this.$this_thenBy.compare(a, b);
                if (previousCompare != 0) {
                    void var3_3;
                    return (int)var3_3;
                }
                CastDevice it = (CastDevice)a;
                String string2 = CastDevicePreference.access$choices$preferred(this.$unique$inlined, it).getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                it = (CastDevice)((Object)comparable);
                comparable = (Comparable)((Object)string2);
                String string3 = CastDevicePreference.access$choices$preferred(this.$unique$inlined, (CastDevice)var1_1).getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
            }
        };
        comparator = new Comparator(comparator){
            private /* synthetic */ Comparator $this_thenBy;
            {
                void var1_1;
                this.$this_thenBy = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                int previousCompare = this.$this_thenBy.compare(a, b);
                if (previousCompare != 0) {
                    void var3_3;
                    return (int)var3_3;
                }
                Comparable comparable2 = ((CastDevice)(a = (CastDevice)a)).getType() == CastDevice.DeviceType.CHROMECAST ? (Comparable)Integer.valueOf(0) : (Comparable)Integer.valueOf(1);
                CastDevice it = (CastDevice)((Object)comparable);
                comparable = comparable2;
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)(var1_1.getType() == CastDevice.DeviceType.CHROMECAST ? (Comparable)Integer.valueOf(0) : (Comparable)Integer.valueOf(1)));
            }
        };
        comparator = new Comparator(comparator){
            private /* synthetic */ Comparator $this_thenBy;
            {
                void var1_1;
                this.$this_thenBy = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                int previousCompare = this.$this_thenBy.compare(a, b);
                if (previousCompare != 0) {
                    void var3_3;
                    return (int)var3_3;
                }
                a = (CastDevice)a;
                String string2 = ((CastDevice)a).getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                CastDevice it = (CastDevice)((Object)comparable);
                comparable = (Comparable)((Object)string2);
                String string3 = var1_1.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
            }
        };
        List sorted = CollectionsKt.sortedWith((Iterable)unique, (Comparator)new Comparator(comparator){
            private /* synthetic */ Comparator $this_thenBy;
            {
                void var1_1;
                this.$this_thenBy = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                int previousCompare = this.$this_thenBy.compare(a, b);
                if (previousCompare != 0) {
                    void var3_3;
                    return (int)var3_3;
                }
                a = (CastDevice)a;
                CastDevice it = (CastDevice)((Object)comparable);
                comparable = (Comparable)((Object)((CastDevice)a).getStableId());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)var1_1.getStableId())));
            }
        });
        return new Choices((List<CastDevice>)var3_3, (CastDevice)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final CastDevice choices$preferred(List<CastDevice> unique, CastDevice device) {
        CastDevice castDevice;
        block5: {
            void var1_1;
            block4: {
                Object v0;
                block3: {
                    Object object;
                    if (device.getType() != CastDevice.DeviceType.DLNA) break block4;
                    object = (Iterable)object;
                    object = object.iterator();
                    while (object.hasNext()) {
                        void var2_2;
                        void var3_3;
                        Object element$iv = object.next();
                        CastDevice it = (CastDevice)element$iv;
                        if (!(it.getType() == CastDevice.DeviceType.CHROMECAST && INSTANCE.sameReceiver(device, (CastDevice)var3_3))) continue;
                        v0 = var2_2;
                        break block3;
                    }
                    v0 = null;
                }
                if ((castDevice = (CastDevice)v0) != null) break block5;
            }
            castDevice = var1_1;
        }
        return castDevice;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ CastDevice access$choices$preferred(List unique, CastDevice device) {
        void var1_1;
        return CastDevicePreference.choices$preferred(unique, (CastDevice)var1_1);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevicePreference$Choices;", "", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "lastDevice", "<init>", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;)V", "getDevices", "()Ljava/util/List;", "getLastDevice", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Choices {
        private final List<CastDevice> devices;
        private final CastDevice lastDevice;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Choices(List<CastDevice> devices, CastDevice lastDevice) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(devices, (String)"devices");
            this.devices = var1_1;
            this.lastDevice = var2_2;
        }

        public final List<CastDevice> getDevices() {
            return this.devices;
        }

        public final CastDevice getLastDevice() {
            return this.lastDevice;
        }

        private List<CastDevice> component1() {
            return this.devices;
        }

        private CastDevice component2() {
            return this.lastDevice;
        }

        /*
         * WARNING - void declaration
         */
        private static Choices copy(List<CastDevice> devices, CastDevice lastDevice) {
            void var1_1;
            List<CastDevice> list;
            Intrinsics.checkNotNullParameter(devices, (String)"devices");
            return new Choices(list, (CastDevice)var1_1);
        }

        private static /* synthetic */ Choices copy$default$3c0d9b27(Choices object, List object2, CastDevice castDevice, int n) {
            if ((n & 1) != 0) {
                object2 = ((Choices)object).devices;
            }
            if ((n & 2) != 0) {
                castDevice = ((Choices)object).lastDevice;
            }
            List<CastDevice> list = object2;
            object2 = castDevice;
            object = list;
            Intrinsics.checkNotNullParameter(list, (String)"devices");
            return new Choices((List<CastDevice>)object, (CastDevice)object2);
        }

        public final String toString() {
            return "Choices(devices=" + this.devices + ", lastDevice=" + this.lastDevice + ")";
        }

        public final int hashCode() {
            int n = ((Object)this.devices).hashCode();
            n = n * 31 + (this.lastDevice == null ? 0 : this.lastDevice.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            Choices choices;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Choices)) {
                return false;
            }
            choices = choices;
            if (!Intrinsics.areEqual(this.devices, choices.devices)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.lastDevice, (Object)choices.lastDevice);
        }
    }
}

