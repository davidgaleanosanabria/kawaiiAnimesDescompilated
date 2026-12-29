/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.io.encoding.Base64
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementClaims;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementCrypto_desktopKt;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementHeader;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementVerifierKt;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fJ#\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000\u00a2\u0006\u0002\b\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifier;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "verify", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "entitlement", "", "sessionToken", "nowEpochSeconds", "", "authenticate", "authenticate$KawaiiAnimesKMP_composeApp", "decodeBase64Url", "", "value", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nPremiumEntitlementVerifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumEntitlementVerifier.kt\ncom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n2091#2,3:100\n222#3:103\n222#3:104\n1#4:105\n*S KotlinDebug\n*F\n+ 1 PremiumEntitlementVerifier.kt\ncom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifier\n*L\n56#1:100,3\n59#1:103\n72#1:104\n*E\n"})
public final class PremiumEntitlementVerifier {
    public static final PremiumEntitlementVerifier INSTANCE = new PremiumEntitlementVerifier();
    private static final Json json = JsonKt.Json$default(null, PremiumEntitlementVerifier::json$lambda$0, (int)1, null);
    @JvmField
    private static int $stable;

    private PremiumEntitlementVerifier() {
    }

    /*
     * WARNING - void declaration
     */
    public final PremiumEntitlementClaims verify(String entitlement, String sessionToken, long nowEpochSeconds) {
        void var3_3;
        void var2_2;
        PremiumEntitlementClaims premiumEntitlementClaims;
        PremiumEntitlementClaims premiumEntitlementClaims2 = this.authenticate$KawaiiAnimesKMP_composeApp((String)((Object)premiumEntitlementClaims), sessionToken);
        if (premiumEntitlementClaims2 == null) {
            return null;
        }
        premiumEntitlementClaims = premiumEntitlementClaims2;
        premiumEntitlementClaims = premiumEntitlementClaims2;
        PremiumEntitlementClaims it = premiumEntitlementClaims2;
        if (premiumEntitlementClaims2.getIat() <= nowEpochSeconds + 120L && it.getNbf() <= nowEpochSeconds + 120L && var2_2.getExp() > var3_3) {
            return premiumEntitlementClaims;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final PremiumEntitlementClaims authenticate$KawaiiAnimesKMP_composeApp(String entitlement, String sessionToken) {
        Object object;
        Object object2;
        Object $this$any$iv;
        List parts;
        block12: {
            block11: {
                boolean bl;
                CharSequence charSequence = (CharSequence)entitlement;
                if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence) || (charSequence = (CharSequence)sessionToken) == null || StringsKt.isBlank((CharSequence)charSequence)) {
                    return null;
                }
                CharSequence charSequence2 = (CharSequence)entitlement;
                char[] cArray = new char[1];
                entitlement = cArray;
                cArray[0] = 46;
                parts = StringsKt.split$default((CharSequence)charSequence2, (char[])entitlement, (boolean)false, (int)0, (int)6, null);
                if (parts.size() != 3) break block11;
                $this$any$iv = parts;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                    $this$any$iv = $this$any$iv.iterator();
                    while ($this$any$iv.hasNext()) {
                        object2 = $this$any$iv.next();
                        String string2 = (String)object2;
                        if (!StringsKt.isBlank((CharSequence)string2)) continue;
                        bl = true;
                        break;
                    }
                } else {
                    bl = false;
                }
                if (!bl) break block12;
            }
            return null;
        }
        $this$any$iv = this;
        try {
            void var3_5;
            byte[] byArray;
            byte[] signature;
            void this_$iv;
            PremiumEntitlementVerifier cfr_ignored_0 = (PremiumEntitlementVerifier)$this$any$iv;
            object2 = json;
            String string$iv = StringsKt.decodeToString((byte[])PremiumEntitlementVerifier.decodeBase64Url((String)parts.get(0)));
            void v3 = this_$iv;
            v3.getSerializersModule();
            PremiumEntitlementHeader header = (PremiumEntitlementHeader)v3.decodeFromString((DeserializationStrategy)PremiumEntitlementHeader.Companion.serializer(), string$iv);
            if (!(Intrinsics.areEqual((Object)header.getAlg(), (Object)"RS256") && Intrinsics.areEqual((Object)header.getKid(), (Object)"v3-2026-01") && Intrinsics.areEqual((Object)header.getTyp(), (Object)"KAP"))) {
                return null;
            }
            Object signedContent = StringsKt.encodeToByteArray((String)(parts.get(0) + "." + parts.get(1)));
            if (!PremiumEntitlementCrypto_desktopKt.verifyPremiumEntitlementSignature(signedContent, signature = PremiumEntitlementVerifier.decodeBase64Url((String)parts.get(2)))) {
                return null;
            }
            signedContent = json;
            String string$iv2 = StringsKt.decodeToString((byte[])PremiumEntitlementVerifier.decodeBase64Url((String)parts.get(1)));
            void v4 = this_$iv;
            v4.getSerializersModule();
            PremiumEntitlementClaims claims = (PremiumEntitlementClaims)v4.decodeFromString((DeserializationStrategy)PremiumEntitlementClaims.Companion.serializer(), string$iv2);
            byArray = StringsKt.encodeToByteArray((String)byArray);
            Intrinsics.checkNotNullParameter((Object)byArray, (String)"value");
            byte[] byArray2 = MessageDigest.getInstance("SHA-256").digest(byArray);
            Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"digest(...)");
            String tokenConfirmation = PremiumEntitlementVerifierKt.access$toHex(byArray2);
            boolean valid = Intrinsics.areEqual((Object)claims.getIss(), (Object)"kawaii-animes-api-v3") && Intrinsics.areEqual((Object)claims.getAud(), (Object)"kawaii-animes-app") && claims.getProtocol() == 27 && Intrinsics.areEqual((Object)claims.getTier(), (Object)"premium") && !StringsKt.isBlank((CharSequence)claims.getSub()) && !StringsKt.isBlank((CharSequence)claims.getJti()) && StringsKt.equals((String)claims.getCnf(), (String)tokenConfirmation, (boolean)true) && claims.getIat() >= 0L && claims.getNbf() <= claims.getIat() + 120L && claims.getExp() > claims.getIat();
            object = Result.constructor-impl((Object)(var3_5 != false ? object : null));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return (PremiumEntitlementClaims)(Result.isFailure-impl((Object)object) ? null : object);
    }

    /*
     * WARNING - void declaration
     */
    private static byte[] decodeBase64Url(String value) {
        void var1_1;
        String string2;
        int padding = (4 - value.length() % 4) % 4;
        return Base64.decode$default((Base64)Base64.Default.getUrlSafe(), (CharSequence)(string2 + StringsKt.repeat((CharSequence)"=", (int)var1_1)), (int)0, (int)0, (int)6, null);
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(false);
        return Unit.INSTANCE;
    }
}

