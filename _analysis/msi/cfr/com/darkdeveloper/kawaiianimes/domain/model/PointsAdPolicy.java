/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/PointsAdPolicy;", "", "<init>", "()V", "MAX_CONSECUTIVE_ADS", "", "COOLDOWN_SECONDS", "DAILY_AD_CAP", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PointsAdPolicy {
    private static PointsAdPolicy INSTANCE;
    private static int MAX_CONSECUTIVE_ADS = 2;
    private static int COOLDOWN_SECONDS = 600;
    private static int DAILY_AD_CAP = 20;
    @JvmField
    private static int $stable;

    private PointsAdPolicy() {
    }

    static {
        new PointsAdPolicy();
    }
}

