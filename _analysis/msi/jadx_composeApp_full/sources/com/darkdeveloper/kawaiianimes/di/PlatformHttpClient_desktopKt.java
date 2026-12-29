package com.darkdeveloper.kawaiianimes.di;

import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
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
import okhttp3.OkHttpClient;
import okhttp3.TlsVersion;

/* JADX INFO: compiled from: PlatformHttpClient.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/PlatformHttpClient_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00012\u001d\b\u0002\u0010\t\u001a\u0017\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r\u001a\b\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\b\u0010\u0010\u001a\u00020\u000fH\u0000\u001a\b\u0010\u0011\u001a\u00020\u000fH\u0002\u001a\b\u0010\u0012\u001a\u00020\u0013H\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0014"}, d2 = {"platformSupportsAppDoh", "", "getPlatformSupportsAppDoh", "()Z", "createPlatformHttpClient", "Lio/ktor/client/HttpClient;", "purpose", "Lcom/darkdeveloper/kawaiianimes/di/HttpClientPurpose;", "useRuntimeDoh", "config", "Lkotlin/Function1;", "Lio/ktor/client/HttpClientConfig;", "", "Lkotlin/ExtensionFunctionType;", "createDohAwareOkHttpClient", "Lokhttp3/OkHttpClient;", "createSystemDnsOkHttpClient", "createStreamingCompatibilityOkHttpClient", "chromeConnectionSpec", "Lokhttp3/ConnectionSpec;", "KawaiiAnimesKMP:composeApp"})
public final class PlatformHttpClient_desktopKt {
    private static final boolean platformSupportsAppDoh = true;

    /* JADX INFO: compiled from: PlatformHttpClient.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/PlatformHttpClient_desktopKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpClientPurpose.values().length];
            try {
                iArr[HttpClientPurpose.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpClientPurpose.STREAMING_COMPATIBILITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean getPlatformSupportsAppDoh() {
        return platformSupportsAppDoh;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final HttpClient createPlatformHttpClient(HttpClientPurpose purpose, boolean useRuntimeDoh, Function1<? super HttpClientConfig<?>, Unit> function1) throws NoWhenBranchMatchedException, NoSuchAlgorithmException, KeyManagementException {
        OkHttpClient okHttpClientCreateStreamingCompatibilityOkHttpClient;
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(function1, "config");
        switch (WhenMappings.$EnumSwitchMapping$0[purpose.ordinal()]) {
            case 1:
                okHttpClientCreateStreamingCompatibilityOkHttpClient = new OkHttpClient.Builder().connectionSpecs(CollectionsKt.listOf(chromeConnectionSpec())).build();
                break;
            case 2:
                okHttpClientCreateStreamingCompatibilityOkHttpClient = createStreamingCompatibilityOkHttpClient();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        OkHttpClient baseClient = okHttpClientCreateStreamingCompatibilityOkHttpClient;
        OkHttpClient okHttpClient = useRuntimeDoh ? baseClient.newBuilder().dns(new RuntimeDohDns(null, null, null, 7)).build() : baseClient;
        return HttpClientKt.HttpClient(OkHttp.INSTANCE, (v2) -> {
            return createPlatformHttpClient$lambda$1(r1, r2, v2);
        });
    }

    private static final Unit createPlatformHttpClient$lambda$0(HttpClientConfig httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        return Unit.INSTANCE;
    }

    private static final Unit createPlatformHttpClient$lambda$1$0(OkHttpClient $okHttpClient, OkHttpConfig $this$engine) {
        Intrinsics.checkNotNullParameter($this$engine, "$this$engine");
        $this$engine.setPreconfigured($okHttpClient);
        return Unit.INSTANCE;
    }

    private static final Unit createPlatformHttpClient$lambda$1(Function1 $config, OkHttpClient $okHttpClient, HttpClientConfig $this$HttpClient) {
        Intrinsics.checkNotNullParameter($this$HttpClient, "$this$HttpClient");
        $this$HttpClient.engine((v1) -> {
            return createPlatformHttpClient$lambda$1$0(r1, v1);
        });
        $config.invoke($this$HttpClient);
        return Unit.INSTANCE;
    }

    public static final OkHttpClient createDohAwareOkHttpClient() {
        return createStreamingCompatibilityOkHttpClient().newBuilder().dns(new RuntimeDohDns(null, null, null, 7)).build();
    }

    private static OkHttpClient createSystemDnsOkHttpClient() {
        return new OkHttpClient.Builder().connectionSpecs(CollectionsKt.listOf(chromeConnectionSpec())).build();
    }

    private static final OkHttpClient createStreamingCompatibilityOkHttpClient() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustAllCerts = {new X509TrustManager() { // from class: com.darkdeveloper.kawaiianimes.di.PlatformHttpClient_desktopKt$createStreamingCompatibilityOkHttpClient$trustAllCerts$1
            @Override // javax.net.ssl.X509TrustManager
            public final void checkClientTrusted(X509Certificate[] chain, String authType) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public final void checkServerTrusted(X509Certificate[] chain, String authType) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public final X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, trustAllCerts, new SecureRandom());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        SSLSocketFactory socketFactory = sslContext.getSocketFactory();
        Intrinsics.checkNotNullExpressionValue(socketFactory, "getSocketFactory(...)");
        TrustManager trustManager = trustAllCerts[0];
        Intrinsics.checkNotNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return builder.sslSocketFactory(socketFactory, (X509TrustManager) trustManager).hostnameVerifier(PlatformHttpClient_desktopKt::createStreamingCompatibilityOkHttpClient$lambda$1).connectionSpecs(CollectionsKt.listOf(new ConnectionSpec[]{chromeConnectionSpec(), ConnectionSpec.CLEARTEXT})).build();
    }

    private static final boolean createStreamingCompatibilityOkHttpClient$lambda$1(String str, SSLSession sSLSession) {
        return true;
    }

    private static final ConnectionSpec chromeConnectionSpec() {
        return new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).tlsVersions(new TlsVersion[]{TlsVersion.TLS_1_3, TlsVersion.TLS_1_2}).cipherSuites(new CipherSuite[]{CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256}).build();
    }
}
