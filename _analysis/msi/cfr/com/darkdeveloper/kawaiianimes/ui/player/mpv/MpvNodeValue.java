/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f\u00a8\u0006\u0010\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "", "Empty", "Text", "Flag", "Integer", "Decimal", "ArrayValue", "MapValue", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$ArrayValue;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Decimal;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Empty;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Flag;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Integer;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$MapValue;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Text;", "KawaiiAnimesKMP:composeApp"})
public sealed interface MpvNodeValue {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$ArrayValue;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "values", "", "<init>", "(Ljava/util/List;)V", "getValues", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class ArrayValue
    implements MpvNodeValue {
        private final List<MpvNodeValue> values;
        @JvmField
        public static final int $stable = 8;

        /*
         * WARNING - void declaration
         */
        public ArrayValue(List<? extends MpvNodeValue> values) {
            void var1_1;
            Intrinsics.checkNotNullParameter(values, (String)"values");
            this.values = var1_1;
        }

        public final List<MpvNodeValue> getValues() {
            return this.values;
        }

        public final List<MpvNodeValue> component1() {
            return this.values;
        }

        /*
         * WARNING - void declaration
         */
        public final ArrayValue copy(List<? extends MpvNodeValue> values) {
            void var1_1;
            Intrinsics.checkNotNullParameter(values, (String)"values");
            return new ArrayValue((List<? extends MpvNodeValue>)var1_1);
        }

        public static /* synthetic */ ArrayValue copy$default(ArrayValue arrayValue, List list, int n, Object object) {
            if ((n & 1) != 0) {
                list = arrayValue.values;
            }
            return arrayValue.copy(list);
        }

        public final String toString() {
            return "ArrayValue(values=" + this.values + ")";
        }

        public final int hashCode() {
            return ((Object)this.values).hashCode();
        }

        public final boolean equals(Object other) {
            ArrayValue arrayValue;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ArrayValue)) {
                return false;
            }
            arrayValue = arrayValue;
            return Intrinsics.areEqual(this.values, arrayValue.values);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Decimal;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "value", "", "<init>", "(D)V", "getValue", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Decimal
    implements MpvNodeValue {
        private final double value;
        @JvmField
        public static final int $stable;

        /*
         * WARNING - void declaration
         */
        public Decimal(double value) {
            void var1_1;
            this.value = var1_1;
        }

        public final double getValue() {
            return this.value;
        }

        public final double component1() {
            return this.value;
        }

        /*
         * WARNING - void declaration
         */
        public final Decimal copy(double value) {
            void var1_1;
            return new Decimal((double)var1_1);
        }

        public static /* synthetic */ Decimal copy$default(Decimal decimal, double d, int n, Object object) {
            if ((n & 1) != 0) {
                d = decimal.value;
            }
            return decimal.copy(d);
        }

        public final String toString() {
            return "Decimal(value=" + this.value + ")";
        }

        public final int hashCode() {
            return Double.hashCode(this.value);
        }

        public final boolean equals(Object other) {
            Decimal decimal;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decimal)) {
                return false;
            }
            decimal = decimal;
            return Double.compare(this.value, decimal.value) == 0;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Empty;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Empty
    implements MpvNodeValue {
        public static final Empty INSTANCE = new Empty();
        @JvmField
        public static final int $stable;

        private Empty() {
        }

        public final String toString() {
            return "Empty";
        }

        public final int hashCode() {
            return -748130959;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Empty)) {
                return false;
            }
            Empty cfr_ignored_0 = (Empty)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0083\u0004J\n\u0010\r\u001a\u00020\u000eH\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Flag;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Flag
    implements MpvNodeValue {
        private final boolean value;
        @JvmField
        public static final int $stable;

        /*
         * WARNING - void declaration
         */
        public Flag(boolean value) {
            void var1_1;
            this.value = var1_1;
        }

        public final boolean getValue() {
            return this.value;
        }

        public final boolean component1() {
            return this.value;
        }

        /*
         * WARNING - void declaration
         */
        public final Flag copy(boolean value) {
            void var1_1;
            return new Flag((boolean)var1_1);
        }

        public static /* synthetic */ Flag copy$default(Flag flag, boolean bl, int n, Object object) {
            if ((n & 1) != 0) {
                bl = flag.value;
            }
            return flag.copy(bl);
        }

        public final String toString() {
            return "Flag(value=" + this.value + ")";
        }

        public final int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public final boolean equals(Object other) {
            Flag flag;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flag)) {
                return false;
            }
            flag = flag;
            return this.value == flag.value;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Integer;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "value", "", "<init>", "(J)V", "getValue", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Integer
    implements MpvNodeValue {
        private final long value;
        @JvmField
        public static final int $stable;

        /*
         * WARNING - void declaration
         */
        public Integer(long value) {
            void var1_1;
            this.value = var1_1;
        }

        public final long getValue() {
            return this.value;
        }

        public final long component1() {
            return this.value;
        }

        /*
         * WARNING - void declaration
         */
        public final Integer copy(long value) {
            void var1_1;
            return new Integer((long)var1_1);
        }

        public static /* synthetic */ Integer copy$default(Integer integer, long l, int n, Object object) {
            if ((n & 1) != 0) {
                l = integer.value;
            }
            return integer.copy(l);
        }

        public final String toString() {
            return "Integer(value=" + this.value + ")";
        }

        public final int hashCode() {
            return Long.hashCode(this.value);
        }

        public final boolean equals(Object other) {
            Integer integer;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Integer)) {
                return false;
            }
            integer = integer;
            return this.value == integer.value;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u00c6\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u00c6\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004H\u00d6\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$MapValue;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "values", "", "", "<init>", "(Ljava/util/Map;)V", "getValues", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class MapValue
    implements MpvNodeValue {
        private final Map<String, MpvNodeValue> values;
        @JvmField
        public static final int $stable = 8;

        /*
         * WARNING - void declaration
         */
        public MapValue(Map<String, ? extends MpvNodeValue> values) {
            void var1_1;
            Intrinsics.checkNotNullParameter(values, (String)"values");
            this.values = var1_1;
        }

        public final Map<String, MpvNodeValue> getValues() {
            return this.values;
        }

        public final Map<String, MpvNodeValue> component1() {
            return this.values;
        }

        /*
         * WARNING - void declaration
         */
        public final MapValue copy(Map<String, ? extends MpvNodeValue> values) {
            void var1_1;
            Intrinsics.checkNotNullParameter(values, (String)"values");
            return new MapValue((Map<String, ? extends MpvNodeValue>)var1_1);
        }

        public static /* synthetic */ MapValue copy$default(MapValue mapValue, Map map2, int n, Object object) {
            if ((n & 1) != 0) {
                map2 = mapValue.values;
            }
            return mapValue.copy(map2);
        }

        public final String toString() {
            return "MapValue(values=" + this.values + ")";
        }

        public final int hashCode() {
            return ((Object)this.values).hashCode();
        }

        public final boolean equals(Object other) {
            MapValue mapValue;
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapValue)) {
                return false;
            }
            mapValue = mapValue;
            return Intrinsics.areEqual(this.values, mapValue.values);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue$Text;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Text
    implements MpvNodeValue {
        private final String value;
        @JvmField
        public static final int $stable;

        /*
         * WARNING - void declaration
         */
        public Text(String value) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            this.value = var1_1;
        }

        public final String getValue() {
            return this.value;
        }

        public final String component1() {
            return this.value;
        }

        /*
         * WARNING - void declaration
         */
        public final Text copy(String value) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            return new Text((String)var1_1);
        }

        public static /* synthetic */ Text copy$default(Text text, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string2 = text.value;
            }
            return text.copy(string2);
        }

        public final String toString() {
            return "Text(value=" + this.value + ")";
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final boolean equals(Object other) {
            Text text;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            text = text;
            return Intrinsics.areEqual((Object)this.value, (Object)text.value);
        }
    }
}

