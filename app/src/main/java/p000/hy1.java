package p000;

import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public class hy1 {

    /* JADX INFO: renamed from: b */
    public static final Logger f5278b;

    /* JADX INFO: renamed from: c */
    public static final String[] f5279c;

    /* JADX INFO: renamed from: d */
    public static final hy1 f5280d;

    /* JADX INFO: renamed from: a */
    public final Provider f5281a;

    static {
        Object obj;
        Provider provider;
        Provider provider2;
        hy1 hy1Var;
        Logger logger = Logger.getLogger(hy1.class.getName());
        f5278b = logger;
        f5279c = new String[]{"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i = 0;
        loop0: while (true) {
            obj = null;
            if (i >= length) {
                provider = null;
                break;
            }
            Provider provider3 = providers[i];
            for (String str : f5279c) {
                if (str.equals(provider3.getClass().getName())) {
                    logger.log(Level.FINE, "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i++;
        }
        if (provider != null) {
            int i2 = 15;
            s31 s31Var = new s31(obj, "setUseSessionTickets", new Class[]{Boolean.TYPE}, i2);
            s31 s31Var2 = new s31(obj, "setHostname", new Class[]{String.class}, i2);
            s31 s31Var3 = new s31(byte[].class, "getAlpnSelectedProtocol", new Class[0], i2);
            s31 s31Var4 = new s31(obj, "setAlpnProtocols", new Class[]{byte[].class}, i2);
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            int i3 = 1;
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    hy1.class.getClassLoader().loadClass("android.net.Network");
                } catch (ClassNotFoundException e) {
                    logger.log(Level.FINE, "Can't find class", (Throwable) e);
                    try {
                        hy1.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        i3 = 2;
                    } catch (ClassNotFoundException e2) {
                        logger.log(Level.FINE, "Can't find class", (Throwable) e2);
                        i3 = 3;
                    }
                }
            }
            hy1Var = new dy1(s31Var, s31Var2, s31Var3, s31Var4, provider, i3);
        } else {
            try {
                Provider provider4 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                        sSLContext.init(null, null, null);
                        SSLEngine.class.getMethod("getApplicationProtocol", null).invoke(sSLContext.createSSLEngine(), null);
                        hy1Var = new ey1(provider4, SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException unused2) {
                        Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                        try {
                            hy1Var = new fy1(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider4);
                        } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                            provider2 = provider4;
                            hy1Var = new hy1(provider2);
                        }
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                    provider2 = provider4;
                    hy1Var = new hy1(provider2);
                }
            } catch (NoSuchAlgorithmException e3) {
                qm0.m6797h(e3);
                return;
            }
        }
        f5280d = hy1Var;
    }

    public hy1(Provider provider) {
        this.f5281a = provider;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m3912b(List list) {
        C0802rj c0802rj = new C0802rj();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a12 a12Var = (a12) list.get(i);
            if (a12Var != a12.HTTP_1_0) {
                c0802rj.m7021J(a12Var.f14a.length());
                c0802rj.m7028Q(a12Var.f14a);
            }
        }
        return c0802rj.mo5223k(c0802rj.f11564b);
    }

    /* JADX INFO: renamed from: d */
    public String mo2477d(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public int mo2478e() {
        return 3;
    }

    /* JADX INFO: renamed from: a */
    public void mo3200a(SSLSocket sSLSocket) {
    }

    /* JADX INFO: renamed from: c */
    public void mo2476c(SSLSocket sSLSocket, String str, List list) {
    }
}
