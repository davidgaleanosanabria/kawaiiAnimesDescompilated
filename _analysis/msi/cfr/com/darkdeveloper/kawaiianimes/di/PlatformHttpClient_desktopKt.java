/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.ktor.client.HttpClient
 *  io.ktor.client.HttpClientConfig
 *  io.ktor.client.HttpClientKt
 *  io.ktor.client.engine.HttpClientEngineFactory
 *  io.ktor.client.engine.okhttp.OkHttp
 *  io.ktor.client.engine.okhttp.OkHttpConfig
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  okhttp3.CipherSuite
 *  okhttp3.ConnectionSpec
 *  okhttp3.ConnectionSpec$Builder
 *  okhttp3.Dns
 *  okhttp3.OkHttpClient
 *  okhttp3.OkHttpClient$Builder
 *  okhttp3.TlsVersion
 */
package com.darkdeveloper.kawaiianimes.di;

import com.darkdeveloper.kawaiianimes.di.HttpClientPurpose;
import com.darkdeveloper.kawaiianimes.di.RuntimeDohDns;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CipherSuite;
import okhttp3.ConnectionSpec;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.TlsVersion;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00012\u001d\b\u0002\u0010\t\u001a\u0017\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\u0002\b\r\u001a\b\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\b\u0010\u0010\u001a\u00020\u000fH\u0000\u001a\b\u0010\u0011\u001a\u00020\u000fH\u0002\u001a\b\u0010\u0012\u001a\u00020\u0013H\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0014"}, d2={"platformSupportsAppDoh", "", "getPlatformSupportsAppDoh", "()Z", "createPlatformHttpClient", "Lio/ktor/client/HttpClient;", "purpose", "Lcom/darkdeveloper/kawaiianimes/di/HttpClientPurpose;", "useRuntimeDoh", "config", "Lkotlin/Function1;", "Lio/ktor/client/HttpClientConfig;", "", "Lkotlin/ExtensionFunctionType;", "createDohAwareOkHttpClient", "Lokhttp3/OkHttpClient;", "createSystemDnsOkHttpClient", "createStreamingCompatibilityOkHttpClient", "chromeConnectionSpec", "Lokhttp3/ConnectionSpec;", "KawaiiAnimesKMP:composeApp"})
public final class PlatformHttpClient_desktopKt {
    private static final boolean platformSupportsAppDoh = true;

    public static final boolean getPlatformSupportsAppDoh() {
        return platformSupportsAppDoh;
    }

