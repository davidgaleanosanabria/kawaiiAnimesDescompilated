package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u9b extends xz0 {
    public final byte[] H;
    public final DatagramPacket I;
    public Uri J;
    public DatagramSocket K;
    public MulticastSocket L;
    public InetAddress M;
    public boolean N;
    public int O;

    public u9b() {
        super(true);
        byte[] bArr = new byte[2000];
        this.H = bArr;
        this.I = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // defpackage.pq2
    public final Uri E() {
        return this.J;
    }

    @Override // defpackage.pq2
    public final void close() {
        this.J = null;
        MulticastSocket multicastSocket = this.L;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.M;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.L = null;
        }
        DatagramSocket datagramSocket = this.K;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.K = null;
        }
        this.M = null;
        this.O = 0;
        if (this.N) {
            this.N = false;
            b();
        }
    }

    @Override // defpackage.pq2
    public final long h(tq2 tq2Var) throws t9b {
        Uri uri = tq2Var.a;
        this.J = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.J.getPort();
        d(tq2Var);
        try {
            this.M = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.M, port);
            if (this.M.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.L = multicastSocket;
                multicastSocket.joinGroup(this.M);
                this.K = this.L;
            } else {
                this.K = new DatagramSocket(inetSocketAddress);
            }
            this.K.setSoTimeout(8000);
            this.N = true;
            f(tq2Var);
            return -1L;
        } catch (IOException e) {
            throw new t9b(e, 2001);
        } catch (SecurityException e2) {
            throw new t9b(e2, 2006);
        }
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) throws t9b {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.O;
        DatagramPacket datagramPacket = this.I;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.K;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.O = length;
                a(length);
            } catch (SocketTimeoutException e) {
                throw new t9b(e, 2002);
            } catch (IOException e2) {
                throw new t9b(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.O;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.H, length2 - i4, bArr, i, iMin);
        this.O -= iMin;
        return iMin;
    }
}
