package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtractionResult.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007Ê\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0000¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "", "<init>", "()V", "Success", "Error", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Success;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public abstract class ExtractionResult {

    @JvmField
    private static int $stable;

    public /* synthetic */ ExtractionResult(byte b) {
        this();
    }

    private ExtractionResult() {
    }

    /* JADX INFO: compiled from: ExtractionResult.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Success.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Success;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "streamUrl", "", "headers", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getStreamUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Success extends ExtractionResult {
        private final String streamUrl;
        private final Map<String, String> headers;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.streamUrl;
        }

        private Map<String, String> component2() {
            return this.headers;
        }

        private static Success copy(String streamUrl, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Success(streamUrl, headers);
        }

        public final String toString() {
            return "Success(streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
        }

        public final int hashCode() {
            return (this.streamUrl.hashCode() * 31) + this.headers.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.streamUrl, success.streamUrl) && Intrinsics.areEqual(this.headers, success.headers);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String streamUrl, Map<String, String> map) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
            Intrinsics.checkNotNullParameter(map, "headers");
            this.streamUrl = streamUrl;
            this.headers = map;
        }

        private /* synthetic */ Success(String str, Map map, int i) {
            this(str, (i & 2) != 0 ? MapsKt.emptyMap() : map);
        }

        public final String getStreamUrl() {
            return this.streamUrl;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        private static /* synthetic */ Success copy$default$3ab8b675(Success success, String str, Map map, int i) {
            if ((i & 1) != 0) {
                str = success.streamUrl;
            }
            if ((i & 2) != 0) {
                map = success.headers;
            }
            String str2 = str;
            Map map2 = map;
            Intrinsics.checkNotNullParameter(str2, "streamUrl");
            Intrinsics.checkNotNullParameter(map2, "headers");
            return new Success(str2, map2);
        }
    }

    /* JADX INFO: compiled from: ExtractionResult.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "type", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "message", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;Ljava/lang/String;)V", "getType", "()Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Error extends ExtractionResult {
        private final ExtractionErrorType type;
        private final String message;

        @JvmField
        private static int $stable;

        private ExtractionErrorType component1() {
            return this.type;
        }

        private String component2() {
            return this.message;
        }

        private static Error copy(ExtractionErrorType type, String message) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(type, message);
        }

        public final String toString() {
            return "Error(type=" + this.type + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            return (this.type.hashCode() * 31) + this.message.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.type == error.type && Intrinsics.areEqual(this.message, error.message);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(ExtractionErrorType type, String message) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(message, "message");
            this.type = type;
            this.message = message;
        }

        public final ExtractionErrorType getType() {
            return this.type;
        }

        public final String getMessage() {
            return this.message;
        }

        private static /* synthetic */ Error copy$default$e7232a2(Error error, ExtractionErrorType extractionErrorType, String str, int i) {
            if ((i & 1) != 0) {
                extractionErrorType = error.type;
            }
            if ((i & 2) != 0) {
                str = error.message;
            }
            ExtractionErrorType extractionErrorType2 = extractionErrorType;
            String str2 = str;
            Intrinsics.checkNotNullParameter(extractionErrorType2, "type");
            Intrinsics.checkNotNullParameter(str2, "message");
            return new Error(extractionErrorType2, str2);
        }
    }
}
