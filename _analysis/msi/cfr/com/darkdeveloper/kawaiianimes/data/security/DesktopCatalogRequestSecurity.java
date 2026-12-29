/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  io.ktor.client.HttpClient
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.local.DesktopPublisherSettingsKt;
import com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity;
import com.darkdeveloper.kawaiianimes.data.security.ClientDeviceIdentity;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import io.ktor.client.HttpClient;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0018JB\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001a2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u001fJ$\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010#\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "client", "Lio/ktor/client/HttpClient;", "secureTokenStore", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "installationIdFactory", "Lkotlin/Function0;", "", "<init>", "(Lio/ktor/client/HttpClient;Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;Lkotlin/jvm/functions/Function0;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "deviceId", "catalogBaseUrl", "protectedBaseUrl", "legacyBaseUrl", "requiresResponseVerification", "", "clientDevice", "Lcom/darkdeveloper/kawaiianimes/data/security/ClientDeviceIdentity;", "baseUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "headers", "", "method", "path", "query", "body", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyResponse", "keyId", "mac", "platformName", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopCatalogRequestSecurity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCatalogRequestSecurity.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n117#2,10:56\n1#3:66\n*S KotlinDebug\n*F\n+ 1 DesktopCatalogRequestSecurity.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity\n*L\n26#1:56,10\n*E\n"})
public final class DesktopCatalogRequestSecurity
implements CatalogRequestSecurity {
    private final SecureTokenStore secureTokenStore;
    private final DesktopOperatingSystem operatingSystem;
    private final Function0<String> installationIdFactory;
    private final Mutex mutex;
    private String deviceId;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private DesktopCatalogRequestSecurity(HttpClient client, SecureTokenStore secureTokenStore, DesktopOperatingSystem operatingSystem, Function0<String> installationIdFactory) {
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)client, (String)"client");
        Intrinsics.checkNotNullParameter((Object)secureTokenStore, (String)"secureTokenStore");
        Intrinsics.checkNotNullParameter((Object)((Object)operatingSystem), (String)"operatingSystem");
        Intrinsics.checkNotNullParameter(installationIdFactory, (String)"installationIdFactory");
        this.secureTokenStore = var2_2;
        this.operatingSystem = var3_3;
        this.installationIdFactory = installationIdFactory;
        this.mutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
    }

    public /* synthetic */ DesktopCatalogRequestSecurity(HttpClient httpClient, SecureTokenStore secureTokenStore, DesktopOperatingSystem desktopOperatingSystem, Function0 function0, int n) {
        desktopOperatingSystem = DesktopPlatform.INSTANCE.getOperatingSystem();
        function0 = DesktopCatalogRequestSecurity::_init_$lambda$0;
        this(httpClient, secureTokenStore, desktopOperatingSystem, (Function0<String>)function0);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final String catalogBaseUrl(String protectedBaseUrl, String legacyBaseUrl) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)protectedBaseUrl, (String)"protectedBaseUrl");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"legacyBaseUrl");
        return var1_1;
    }

    @Override
    public final boolean requiresResponseVerification() {
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public final Object clientDevice(String baseUrl, Continuation<? super ClientDeviceIdentity> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public final Object headers$9006bd9() {
        DesktopPublisherSettingsKt.desktopPublisherSetting("CATALOG_PUBLISHER_TOKEN");
        Pair[] pairArray = new Pair[2];
        Pair[] pairArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)"X-Kawaii-Catalog-Format", (Object)"2");
        pairArray2[1] = TuplesKt.to((Object)"X-Kawaii-Catalog-Platform", (Object)this.platformName());
        return MapsKt.mapOf((Pair[])pairArray2);
    }

    @Override
    public final boolean verifyResponse$14e1ec69(String body) {
        Intrinsics.checkNotNullParameter((Object)body, (String)"body");
        return false;
    }

    private final String platformName() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.operatingSystem.ordinal()]) {
            case 1: {
                return "windows";
            }
            case 2: {
                return "macos";
            }
        }
        return "linux";
    }

    private static final String _init_$lambda$0() {
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
        return string2;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DesktopOperatingSystem.values().length];
            try {
                nArray[DesktopOperatingSystem.WINDOWS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.MACOS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

