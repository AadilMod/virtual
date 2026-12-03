package p000;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class tt1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CountDownLatch f12523a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CyclicBarrier f12524b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0013ac f12525c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ CountDownLatch f12526d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ wt1 f12527e;

    public tt1(wt1 wt1Var, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, C0013ac c0013ac, CountDownLatch countDownLatch2) {
        this.f12527e = wt1Var;
        this.f12523a = countDownLatch;
        this.f12524b = cyclicBarrier;
        this.f12525c = c0013ac;
        this.f12526d = countDownLatch2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        wt1 wt1Var;
        ut1 ut1Var;
        m42 m42Var = new m42(new st1());
        try {
            try {
                try {
                    this.f12523a.await();
                    this.f12524b.await(1000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    th = th;
                    wt1 wt1Var2 = this.f12527e;
                    wt1Var2.f14070i.getClass();
                    wt1Var2.f14083v = new ut1(wt1Var2, new u21(m42Var));
                    this.f12526d.countDown();
                    throw th;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (BrokenBarrierException | TimeoutException unused2) {
                this.f12527e.m8343s(0, ng0.INTERNAL_ERROR, ak2.f309n.m242h("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
                wt1Var = this.f12527e;
                wt1Var.f14070i.getClass();
                ut1Var = new ut1(wt1Var, new u21(m42Var));
                wt1Var.f14083v = ut1Var;
                this.f12526d.countDown();
            }
            wt1 wt1Var3 = this.f12527e;
            c31 c31Var = wt1Var3.f14060S;
            if (c31Var == null) {
                wt1Var3.f14062a = wt1Var3.f14044C.createSocket(wt1Var3.f14064c.getAddress(), this.f12527e.f14064c.getPort());
            } else {
                InetSocketAddress inetSocketAddress = c31Var.f1548a;
                if (inetSocketAddress == null) {
                    throw new ck2(ak2.f308m.m242h("Unsupported SocketAddress implementation " + this.f12527e.f14060S.f1548a.getClass()));
                }
                wt1Var3.f14062a = wt1.m8330g(wt1Var3, c31Var.f1549b, inetSocketAddress, c31Var.f1551d, c31Var.f1552e);
            }
            wt1 wt1Var4 = this.f12527e;
            SSLSocketFactory sSLSocketFactory = wt1Var4.f14045D;
            if (sSLSocketFactory != null) {
                HostnameVerifier hostnameVerifier = wt1Var4.f14046E;
                Socket socket = wt1Var4.f14062a;
                String host = wt1Var4.f14065d;
                URI uriM8422a = x01.m8422a(host);
                if (uriM8422a.getHost() != null) {
                    host = uriM8422a.getHost();
                }
                SSLSocket sSLSocketM1893a = cu1.m1893a(sSLSocketFactory, hostnameVerifier, socket, host, this.f12527e.m8336k(), this.f12527e.f14050I);
                this.f12527e.f14063b = sSLSocketM1893a.getSession();
                this.f12527e.f14062a = sSLSocketM1893a;
            }
            this.f12527e.f14062a.setTcpNoDelay(true);
            Socket socket2 = this.f12527e.f14062a;
            socket2.getClass();
            ii2 ii2Var = new ii2(socket2);
            InputStream inputStream = socket2.getInputStream();
            inputStream.getClass();
            m42 m42Var2 = new m42(new C0307ec(0, ii2Var, new C0307ec(1, inputStream, ii2Var)));
            try {
                C0013ac c0013ac = this.f12525c;
                Socket socket3 = this.f12527e.f14062a;
                socket3.getClass();
                ii2 ii2Var2 = new ii2(socket3);
                OutputStream outputStream = socket3.getOutputStream();
                outputStream.getClass();
                c0013ac.m141f(new C0271dc(0, ii2Var2, new C0271dc(1, outputStream, ii2Var2)), this.f12527e.f14062a);
                wt1 wt1Var5 = this.f12527e;
                C0490jc c0490jc = wt1Var5.f14084w;
                c0490jc.getClass();
                C0097c8 c0097c8 = new C0097c8(c0490jc, 14);
                c0097c8.m1323A(zx0.f15759b, this.f12527e.f14062a.getRemoteSocketAddress());
                c0097c8.m1323A(zx0.f15760c, this.f12527e.f14062a.getLocalSocketAddress());
                c0097c8.m1323A(zx0.f15761d, this.f12527e.f14063b);
                c0097c8.m1323A(ay0.f1041b, this.f12527e.f14063b == null ? ce2.f1669a : ce2.f1670b);
                wt1Var5.f14084w = c0097c8.m1329e();
                wt1 wt1Var6 = this.f12527e;
                wt1Var6.f14070i.getClass();
                wt1Var6.f14083v = new ut1(wt1Var6, new u21(m42Var2));
                this.f12526d.countDown();
                synchronized (this.f12527e.f14074m) {
                    try {
                        wt1 wt1Var7 = this.f12527e;
                        Socket socket4 = wt1Var7.f14062a;
                        wx0.m8388l(socket4, "socket");
                        wt1Var7.f14047F = socket4;
                        SSLSession sSLSession = this.f12527e.f14063b;
                        if (sSLSession != null) {
                            new ae0(sSLSession);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (ck2 e) {
                e = e;
                m42Var = m42Var2;
                this.f12527e.m8343s(0, ng0.INTERNAL_ERROR, e.f1728a);
                wt1Var = this.f12527e;
                wt1Var.f14070i.getClass();
                ut1Var = new ut1(wt1Var, new u21(m42Var));
                wt1Var.f14083v = ut1Var;
                this.f12526d.countDown();
            } catch (Exception e2) {
                e = e2;
                m42Var = m42Var2;
                this.f12527e.m8340o(e);
                wt1Var = this.f12527e;
                wt1Var.f14070i.getClass();
                ut1Var = new ut1(wt1Var, new u21(m42Var));
                wt1Var.f14083v = ut1Var;
                this.f12526d.countDown();
            } catch (Throwable th3) {
                th = th3;
                m42Var = m42Var2;
                wt1 wt1Var8 = this.f12527e;
                wt1Var8.f14070i.getClass();
                wt1Var8.f14083v = new ut1(wt1Var8, new u21(m42Var));
                this.f12526d.countDown();
                throw th;
            }
        } catch (ck2 e3) {
            e = e3;
        } catch (Exception e4) {
            e = e4;
        }
    }
}
