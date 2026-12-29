package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: RemoteProfileFrames.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 52\u00020\u0001:\u000245B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rBU\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010'\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001b\u0002\b3¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016Ê\u0001\u0002\b7Ê\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0002¨\u00066"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "", "kind", "", "x", "", "y", "argb", "", "radius", "angle", "phase", "<init>", "(Ljava/lang/String;FFJFFF)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;FFJFFFLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKind", "()Ljava/lang/String;", "getX", "()F", "getY", "getArgb", "()J", "getRadius", "getAngle", "getPhase", "isSupported", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class RemoteFrameEffect {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String kind;
    private final float x;
    private final float y;
    private final long argb;
    private final float radius;
    private final float angle;
    private final float phase;

    @JvmField
    private static int $stable;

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

    private static RemoteFrameEffect copy(String kind, float x, float y, long argb, float radius, float angle, float phase) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new RemoteFrameEffect(kind, x, y, argb, radius, angle, phase);
    }

    public final String toString() {
        String str = this.kind;
        float f = this.x;
        float f2 = this.y;
        long j = this.argb;
        float f3 = this.radius;
        float f4 = this.angle;
        float f5 = this.phase;
        return "RemoteFrameEffect(kind=" + str + ", x=" + f + ", y=" + f2 + ", argb=" + j + ", radius=" + str + ", angle=" + f3 + ", phase=" + f4 + ")";
    }

    public final int hashCode() {
        return (((((((((((this.kind.hashCode() * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + Long.hashCode(this.argb)) * 31) + Float.hashCode(this.radius)) * 31) + Float.hashCode(this.angle)) * 31) + Float.hashCode(this.phase);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteFrameEffect)) {
            return false;
        }
        RemoteFrameEffect remoteFrameEffect = (RemoteFrameEffect) other;
        return Intrinsics.areEqual(this.kind, remoteFrameEffect.kind) && Float.compare(this.x, remoteFrameEffect.x) == 0 && Float.compare(this.y, remoteFrameEffect.y) == 0 && this.argb == remoteFrameEffect.argb && Float.compare(this.radius, remoteFrameEffect.radius) == 0 && Float.compare(this.angle, remoteFrameEffect.angle) == 0 && Float.compare(this.phase, remoteFrameEffect.phase) == 0;
    }

    /* JADX INFO: compiled from: RemoteProfileFrames.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RemoteFrameEffect> serializer() {
            return RemoteFrameEffect$$serializer.INSTANCE;
        }
    }

    private RemoteFrameEffect(String kind, float x, float y, long argb, float radius, float angle, float phase) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.x = x;
        this.y = y;
        this.argb = argb;
        this.radius = radius;
        this.angle = angle;
        this.phase = phase;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(RemoteFrameEffect self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.kind);
        output.encodeFloatElement(serialDesc, 1, self.x);
        output.encodeFloatElement(serialDesc, 2, self.y);
        output.encodeLongElement(serialDesc, 3, self.argb);
        output.encodeFloatElement(serialDesc, 4, self.radius);
        output.encodeFloatElement(serialDesc, 5, self.angle);
        output.encodeFloatElement(serialDesc, 6, self.phase);
    }

    public /* synthetic */ RemoteFrameEffect(int seen0, String kind, float x, float y, long argb, float radius, float angle, float phase) {
        if (127 != (127 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 127, RemoteFrameEffect$$serializer.INSTANCE.getDescriptor());
        }
        this.kind = kind;
        this.x = x;
        this.y = y;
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
        if (!RemoteProfileFramesKt.effectKinds.contains(this.kind)) {
            return false;
        }
        float f = this.x;
        boolean z = 0.0f <= f && f <= 1.0f;
        if (!z) {
            return false;
        }
        float f2 = this.y;
        boolean z2 = 0.0f <= f2 && f2 <= 1.0f;
        if (!z2 || this.radius <= 0.0f || this.radius > 0.35f) {
            return false;
        }
        long j = this.argb;
        boolean z3 = 0 <= j && j < 4294967296L;
        if (!z3) {
            return false;
        }
        float f3 = this.angle;
        boolean z4 = -6.3f <= f3 && f3 <= 6.3f;
        if (!z4) {
            return false;
        }
        float f4 = this.phase;
        boolean z5 = 0.0f <= f4 && f4 <= 1.0f;
        return z5;
    }

    private static /* synthetic */ RemoteFrameEffect copy$default$5fde84b2(RemoteFrameEffect remoteFrameEffect, String str, float f, float f2, long j, float f3, float f4, float f5, int i) {
        if ((i & 1) != 0) {
            str = remoteFrameEffect.kind;
        }
        if ((i & 2) != 0) {
            f = remoteFrameEffect.x;
        }
        if ((i & 4) != 0) {
            f2 = remoteFrameEffect.y;
        }
        if ((i & 8) != 0) {
            j = remoteFrameEffect.argb;
        }
        if ((i & 16) != 0) {
            f3 = remoteFrameEffect.radius;
        }
        if ((i & 32) != 0) {
            f4 = remoteFrameEffect.angle;
        }
        if ((i & 64) != 0) {
            f5 = remoteFrameEffect.phase;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "kind");
        return new RemoteFrameEffect(str2, f, f2, j, f3, f4, f5);
    }
}
