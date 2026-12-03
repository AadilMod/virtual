package p000;

import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class cu1 {

    /* JADX INFO: renamed from: a */
    public static final List f2568a = Collections.unmodifiableList(Arrays.asList(a12.HTTP_2));

    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX INFO: renamed from: a */
    public static SSLSocket m1893a(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i, C1000wv c1000wv) throws IOException {
        a12 a12Var;
        wx0.m8388l(sSLSocketFactory, "sslSocketFactory");
        wx0.m8388l(socket, "socket");
        wx0.m8388l(c1000wv, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i, true);
        String[] strArr = c1000wv.f14102b;
        String[] strArr2 = strArr != null ? (String[]) kw2.m4894a(strArr, sSLSocket.getEnabledCipherSuites()) : null;
        String[] strArr3 = (String[]) kw2.m4894a(c1000wv.f14103c, sSLSocket.getEnabledProtocols());
        C0963vv c0963vv = new C0963vv(c1000wv);
        if (!c0963vv.f13553a) {
            C0933v1.m7860g("no cipher suites for cleartext connections");
            return null;
        }
        if (strArr2 == null) {
            c0963vv.f13555c = null;
        } else {
            c0963vv.f13555c = (String[]) strArr2.clone();
        }
        if (!c0963vv.f13553a) {
            C0933v1.m7860g("no TLS versions for cleartext connections");
            return null;
        }
        if (strArr3 == null) {
            c0963vv.f13556d = null;
        } else {
            c0963vv.f13556d = (String[]) strArr3.clone();
        }
        C1000wv c1000wv2 = new C1000wv(c0963vv);
        sSLSocket.setEnabledProtocols(c1000wv2.f14103c);
        String[] strArr4 = c1000wv2.f14102b;
        if (strArr4 != null) {
            sSLSocket.setEnabledCipherSuites(strArr4);
        }
        zt1 zt1Var = zt1.f15733c;
        boolean z = c1000wv.f14104d;
        List list = f2568a;
        String strMo8943d = zt1Var.mo8943d(sSLSocket, str, z ? list : null);
        if (strMo8943d.equals("http/1.0")) {
            a12Var = a12.HTTP_1_0;
        } else if (strMo8943d.equals("http/1.1")) {
            a12Var = a12.HTTP_1_1;
        } else if (strMo8943d.equals("h2")) {
            a12Var = a12.HTTP_2;
        } else {
            if (!strMo8943d.equals("spdy/3.1")) {
                qm0.m6795e("Unexpected protocol: ".concat(strMo8943d));
                return null;
            }
            a12Var = a12.SPDY_3;
        }
        wx0.m8392p(strMo8943d, "Only " + list + " are supported, but negotiated protocol is %s", list.contains(a12Var));
        if (hostnameVerifier.verify((str.startsWith("[") && str.endsWith("]")) ? str.substring(1, str.length() - 1) : str, sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
    }
}