    /*
     * WARNING - void declaration
     */
    public static final HttpClient createPlatformHttpClient(HttpClientPurpose purpose, boolean useRuntimeDoh, Function1<? super HttpClientConfig<?>, Unit> config) {
        HttpClientPurpose httpClientPurpose;
        void var2_2;
        HttpClientPurpose okHttpClient;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)purpose), (String)"purpose");
        Intrinsics.checkNotNullParameter(config, (String)"config");
        HttpClientPurpose baseClient = switch (WhenMappings.$EnumSwitchMapping$0[purpose.ordinal()]) {
            case 1 -> new OkHttpClient.Builder().connectionSpecs(CollectionsKt.listOf((Object)PlatformHttpClient_desktopKt.chromeConnectionSpec())).build();
            case 2 -> PlatformHttpClient_desktopKt.createStreamingCompatibilityOkHttpClient();
            default -> throw new NoWhenBranchMatchedException();
        };
        okHttpClient = var1_1 != false ? baseClient.newBuilder().dns((Dns)new RuntimeDohDns(null, null, null, 7)).build() : okHttpClient;
        return HttpClientKt.HttpClient((HttpClientEngineFactory)((HttpClientEngineFactory)OkHttp.INSTANCE), arg_0 -> PlatformHttpClient_desktopKt.createPlatformHttpClient$lambda$1((Function1)var2_2, (OkHttpClient)httpClientPurpose, arg_0));
    }

    public static /* synthetic */ HttpClient createPlatformHttpClient$default$f62f0e3(HttpClientPurpose httpClientPurpose, boolean bl, Function1 function1, int n) {
        httpClientPurpose = HttpClientPurpose.STRICT;
        return PlatformHttpClient_desktopKt.createPlatformHttpClient(httpClientPurpose, false, function1);
    }

    public static final OkHttpClient createDohAwareOkHttpClient() {
        OkHttpClient okHttpClient = PlatformHttpClient_desktopKt.createStreamingCompatibilityOkHttpClient();
        return okHttpClient.newBuilder().dns((Dns)new RuntimeDohDns(null, null, null, 7)).build();
    }

    private static OkHttpClient createSystemDnsOkHttpClient() {
        return new OkHttpClient.Builder().connectionSpecs(CollectionsKt.listOf((Object)PlatformHttpClient_desktopKt.chromeConnectionSpec())).build();
    }

    /*
     * WARNING - void declaration
     */
    private static final OkHttpClient createStreamingCompatibilityOkHttpClient() {
        void var0_1;
        TrustManager[] trustManagerArray = new TrustManager[1];
        Object object = trustManagerArray;
        trustManagerArray[0] = new X509TrustManager(){

            public final void checkClientTrusted(X509Certificate[] chain, String authType) {
            }

            public final void checkServerTrusted(X509Certificate[] chain, String authType) {
            }

            public final X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        };
        TrustManager[] trustAllCerts2 = object;
        object = SSLContext.getInstance("TLS");
        SSLContext sSLContext = object;
        ((SSLContext)object).init(null, trustAllCerts2, new SecureRandom());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        SSLSocketFactory sSLSocketFactory = ((SSLContext)object).getSocketFactory();
        Intrinsics.checkNotNullExpressionValue((Object)sSLSocketFactory, (String)"getSocketFactory(...)");
        void v3 = var0_1[0];
        Intrinsics.checkNotNull((Object)v3, (String)"null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        ConnectionSpec[] connectionSpecArray = new ConnectionSpec[2];
        object = connectionSpecArray;
        connectionSpecArray[0] = PlatformHttpClient_desktopKt.chromeConnectionSpec();
        object[1] = ConnectionSpec.CLEARTEXT;
        return builder.sslSocketFactory(sSLSocketFactory, (X509TrustManager)v3).hostnameVerifier(PlatformHttpClient_desktopKt::createStreamingCompatibilityOkHttpClient$lambda$1).connectionSpecs(CollectionsKt.listOf((Object[])object)).build();
    }

    private static final ConnectionSpec chromeConnectionSpec() {
        TlsVersion[] tlsVersionArray = new TlsVersion[2];
        TlsVersion[] tlsVersionArray2 = tlsVersionArray;
        tlsVersionArray[0] = TlsVersion.TLS_1_3;
        tlsVersionArray2[1] = TlsVersion.TLS_1_2;
        ConnectionSpec.Builder builder = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).tlsVersions(tlsVersionArray2);
        CipherSuite[] cipherSuiteArray = new CipherSuite[9];
        tlsVersionArray2 = cipherSuiteArray;
        cipherSuiteArray[0] = CipherSuite.TLS_AES_128_GCM_SHA256;
        tlsVersionArray2[1] = CipherSuite.TLS_AES_256_GCM_SHA384;
        tlsVersionArray2[2] = CipherSuite.TLS_CHACHA20_POLY1305_SHA256;
        tlsVersionArray2[3] = CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256;
        tlsVersionArray2[4] = CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256;
        tlsVersionArray2[5] = CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384;
        tlsVersionArray2[6] = CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384;
        tlsVersionArray2[7] = CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256;
        tlsVersionArray2[8] = CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
        return builder.cipherSuites((CipherSuite[])tlsVersionArray2).build();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit createPlatformHttpClient$lambda$1$0(OkHttpClient $okHttpClient, OkHttpConfig $this$engine) {
        OkHttpClient okHttpClient;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$engine, (String)"$this$engine");
        var1_1.setPreconfigured(okHttpClient);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit createPlatformHttpClient$lambda$1(Function1 $config, OkHttpClient $okHttpClient, HttpClientConfig $this$HttpClient) {
        void var2_2;
        Function1 function1;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$HttpClient, (String)"$this$HttpClient");
        $this$HttpClient.engine(arg_0 -> PlatformHttpClient_desktopKt.createPlatformHttpClient$lambda$1$0((OkHttpClient)var1_1, arg_0));
        function1.invoke((Object)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit createPlatformHttpClient$lambda$0(HttpClientConfig httpClientConfig) {
        Intrinsics.checkNotNullParameter((Object)httpClientConfig, (String)"<this>");
        return Unit.INSTANCE;
    }

    private static final boolean createStreamingCompatibilityOkHttpClient$lambda$1(String string2, SSLSession sSLSession) {
        return true;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[HttpClientPurpose.values().length];
            try {
                nArray[HttpClientPurpose.STRICT.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[HttpClientPurpose.STREAMING_COMPATIBILITY.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

