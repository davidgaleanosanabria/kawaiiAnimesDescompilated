package defpackage;

import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.nio.channels.SelectableChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vg9 extends kc9 implements e {
    public final ServerSocketChannel G;
    public final k7 H;
    public final zf5 I;

    public vg9(ServerSocketChannel serverSocketChannel, k7 k7Var) {
        k7Var.getClass();
        this.G = serverSocketChannel;
        this.H = k7Var;
        if (serverSocketChannel.isBlocking()) {
            fi3.j("Channel need to be configured as non-blocking.");
            throw null;
        }
        this.I = qh8.a();
    }

    @Override // defpackage.e
    public final zf5 M() {
        return this.I;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        zf5 zf5Var = this.I;
        k7 k7Var = this.H;
        try {
            try {
                this.G.close();
                k7Var.w(this);
                zf5Var.t0();
            } catch (Throwable th) {
                k7Var.w(this);
                throw th;
            }
        } catch (Throwable th2) {
            zf5Var.u0(th2);
        }
    }

    @Override // defpackage.kc9
    public final SelectableChannel e() {
        return this.G;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object r(defpackage.oj2 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.ug9
            if (r0 == 0) goto L13
            r0 = r5
            ug9 r0 = (defpackage.ug9) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            ug9 r0 = new ug9
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.D
            int r1 = r0.F
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.jy0.F(r5)
            goto L41
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.jy0.F(r5)
        L2f:
            ic9 r5 = defpackage.ic9.ACCEPT
            r4.q(r5, r2)
            r0.F = r2
            k7 r1 = r4.H
            java.lang.Object r5 = r1.z(r4, r5, r0)
            il2 r1 = defpackage.il2.D
            if (r5 != r1) goto L41
            return r1
        L41:
            java.nio.channels.ServerSocketChannel r5 = r4.G
            java.nio.channels.SocketChannel r5 = r5.accept()
            if (r5 == 0) goto L2f
            tw9 r4 = r4.v(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg9.r(oj2):java.lang.Object");
    }

    public final tw9 v(SocketChannel socketChannel) throws IOException {
        q(ic9.ACCEPT, false);
        socketChannel.configureBlocking(false);
        boolean z = gf5.a;
        ServerSocketChannel serverSocketChannel = this.G;
        SocketAddress localAddress = z ? serverSocketChannel.getLocalAddress() : serverSocketChannel.socket().getLocalSocketAddress();
        localAddress.getClass();
        if (s98.C(localAddress) instanceof a65) {
            if (z) {
                socketChannel.setOption((SocketOption<Boolean>) StandardSocketOptions.TCP_NODELAY, Boolean.TRUE);
            } else {
                socketChannel.socket().setTcpNoDelay(true);
            }
        }
        return new tw9(socketChannel, this.H);
    }
}
