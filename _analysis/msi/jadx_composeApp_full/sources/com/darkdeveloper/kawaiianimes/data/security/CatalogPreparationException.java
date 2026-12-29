package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: CatalogPreparationException.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogPreparationException.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogPreparationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "stage", "", "requestId", "httpStatus", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "diagnosticCode", "getDiagnosticCode", "()Ljava/lang/String;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCatalogPreparationException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CatalogPreparationException.kt\ncom/darkdeveloper/kawaiianimes/data/security/CatalogPreparationException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,15:1\n1#2:16\n*E\n"})
public final class CatalogPreparationException extends RuntimeException {
    private final String diagnosticCode;

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CatalogPreparationException(String stage, String requestId, Integer httpStatus) {
        super("Catalog preparation " + stage);
        Intrinsics.checkNotNullParameter(stage, "stage");
        StringBuilder $this$diagnosticCode_u24lambda_u240 = new StringBuilder();
        String str = Boolean.valueOf(new Regex("P0[1-8]").matches(stage)).booleanValue() ? stage : null;
        $this$diagnosticCode_u24lambda_u240.append(str == null ? "P00" : str);
        if (httpStatus != null) {
            int it = httpStatus.intValue();
            boolean z = 100 <= it && it < 600;
            Integer num = z ? httpStatus : null;
            if (num != null) {
                $this$diagnosticCode_u24lambda_u240.append("-H" + num.intValue());
            }
        }
        if (requestId != null) {
            String it2 = new Regex("[a-f0-9]{32}").matches(requestId) ? requestId : null;
            if (it2 != null) {
                $this$diagnosticCode_u24lambda_u240.append("-" + it2);
            }
        }
        this.diagnosticCode = $this$diagnosticCode_u24lambda_u240.toString();
    }

    private /* synthetic */ CatalogPreparationException(String str, String str2, Integer num, int i) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num);
    }

    public final String getDiagnosticCode() {
        return this.diagnosticCode;
    }
}
