package p000;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import android.util.Base64;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class j13 {

    /* JADX INFO: renamed from: l */
    public static final AtomicInteger f5935l = new AtomicInteger(0);

    /* JADX INFO: renamed from: m */
    public static final Charset f5936m = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: n */
    public static final ThreadFactory f5937n = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: o */
    public static final di1 f5938o = new di1(16);

    /* JADX INFO: renamed from: a */
    public volatile int f5939a = 1;

    /* JADX INFO: renamed from: b */
    public volatile Socket f5940b = null;

    /* JADX INFO: renamed from: c */
    public sy2 f5941c = null;

    /* JADX INFO: renamed from: d */
    public final URI f5942d;

    /* JADX INFO: renamed from: e */
    public final String f5943e;

    /* JADX INFO: renamed from: f */
    public final l13 f5944f;

    /* JADX INFO: renamed from: g */
    public final m13 f5945g;

    /* JADX INFO: renamed from: h */
    public final s31 f5946h;

    /* JADX INFO: renamed from: i */
    public final s31 f5947i;

    /* JADX INFO: renamed from: j */
    public final int f5948j;

    /* JADX INFO: renamed from: k */
    public final Thread f5949k;

    public j13(ur2 ur2Var, URI uri, HashMap map) {
        int iIncrementAndGet = f5935l.incrementAndGet();
        this.f5948j = iIncrementAndGet;
        this.f5949k = f5937n.newThread(new pm2(this, 4));
        this.f5942d = uri;
        this.f5943e = (String) ur2Var.f12964m;
        this.f5947i = new s31((ug1) ur2Var.f12961d, "WebSocket", hl0.m3740e(iIncrementAndGet, "sk_"), 7);
        s31 s31Var = new s31(27);
        s31Var.f11802c = null;
        s31Var.f11801b = uri;
        s31Var.f11803d = map;
        byte[] bArr = new byte[16];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) ((Math.random() * 255.0d) + 0.0d);
        }
        s31Var.f11802c = Base64.encodeToString(bArr, 2);
        this.f5946h = s31Var;
        l13 l13Var = new l13();
        l13Var.f7023a = null;
        l13Var.f7024b = null;
        l13Var.f7025c = null;
        l13Var.f7026d = new byte[112];
        l13Var.f7028f = false;
        l13Var.f7024b = this;
        this.f5944f = l13Var;
        this.f5945g = new m13(this, this.f5948j);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4333a() {
        int iM5079t = li2.m5079t(this.f5939a);
        if (iM5079t == 0) {
            this.f5939a = 5;
            return;
        }
        if (iM5079t == 1) {
            m4334b();
            return;
        }
        if (iM5079t != 2) {
            if (iM5079t != 3) {
                if (iM5079t != 4) {
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        try {
            this.f5939a = 4;
            this.f5945g.f7586c = true;
            this.f5945g.m5208b((byte) 8, new byte[0]);
        } catch (IOException e) {
            this.f5941c.m7387m(new k13("Failed to send close frame", e));
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m4334b() {
        if (this.f5939a == 5) {
            return;
        }
        int i = 1;
        this.f5944f.f7028f = true;
        this.f5945g.f7586c = true;
        if (this.f5940b != null) {
            try {
                this.f5940b.close();
            } catch (Exception e) {
                this.f5941c.m7387m(new k13("Failed to close", e));
            }
        }
        this.f5939a = 5;
        sy2 sy2Var = this.f5941c;
        ((p13) sy2Var.f12165c).f10082i.execute(new o13(sy2Var, i));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m4335c() {
        if (this.f5939a != 1) {
            this.f5941c.m7387m(new k13("connect() already called"));
            m4333a();
            return;
        }
        di1 di1Var = f5938o;
        Thread thread = this.f5949k;
        String str = "TubeSockReader-" + this.f5948j;
        di1Var.getClass();
        thread.setName(str);
        this.f5939a = 2;
        this.f5949k.start();
    }

    /* JADX INFO: renamed from: d */
    public final Socket m4336d() {
        URI uri = this.f5942d;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        if (scheme != null && scheme.equals("ws")) {
            if (port == -1) {
                port = 80;
            }
            try {
                return new Socket(host, port);
            } catch (UnknownHostException e) {
                throw new k13(li2.m5067h("unknown host: ", host), e);
            } catch (IOException e2) {
                throw new k13("error while creating socket to " + uri, e2);
            }
        }
        if (scheme == null || !scheme.equals("wss")) {
            throw new k13(li2.m5067h("unsupported protocol: ", scheme));
        }
        if (port == -1) {
            port = 443;
        }
        String str = this.f5943e;
        SSLSessionCache sSLSessionCache = null;
        if (str != null) {
            try {
                sSLSessionCache = new SSLSessionCache(new File(str));
            } catch (IOException e3) {
                this.f5947i.m7205p("Failed to initialize SSL session cache", e3, new Object[0]);
            }
        }
        try {
            SSLSocket sSLSocket = (SSLSocket) SSLCertificateSocketFactory.getDefault(60000, sSLSessionCache).createSocket(host, port);
            if (HttpsURLConnection.getDefaultHostnameVerifier().verify(host, sSLSocket.getSession())) {
                return sSLSocket;
            }
            throw new k13("Error while verifying secure socket to " + uri);
        } catch (UnknownHostException e4) {
            throw new k13(li2.m5067h("unknown host: ", host), e4);
        } catch (IOException e5) {
            throw new k13("error while creating secure socket to " + uri, e5);
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m4337e(byte b, byte[] bArr) {
        if (this.f5939a != 3) {
            this.f5941c.m7387m(new k13("error while sending data: not connected"));
        } else {
            try {
                this.f5945g.m5208b(b, bArr);
            } catch (IOException e) {
                this.f5941c.m7387m(new k13("Failed to send frame", e));
                m4333a();
            }
        }
    }
}
