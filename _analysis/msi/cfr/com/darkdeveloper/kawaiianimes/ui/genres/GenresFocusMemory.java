/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00ca\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresFocusMemory;", "", "<init>", "()V", "slug", "", "getSlug", "()Ljava/lang/String;", "setSlug", "(Ljava/lang/String;)V", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class GenresFocusMemory {
    public static final GenresFocusMemory INSTANCE = new GenresFocusMemory();
    private static String slug;
    @JvmField
    private static int $stable;

    private GenresFocusMemory() {
    }

    public static String getSlug() {
        return slug;
    }

    public static void setSlug(String string2) {
        slug = string2;
    }
}

