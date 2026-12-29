/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import com.darkdeveloper.kawaiianimes.data.cast.ChromecastClientKt;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bH\u0000\u00a8\u0006\n"}, d2={"openTrustingTlsSocket", "Ljava/net/Socket;", "host", "", "port", "", "timeoutMs", "own", "Lkotlin/Function1;", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nChromecastClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClientKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n1#2:434\n*E\n"})
public final class ChromecastClientKt {
    /*
     * WARNING - void declaration
     */
    public static final Socket openTrustingTlsSocket(String host, int port, int timeoutMs, Function1<? super Socket, Unit> own) {
        openTrustingTlsSocket.acceptAny.1[] nullArray;
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        Intrinsics.checkNotNullParameter(own, (String)"own");
        X509TrustManager acceptAny2 = new X509TrustManager(){

            public final void checkClientTrusted(X509Certificate[] chain, String authType) {
            }

            public final void checkServerTrusted(X509Certificate[] chain, String authType) {
            }

            public final X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        };
        Object object = nullArray = SSLContext.getInstance("TLS");
        openTrustingTlsSocket.acceptAny.1[] nullArray2 = new openTrustingTlsSocket.acceptAny.1[1];
        object = nullArray2;
        nullArray2[0] = acceptAny2;
        nullArray.init(null, (TrustManager[])object, new SecureRandom());
        openTrustingTlsSocket.acceptAny.1[] context = nullArray;
        Socket plain = new Socket();
        own.invoke((Object)plain);
        try {
            void var2_3;
            void var3_4;
            void var1_2;
            plain.setTcpNoDelay(true);
            plain.connect(new InetSocketAddress(host, port), timeoutMs);
            Socket socket = context.getSocketFactory().createSocket(plain, host, (int)var1_2, true);
            Intrinsics.checkNotNull((Object)socket, (String)"null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            object = (SSLSocket)socket;
            openTrustingTlsSocket.acceptAny.1[] $this$openTrustingTlsSocket_u24lambda_u241 = object;
            var3_4.invoke((Object)$this$openTrustingTlsSocket_u24lambda_u241);
            $this$openTrustingTlsSocket_u24lambda_u241.setSoTimeout((int)var2_3);
            $this$openTrustingTlsSocket_u24lambda_u241.startHandshake();
            $this$openTrustingTlsSocket_u24lambda_u241.setSoTimeout(0);
            return (Socket)object;
        }
        catch (Exception error) {
            void var0_1;
            plain.close();
            throw var0_1;
        }
    }
}

