package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.CompactCatalogCodec;
import com.darkdeveloper.kawaiianimes.data.security.PackagedDesktopCatalogMaterial;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NativeProtection.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/NativeProtection.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J\u0018\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0013J\u001e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/NativeProtection;", "", "<init>", "()V", "keys", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljavax/crypto/spec/SecretKeySpec;", "currentKeyId", "decodeProtectedId", "mixedId", "validateProtectedEmbed", "embedUrl", "preparePlayback", "embed", "installationBootstrapKeyId", "createInstallationProof", "canonical", "installCatalogKey", "", "keyId", "key", "", "makeCurrent", "verifyCatalogResponse", "body", "mac", "data", "decrypt", "envelope", "Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec$Embed;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nNativeProtection.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeProtection.desktop.kt\ncom/darkdeveloper/kawaiianimes/utils/NativeProtection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class NativeProtection {
    public static final NativeProtection INSTANCE = new NativeProtection();
    private static final ConcurrentHashMap<String, SecretKeySpec> keys = new ConcurrentHashMap<>();
    private static volatile String currentKeyId;

    private NativeProtection() {
    }

    static {
        boolean z;
        PackagedDesktopCatalogMaterial packagedDesktopCatalogMaterial = PackagedDesktopCatalogMaterial.INSTANCE;
        byte[] raw = PackagedDesktopCatalogMaterial.secret();
        try {
            PackagedDesktopCatalogMaterial packagedDesktopCatalogMaterial2 = PackagedDesktopCatalogMaterial.INSTANCE;
            String strKeyId = PackagedDesktopCatalogMaterial.keyId();
            Intrinsics.checkNotNullParameter(strKeyId, "keyId");
            Intrinsics.checkNotNullParameter(raw, "key");
            if (raw.length == 32 && new Regex("[A-Za-z0-9_-]{1,64}").matches(strKeyId)) {
                keys.put(strKeyId, new SecretKeySpec(raw, "AES"));
                currentKeyId = strKeyId;
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalStateException("Check failed.");
            }
            ArraysKt.fill$default(raw, (byte) 0, 0, 0, 6, (Object) null);
        } catch (Throwable th) {
            ArraysKt.fill$default(raw, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    public final String decodeProtectedId(String mixedId) {
        Object obj;
        Intrinsics.checkNotNullParameter(mixedId, "mixedId");
        try {
            Result.Companion companion = Result.Companion;
            NativeProtection $this$decodeProtectedId_u24lambda_u240 = this;
            SecretKeySpec secretKeySpec = keys.get(currentKeyId);
            if (secretKeySpec == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            SecretKeySpec key = secretKeySpec;
            CompactCatalogCodec compactCatalogCodec = CompactCatalogCodec.INSTANCE;
            obj = Result.constructor-impl(CompactCatalogCodec.decodeId(mixedId, (v2) -> {
                return decodeProtectedId$lambda$0$0(r1, r2, v2);
            }));
            Object obj2 = obj;
            return (String) (Result.exceptionOrNull-impl(obj2) == null ? obj2 : StringsKt.reversed(mixedId).toString() + "x");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private static final byte[] decodeProtectedId$lambda$0$0(NativeProtection $this_runCatching, SecretKeySpec $key, byte[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return mac($key, it);
    }

    private static final byte[] preparePlayback$lambda$0$0(NativeProtection $this_runCatching, SecretKeySpec $key, byte[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return mac($key, it);
    }

    private static byte[] mac(SecretKeySpec key, byte[] data) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac $this$mac_u24lambda_u240 = Mac.getInstance("HmacSHA256");
        $this$mac_u24lambda_u240.init(key);
        byte[] bArrDoFinal = $this$mac_u24lambda_u240.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "run(...)");
        return bArrDoFinal;
    }

    public final String preparePlayback(String embed, String mixedId) throws IOException {
        Object obj;
        Object objDecoy;
        Intrinsics.checkNotNullParameter(mixedId, "mixedId");
        try {
            Result.Companion companion = Result.Companion;
            NativeProtection $this$preparePlayback_u24lambda_u240 = this;
            CompactCatalogCodec compactCatalogCodec = CompactCatalogCodec.INSTANCE;
            if (embed == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            CompactCatalogCodec.Embed envelope = CompactCatalogCodec.parseEmbed(embed);
            SecretKeySpec secretKeySpec = keys.get(envelope.getKeyId());
            if (secretKeySpec == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            SecretKeySpec key = secretKeySpec;
            CompactCatalogCodec compactCatalogCodec2 = CompactCatalogCodec.INSTANCE;
            String id = CompactCatalogCodec.decodeId(mixedId, (v2) -> {
                return preparePlayback$lambda$0$0(r1, r2, v2);
            });
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKeySpec secretKeySpec2 = keys.get(envelope.getKeyId());
            if (secretKeySpec2 == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            cipher.init(2, secretKeySpec2, new GCMParameterSpec(128, envelope.getNonce()));
            cipher.updateAAD(envelope.getAad());
            byte[] bArrDoFinal = cipher.doFinal(envelope.getCiphertext());
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            obj = Result.constructor-impl(StringsKt.decodeToString(bArrDoFinal) + "e/" + id);
            Object obj2 = obj;
            if (Result.exceptionOrNull-impl(obj2) == null) {
                objDecoy = obj2;
            } else {
                CompactCatalogCodec compactCatalogCodec3 = CompactCatalogCodec.INSTANCE;
                objDecoy = CompactCatalogCodec.decoy(mixedId);
            }
            return (String) objDecoy;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
