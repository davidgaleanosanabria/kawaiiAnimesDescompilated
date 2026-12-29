package com.darkdeveloper.kawaiianimes.data.remote.api;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: KawaiiApiService.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/ApiException.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "statusCode", "", "cooldownSeconds", "dailyLimit", "earnedToday", "leftToday", "problemCode", "meta", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getStatusCode", "()I", "getCooldownSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDailyLimit", "getEarnedToday", "getLeftToday", "getProblemCode", "()Ljava/lang/String;", "getMeta", "()Lkotlinx/serialization/json/JsonObject;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ApiException extends Exception {
    private final int statusCode;
    private final Integer cooldownSeconds;
    private final Integer dailyLimit;
    private final Integer earnedToday;
    private final Integer leftToday;
    private final String problemCode;
    private final JsonObject meta;

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiException(String message, int statusCode, Integer cooldownSeconds, Integer dailyLimit, Integer earnedToday, Integer leftToday, String problemCode, JsonObject meta) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = statusCode;
        this.cooldownSeconds = cooldownSeconds;
        this.dailyLimit = dailyLimit;
        this.earnedToday = earnedToday;
        this.leftToday = leftToday;
        this.problemCode = problemCode;
        this.meta = meta;
    }

    private /* synthetic */ ApiException(String str, int i, Integer num, Integer num2, Integer num3, Integer num4, String str2, JsonObject jsonObject, int i2) {
        this(str, i, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : num3, (i2 & 32) != 0 ? null : num4, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : jsonObject);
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
