/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.ArraysKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.CompactCatalogCodec;
import com.darkdeveloper.kawaiianimes.data.security.PackagedDesktopCatalogMaterial;
import java.security.Key;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J\u0018\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0013J\u001e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/NativeProtection;", "", "<init>", "()V", "keys", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljavax/crypto/spec/SecretKeySpec;", "currentKeyId", "decodeProtectedId", "mixedId", "validateProtectedEmbed", "embedUrl", "preparePlayback", "embed", "installationBootstrapKeyId", "createInstallationProof", "canonical", "installCatalogKey", "", "keyId", "key", "", "makeCurrent", "verifyCatalogResponse", "body", "mac", "data", "decrypt", "envelope", "Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec$Embed;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nNativeProtection.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeProtection.desktop.kt\ncom/darkdeveloper/kawaiianimes/utils/NativeProtection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class NativeProtection {
    public static final NativeProtection INSTANCE;
    private static final ConcurrentHashMap<String, SecretKeySpec> keys;
    private static volatile String currentKeyId;

    private NativeProtection() {
    }

    /*
     * WARNING - void declaration
     */
    public final String decodeProtectedId(String mixedId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)mixedId, (String)"mixedId");
        Object object = this;
        try {
            void var3_4;
            Object $this$decodeProtectedId_u24lambda_u240 = object;
            Object v = ((Map)keys).get(currentKeyId);
            if (v == null) {
                $this$decodeProtectedId_u24lambda_u240 = "Required value was null.";
                throw new IllegalStateException($this$decodeProtectedId_u24lambda_u240.toString());
            }
            SecretKeySpec key = (SecretKeySpec)v;
            object = Result.constructor-impl((Object)CompactCatalogCodec.decodeId(mixedId, (Function1<? super byte[], byte[]>)((Function1)arg_0 -> NativeProtection.decodeProtectedId$lambda$0$0((NativeProtection)object, (SecretKeySpec)var3_4, arg_0))));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return (String)(Result.exceptionOrNull-impl((Object)object) == null ? object : ((Object)StringsKt.reversed((CharSequence)((CharSequence)var1_1))).toString() + "x");
    }

    /*
     * WARNING - void declaration
     */
    public final String preparePlayback(String embed, String mixedId) {
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)mixedId, (String)"mixedId");
        Object object = this;
        try {
            void var1_1;
            NativeProtection $this$preparePlayback_u24lambda_u240 = object;
            String string2 = embed;
            if (string2 == null) {
                embed = "Required value was null.";
                throw new IllegalStateException(embed.toString());
            }
            CompactCatalogCodec.Embed envelope = CompactCatalogCodec.parseEmbed(string2);
            SecretKeySpec secretKeySpec = keys.get(envelope.getKeyId());
            if (secretKeySpec == null) {
                embed = "Required value was null.";
                throw new IllegalStateException(embed.toString());
            }
            SecretKeySpec key = secretKeySpec;
            String id = CompactCatalogCodec.decodeId(mixedId, (Function1<? super byte[], byte[]>)((Function1)arg_0 -> NativeProtection.preparePlayback$lambda$0$0((NativeProtection)object, key, arg_0)));
            object = envelope;
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKeySpec secretKeySpec2 = keys.get(((CompactCatalogCodec.Embed)object).getKeyId());
            if (secretKeySpec2 == null) {
                id = "Required value was null.";
                throw new IllegalStateException(id.toString());
            }
            cipher.init(2, (Key)secretKeySpec2, new GCMParameterSpec(128, ((CompactCatalogCodec.Embed)object).getNonce()));
            cipher.updateAAD(((CompactCatalogCodec.Embed)object).getAad());
            byte[] byArray = cipher.doFinal(((CompactCatalogCodec.Embed)object).getCiphertext());
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"doFinal(...)");
            object = Result.constructor-impl((Object)(StringsKt.decodeToString((byte[])byArray) + "e/" + (String)var1_1));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return (String)(Result.exceptionOrNull-impl((Object)object) == null ? object : CompactCatalogCodec.decoy((String)var2_3));
    }

    /*
     * WARNING - void declaration
     */
    private static byte[] mac(SecretKeySpec key, byte[] data) {
        void var1_1;
        void var2_2;
        SecretKeySpec secretKeySpec;
        Mac $this$mac_u24lambda_u240 = Mac.getInstance("HmacSHA256");
        $this$mac_u24lambda_u240.init(secretKeySpec);
        byte[] byArray = var2_2.doFinal((byte[])var1_1);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"run(...)");
        return byArray;
    }

    /*
     * WARNING - void declaration
     */
    private static final byte[] decodeProtectedId$lambda$0$0(NativeProtection $this_runCatching, SecretKeySpec $key, byte[] it) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return NativeProtection.mac((SecretKeySpec)var1_1, (byte[])var2_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final byte[] preparePlayback$lambda$0$0(NativeProtection $this_runCatching, SecretKeySpec $key, byte[] it) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return NativeProtection.mac((SecretKeySpec)var1_1, (byte[])var2_2);
    }

    /*
     * WARNING - void declaration
     */
    static {
        byte[] raw;
        block4: {
            INSTANCE = new NativeProtection();
            keys = new ConcurrentHashMap();
            raw = PackagedDesktopCatalogMaterial.INSTANCE.secret();
            try {
                boolean bl;
                boolean bl2 = true;
                byte[] byArray = raw;
                String string2 = PackagedDesktopCatalogMaterial.INSTANCE.keyId();
                Intrinsics.checkNotNullParameter((Object)string2, (String)"keyId");
                Intrinsics.checkNotNullParameter((Object)byArray, (String)"key");
                if (byArray.length != 32 || !new Regex("[A-Za-z0-9_-]{1,64}").matches((CharSequence)string2)) {
                    bl = false;
                } else {
                    ((Map)keys).put(string2, new SecretKeySpec(byArray, "AES"));
                    currentKeyId = string2;
                    bl = true;
                }
                if (bl) break block4;
                throw new IllegalStateException("Check failed.");
            }
            catch (Throwable throwable) {
                void var0;
                ArraysKt.fill$default((byte[])var0, (byte)0, (int)0, (int)0, (int)6, null);
                throw throwable;
            }
        }
        ArraysKt.fill$default((byte[])raw, (byte)0, (int)0, (int)0, (int)6, null);
    }
}

