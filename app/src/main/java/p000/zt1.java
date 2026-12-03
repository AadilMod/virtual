package p000;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public class zt1 {

    /* JADX INFO: renamed from: b */
    public static final Logger f15732b;

    /* JADX INFO: renamed from: c */
    public static final zt1 f15733c;

    /* JADX INFO: renamed from: a */
    public final hy1 f15734a;

    static {
        zt1 zt1Var;
        Logger logger = Logger.getLogger(zt1.class.getName());
        f15732b = logger;
        hy1 hy1Var = hy1.f5280d;
        ClassLoader classLoader = zt1.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e) {
            logger.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e2) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e2);
                zt1Var = new zt1(hy1Var);
            }
        }
        zt1Var = new yt1(hy1Var);
        f15733c = zt1Var;
    }

    public zt1(hy1 hy1Var) {
        wx0.m8388l(hy1Var, "platform");
        this.f15734a = hy1Var;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m9259c(String str) {
        if (str.contains("_")) {
            return false;
        }
        try {
            wx0.m8382f(str, "Userinfo must not be present on authority: '%s'", x01.m8422a(str).getAuthority().indexOf(64) == -1);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo8941a(SSLSocket sSLSocket, String str, List list) {
        this.f15734a.mo2476c(sSLSocket, str, list);
    }

    /* JADX INFO: renamed from: b */
    public String mo8942b(SSLSocket sSLSocket) {
        return this.f15734a.mo2477d(sSLSocket);
    }

    /* JADX INFO: renamed from: d */
    public String mo8943d(SSLSocket sSLSocket, String str, List list) {
        hy1 hy1Var = this.f15734a;
        if (list != null) {
            mo8941a(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strMo8942b = mo8942b(sSLSocket);
            if (strMo8942b != null) {
                hy1Var.mo3200a(sSLSocket);
                return strMo8942b;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } catch (Throwable th) {
            hy1Var.mo3200a(sSLSocket);
            throw th;
        }
    }
}
