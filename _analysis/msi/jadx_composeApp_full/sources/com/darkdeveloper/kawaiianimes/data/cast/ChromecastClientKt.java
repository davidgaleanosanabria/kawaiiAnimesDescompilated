package com.darkdeveloper.kawaiianimes.data.cast;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChromecastClient.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClientKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bH\u0000¨\u0006\n"}, d2 = {"openTrustingTlsSocket", "Ljava/net/Socket;", "host", "", "port", "", "timeoutMs", "own", "Lkotlin/Function1;", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nChromecastClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClientKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n1#2:434\n*E\n"})
public final class ChromecastClientKt {
    public static final Socket openTrustingTlsSocket(String host, int port, int timeoutMs, Function1<? super Socket, Unit> function1) throws Exception {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(function1, "own");
        X509TrustManager x509TrustManager = new X509TrustManager() { // from class: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClientKt$openTrustingTlsSocket$acceptAny$1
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
        };
        SSLContext context = SSLContext.getInstance("TLS");
        context.init(null, new ChromecastClientKt$openTrustingTlsSocket$acceptAny$1[]{x509TrustManager}, new SecureRandom());
        Socket plain = new Socket();
        function1.invoke(plain);
        try {
            plain.setTcpNoDelay(true);
            plain.connect(new InetSocketAddress(host, port), timeoutMs);
            Socket socketCreateSocket = context.getSocketFactory().createSocket(plain, host, port, true);
            Intrinsics.checkNotNull(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket $this$openTrustingTlsSocket_u24lambda_u241 = (SSLSocket) socketCreateSocket;
            function1.invoke($this$openTrustingTlsSocket_u24lambda_u241);
            $this$openTrustingTlsSocket_u24lambda_u241.setSoTimeout(timeoutMs);
            $this$openTrustingTlsSocket_u24lambda_u241.startHandshake();
            $this$openTrustingTlsSocket_u24lambda_u241.setSoTimeout(0);
            return $this$openTrustingTlsSocket_u24lambda_u241;
        } catch (Exception error) {
            plain.close();
            throw error;
        }
    }
}
