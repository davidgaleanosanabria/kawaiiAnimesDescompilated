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
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007\u00a8\u0006\b\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue;", "", "Text", "Integer", "Flag", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue$Flag;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue$Integer;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue$Text;", "KawaiiAnimesKMP:composeApp"})
public sealed interface MpvNamedValue {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0083\u0004J\n\u0010\r\u001a\u00020\u000eH\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue$Flag;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Flag
    implements MpvNamedValue {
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

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue$Integer;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue;", "value", "", "<init>", "(J)V", "getValue", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Integer
    implements MpvNamedValue {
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

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue$Text;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Text
    implements MpvNamedValue {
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

