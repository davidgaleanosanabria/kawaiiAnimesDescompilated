/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.json.JsonObject
 */
package com.darkdeveloper.kawaiianimes.data.remote.api;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "statusCode", "", "cooldownSeconds", "dailyLimit", "earnedToday", "leftToday", "problemCode", "meta", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getStatusCode", "()I", "getCooldownSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDailyLimit", "getEarnedToday", "getLeftToday", "getProblemCode", "()Ljava/lang/String;", "getMeta", "()Lkotlinx/serialization/json/JsonObject;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiException
extends Exception {
    private final int statusCode;
    private final Integer cooldownSeconds;
    private final Integer dailyLimit;
    private final Integer earnedToday;
    private final Integer leftToday;
    private final String problemCode;
    private final JsonObject meta;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ApiException(String message, int statusCode, Integer cooldownSeconds, Integer dailyLimit, Integer earnedToday, Integer leftToday, String problemCode, JsonObject meta) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        super((String)var1_1);
        this.statusCode = var2_2;
        this.cooldownSeconds = var3_3;
        this.dailyLimit = dailyLimit;
        this.earnedToday = earnedToday;
        this.leftToday = leftToday;
        this.problemCode = problemCode;
        this.meta = meta;
    }

    private /* synthetic */ ApiException(String string2, int n, Integer n2, Integer n3, Integer n4, Integer n5, String string3, JsonObject jsonObject, int n6) {
        if ((n6 & 4) != 0) {
            n2 = null;
        }
        if ((n6 & 8) != 0) {
            n3 = null;
        }
        if ((n6 & 0x10) != 0) {
            n4 = null;
        }
        if ((n6 & 0x20) != 0) {
            n5 = null;
        }
        if ((n6 & 0x40) != 0) {
            string3 = null;
        }
        if ((n6 & 0x80) != 0) {
            jsonObject = null;
        }
        this(string2, n, n2, n3, n4, n5, string3, jsonObject);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final Integer getCooldownSeconds() {
        return this.cooldownSeconds;
    }

    public final Integer getDailyLimit() {
        return this.dailyLimit;
    }

    public final Integer getEarnedToday() {
        return this.earnedToday;
    }

    public final Integer getLeftToday() {
        return this.leftToday;
    }

    public final String getProblemCode() {
        return this.problemCode;
    }

    public final JsonObject getMeta() {
        return this.meta;
    }
}

