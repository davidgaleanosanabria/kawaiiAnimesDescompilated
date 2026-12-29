package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PremiumEntitlementVerifier.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifier.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fJ#\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifier;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "verify", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "entitlement", "", "sessionToken", "nowEpochSeconds", "", "authenticate", "authenticate$KawaiiAnimesKMP_composeApp", "decodeBase64Url", "", "value", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPremiumEntitlementVerifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumEntitlementVerifier.kt\ncom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n2091#2,3:100\n222#3:103\n222#3:104\n1#4:105\n*S KotlinDebug\n*F\n+ 1 PremiumEntitlementVerifier.kt\ncom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifier\n*L\n56#1:100,3\n59#1:103\n72#1:104\n*E\n"})
public final class PremiumEntitlementVerifier {
    public static final PremiumEntitlementVerifier INSTANCE = new PremiumEntitlementVerifier();
    private static final Json json = JsonKt.Json$default((Json) null, PremiumEntitlementVerifier::json$lambda$0, 1, (Object) null);

    @JvmField
    private static int $stable;

    private PremiumEntitlementVerifier() {
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(false);
        return Unit.INSTANCE;
    }

    public final PremiumEntitlementClaims verify(String entitlement, String sessionToken, long nowEpochSeconds) {
        PremiumEntitlementClaims it = authenticate$KawaiiAnimesKMP_composeApp(entitlement, sessionToken);
        if (it == null) {
            return null;
        }
        if (it.getIat() <= nowEpochSeconds + 120 && it.getNbf() <= nowEpochSeconds + 120 && it.getExp() > nowEpochSeconds) {
            return it;
        }
        return null;
    }

    private static byte[] decodeBase64Url(String value) {
        int padding = (4 - (value.length() % 4)) % 4;
        return Base64.decode$default(Base64.Default.getUrlSafe(), value + StringsKt.repeat("=", padding), 0, 0, 6, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x020b  */
    public final PremiumEntitlementClaims authenticate$KawaiiAnimesKMP_composeApp(String entitlement, String sessionToken) {
        boolean z;
        Object obj;
        boolean z2;
        String str = entitlement;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        String str2 = sessionToken;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        List parts = StringsKt.split$default(entitlement, new char[]{'.'}, false, 0, 6, (Object) null);
        if (parts.size() != 3) {
            return null;
        }
        List $this$any$iv = parts;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (StringsKt.isBlank((String) it.next())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            PremiumEntitlementVerifier premiumEntitlementVerifier = this;
            Json this_$iv = json;
            String string$iv = StringsKt.decodeToString(decodeBase64Url((String) parts.get(0)));
            this_$iv.getSerializersModule();
            PremiumEntitlementHeader header = (PremiumEntitlementHeader) this_$iv.decodeFromString(PremiumEntitlementHeader.INSTANCE.serializer(), string$iv);
            if (!Intrinsics.areEqual(header.getAlg(), "RS256") || !Intrinsics.areEqual(header.getKid(), "v3-2026-01") || !Intrinsics.areEqual(header.getTyp(), "KAP")) {
                return null;
            }
            byte[] signedContent = StringsKt.encodeToByteArray(parts.get(0) + "." + parts.get(1));
            byte[] signature = decodeBase64Url((String) parts.get(2));
            if (!PremiumEntitlementCrypto_desktopKt.verifyPremiumEntitlementSignature(signedContent, signature)) {
                return null;
            }
            Json this_$iv2 = json;
            String string$iv2 = StringsKt.decodeToString(decodeBase64Url((String) parts.get(1)));
            this_$iv2.getSerializersModule();
            PremiumEntitlementClaims claims = (PremiumEntitlementClaims) this_$iv2.decodeFromString(PremiumEntitlementClaims.INSTANCE.serializer(), string$iv2);
            byte[] bArrEncodeToByteArray = StringsKt.encodeToByteArray(sessionToken);
            Intrinsics.checkNotNullParameter(bArrEncodeToByteArray, "value");
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrEncodeToByteArray);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            String tokenConfirmation = ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
                return PremiumEntitlementVerifierKt.toHex$lambda$0(v0);
            }, 30, (Object) null);
            if (Intrinsics.areEqual(claims.getIss(), "kawaii-animes-api-v3") && Intrinsics.areEqual(claims.getAud(), "kawaii-animes-app") && claims.getProtocol() == 27 && Intrinsics.areEqual(claims.getTier(), "premium")) {
                if (!StringsKt.isBlank(claims.getSub())) {
                    if (!(!StringsKt.isBlank(claims.getJti())) || !StringsKt.equals(claims.getCnf(), tokenConfirmation, true) || claims.getIat() < 0 || claims.getNbf() > claims.getIat() + 120 || claims.getExp() <= claims.getIat()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            boolean valid = z2;
            obj = Result.constructor-impl(valid ? claims : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        return (PremiumEntitlementClaims) (Result.isFailure-impl(obj2) ? null : obj2);
    }
}
