/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogPreparationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "stage", "", "requestId", "httpStatus", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "diagnosticCode", "getDiagnosticCode", "()Ljava/lang/String;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nCatalogPreparationException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CatalogPreparationException.kt\ncom/darkdeveloper/kawaiianimes/data/security/CatalogPreparationException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,15:1\n1#2:16\n*E\n"})
public final class CatalogPreparationException
extends RuntimeException {
    private final String diagnosticCode;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private CatalogPreparationException(String stage, String requestId, Integer httpStatus) {
        void var2_2;
        Object object;
        void var3_3;
        CharSequence it;
        void $this$diagnosticCode_u24lambda_u240;
        void var1_1;
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)stage, (String)"stage");
        super("Catalog preparation " + stage);
        StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
        CatalogPreparationException catalogPreparationException = this;
        void var6_7 = var1_1;
        void var7_10 = $this$diagnosticCode_u24lambda_u240;
        it = it;
        Object object2 = Boolean.valueOf(new Regex("P0[1-8]").matches(it)) != false ? var1_1 : null;
        if (object2 == null) {
            object2 = "P00";
        }
        var7_10.append((String)object2);
        Object object3 = var3_3;
        if (object3 != null) {
            var1_1 = object3;
            int it2 = ((Number)object3).intValue();
            if ((object3 = (100 <= it2 ? it2 < 600 : false) ? var1_1 : null) != null) {
                it2 = ((Number)object3).intValue();
                $this$diagnosticCode_u24lambda_u240.append("-H" + it2);
            }
        }
        if ((object = var2_2) != null) {
            var1_1 = object;
            CharSequence it3 = object;
            it3 = (CharSequence)object;
            if ((object = new Regex("[a-f0-9]{32}").matches(it3) ? var1_1 : null) != null) {
                it3 = object;
                $this$diagnosticCode_u24lambda_u240.append("-" + (String)it3);
            }
        }
        catalogPreparationException.diagnosticCode = stringBuilder.toString();
    }

    private /* synthetic */ CatalogPreparationException(String string2, String string3, Integer n, int n2) {
        if ((n2 & 2) != 0) {
            string3 = null;
        }
        if ((n2 & 4) != 0) {
            n = null;
        }
        this(string2, string3, n);
    }

    public final String getDiagnosticCode() {
        return this.diagnosticCode;
    }
}

