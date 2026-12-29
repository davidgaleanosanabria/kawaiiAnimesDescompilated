/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameEffect$;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFramesKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 52\u00020\u0001:\u000245B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0004\b\f\u0010\rBU\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\f\u0010\u0012J\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\bH\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010'\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010)\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010*\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001b\u0002\b3\u00a2\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016\u00ca\u0001\u0002\b7\u00ca\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00066"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "", "kind", "", "x", "", "y", "argb", "", "radius", "angle", "phase", "<init>", "(Ljava/lang/String;FFJFFF)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;FFJFFFLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKind", "()Ljava/lang/String;", "getX", "()F", "getY", "getArgb", "()J", "getRadius", "getAngle", "getPhase", "isSupported", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class RemoteFrameEffect {
    public static final Companion Companion = new Companion(0);
    private final String kind;
    private final float x;
    private final float y;
    private final long argb;
    private final float radius;
    private final float angle;
    private final float phase;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private RemoteFrameEffect(String kind, float x, float y, long argb, float radius, float angle, float phase) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)kind, (String)"kind");
        this.kind = var1_1;
        this.x = var2_2;
        this.y = var3_3;
        this.argb = argb;
        this.radius = radius;
        this.angle = angle;
        this.phase = phase;
    }

    public final String getKind() {
        return this.kind;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final long getArgb() {
        return this.argb;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final float getPhase() {
        return this.phase;
    }

    public final boolean isSupported() {
        if (RemoteProfileFramesKt.access$getEffectKinds$p().contains(this.kind)) {
            float f = this.x;
            boolean bl = 0.0f <= f ? f <= 1.0f : false;
            if (bl) {
                f = this.y;
                boolean bl2 = 0.0f <= f ? f <= 1.0f : false;
                if (bl2 && this.radius > 0.0f && this.radius <= 0.35f) {
                    long l = this.argb;
                    boolean bl3 = 0L <= l ? l < 0x100000000L : false;
                    if (bl3) {
                        float f2 = this.angle;
                        boolean bl4 = -6.3f <= f2 ? f2 <= 6.3f : false;
                        if (bl4) {
                            f2 = this.phase;
                            boolean bl5 = 0.0f <= f2 ? f2 <= 1.0f : false;
                            if (bl5) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private String component1() {
        return this.kind;
    }

    private float component2() {
        return this.x;
    }

    private float component3() {
        return this.y;
    }

    private long component4() {
        return this.argb;
    }

    private float component5() {
        return this.radius;
    }

    private float component6() {
        return this.angle;
    }

    private float component7() {
        return this.phase;
    }

    /*
     * WARNING - void declaration
     */
    private static RemoteFrameEffect copy(String kind, float x, float y, long argb, float radius, float angle, float phase) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)kind, (String)"kind");
        return new RemoteFrameEffect(string2, (float)var1_1, (float)var2_2, (long)var3_3, radius, angle, phase);
    }

    private static /* synthetic */ RemoteFrameEffect copy$default$5fde84b2(RemoteFrameEffect object, String string2, float f, float f2, long l, float f3, float f4, float f5, int n) {
        if ((n & 1) != 0) {
            string2 = ((RemoteFrameEffect)object).kind;
        }
        if ((n & 2) != 0) {
            f = ((RemoteFrameEffect)object).x;
        }
        if ((n & 4) != 0) {
            f2 = ((RemoteFrameEffect)object).y;
        }
        if ((n & 8) != 0) {
            l = ((RemoteFrameEffect)object).argb;
        }
        if ((n & 0x10) != 0) {
            f3 = ((RemoteFrameEffect)object).radius;
        }
        if ((n & 0x20) != 0) {
            f4 = ((RemoteFrameEffect)object).angle;
        }
        if ((n & 0x40) != 0) {
            f5 = ((RemoteFrameEffect)object).phase;
        }
        float f6 = f;
        float f7 = f2;
        float f8 = f5;
        float f9 = f4;
        f2 = f3;
        long l2 = l;
        f = f7;
        float f10 = f6;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"kind");
        return new RemoteFrameEffect((String)object, f10, f, l2, f2, f9, f8);
    }

    public final String toString() {
        return "RemoteFrameEffect(kind=" + this.kind + ", x=" + this.x + ", y=" + this.y + ", argb=" + this.argb + ", radius=" + this.radius + ", angle=" + this.angle + ", phase=" + this.phase + ")";
    }

    public final int hashCode() {
        int n = this.kind.hashCode();
        n = n * 31 + Float.hashCode(this.x);
        n = n * 31 + Float.hashCode(this.y);
        n = n * 31 + Long.hashCode(this.argb);
        n = n * 31 + Float.hashCode(this.radius);
        n = n * 31 + Float.hashCode(this.angle);
        n = n * 31 + Float.hashCode(this.phase);
        return n;
    }

    public final boolean equals(Object other) {
        RemoteFrameEffect remoteFrameEffect;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteFrameEffect)) {
            return false;
        }
        remoteFrameEffect = remoteFrameEffect;
        if (!Intrinsics.areEqual((Object)this.kind, (Object)remoteFrameEffect.kind)) {
            return false;
        }
        if (Float.compare(this.x, remoteFrameEffect.x) != 0) {
            return false;
        }
        if (Float.compare(this.y, remoteFrameEffect.y) != 0) {
            return false;
        }
        if (this.argb != remoteFrameEffect.argb) {
            return false;
        }
        if (Float.compare(this.radius, remoteFrameEffect.radius) != 0) {
            return false;
        }
        if (Float.compare(this.angle, remoteFrameEffect.angle) != 0) {
            return false;
        }
        return Float.compare(this.phase, remoteFrameEffect.phase) == 0;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(RemoteFrameEffect self, CompositeEncoder output, SerialDescriptor serialDesc) {
        RemoteFrameEffect remoteFrameEffect;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.kind);
        output.encodeFloatElement(serialDesc, 1, self.x);
        output.encodeFloatElement(serialDesc, 2, self.y);
        output.encodeLongElement(serialDesc, 3, self.argb);
        output.encodeFloatElement(serialDesc, 4, self.radius);
        output.encodeFloatElement(serialDesc, 5, self.angle);
        var1_1.encodeFloatElement((SerialDescriptor)var2_2, 6, remoteFrameEffect.phase);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ RemoteFrameEffect(int seen0, String kind, float x, float y, long argb, float radius, float angle, float phase) {
        void var3_3;
        void var2_2;
        if (127 != (0x7F & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)127, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.kind = var2_2;
        this.x = var3_3;
        this.y = y;
        this.argb = argb;
        this.radius = radius;
        this.angle = angle;
        this.phase = phase;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<RemoteFrameEffect> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

