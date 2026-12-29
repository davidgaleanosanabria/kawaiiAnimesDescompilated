/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.internal.ObjectSerializer
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavKey;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rH\u00d6\u0081\u0004\u00ca\u0001\u0002\b\u000f\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/PasswordRecoveryKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PasswordRecoveryKey
implements AppNavKey {
    public static final PasswordRecoveryKey INSTANCE = new PasswordRecoveryKey();
    private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate;
    @JvmField
    private static int $stable;

    private PasswordRecoveryKey() {
    }

    public final KSerializer<PasswordRecoveryKey> serializer() {
        return (KSerializer)$cachedSerializer$delegate.getValue();
    }

    public final String toString() {
        return "PasswordRecoveryKey";
    }

    public final int hashCode() {
        return -112378361;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean equals(Object other) {
        void var1_1;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordRecoveryKey)) {
            return false;
        }
        PasswordRecoveryKey cfr_ignored_0 = (PasswordRecoveryKey)var1_1;
        return true;
    }

    private static /* synthetic */ KSerializer get$cachedSerializer() {
        return (KSerializer)$cachedSerializer$delegate.getValue();
    }

    static {
        $cachedSerializer$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.PasswordRecoveryKey", (Object)INSTANCE, new Annotation[0]));
    }
}

