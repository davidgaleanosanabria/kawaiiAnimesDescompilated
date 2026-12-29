package com.darkdeveloper.kawaiianimes.data.cast;

import java.net.Socket;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChromecastClient.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$connect$2$connecting$1$opened$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ChromecastClient$connect$2$connecting$1$opened$2 extends FunctionReferenceImpl implements Function1<Socket, Unit> {
    ChromecastClient$connect$2$connecting$1$opened$2(ChromecastClient chromecastClient) {
        super(1, chromecastClient, ChromecastClient.class, "ownSocket", "ownSocket(Ljava/net/Socket;)V", 0);
    }

    private void invoke(Socket p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChromecastClient.access$ownSocket((ChromecastClient) ((CallableReference) this).receiver, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        Socket socket = (Socket) p1;
        Intrinsics.checkNotNullParameter(socket, "p0");
        ChromecastClient.access$ownSocket((ChromecastClient) ((CallableReference) this).receiver, socket);
        return Unit.INSTANCE;
    }
}
