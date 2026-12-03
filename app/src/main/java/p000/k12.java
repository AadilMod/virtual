package p000;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class k12 {

    /* JADX INFO: renamed from: c */
    public static final Logger f6475c = Logger.getLogger(k12.class.getName());

    /* JADX INFO: renamed from: d */
    public static final eh1 f6476d;

    /* JADX INFO: renamed from: e */
    public static final vh1 f6477e;

    /* JADX INFO: renamed from: a */
    public final vm2 f6478a;

    /* JADX INFO: renamed from: b */
    public final eh1 f6479b;

    static {
        int i = 6;
        f6476d = new eh1(i);
        f6477e = new vh1(i);
    }

    public k12() {
        vh1 vh1Var = f6477e;
        vh1Var.getClass();
        this.f6478a = vh1Var;
        eh1 eh1Var = f6476d;
        eh1Var.getClass();
        this.f6479b = eh1Var;
    }

    /* JADX INFO: renamed from: a */
    public final c31 m4618a(InetSocketAddress inetSocketAddress) throws IOException {
        URL url;
        c31 c31Var;
        if (inetSocketAddress != null) {
            Logger logger = f6475c;
            try {
                URI uri = new URI("https", null, inetSocketAddress.getHostString(), inetSocketAddress.getPort(), null, null, null);
                ProxySelector proxySelector = (ProxySelector) this.f6478a.get();
                if (proxySelector == null) {
                    logger.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> listSelect = proxySelector.select(uri);
                if (listSelect == null || listSelect.isEmpty()) {
                    StringBuilder sb = new StringBuilder("ProxySelector ");
                    sb.append(proxySelector.getClass().getName());
                    sb.append(" returned ");
                    throw new IOException(li2.m5071l(sb, listSelect == null ? "null" : "an empty list", ", which violates the java.net.ProxySelector#select(URI) contract"));
                }
                if (listSelect.size() > 1) {
                    logger.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = listSelect.get(0);
                if (proxy.type() != Proxy.Type.DIRECT) {
                    InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
                    String hostString = inetSocketAddress2.getHostString();
                    InetAddress address = inetSocketAddress2.getAddress();
                    int port = inetSocketAddress2.getPort();
                    this.f6479b.getClass();
                    try {
                        url = new URL("https", hostString, port, "");
                    } catch (MalformedURLException unused) {
                        logger.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", hostString});
                        url = null;
                    }
                    PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostString, address, port, "https", "", null, url, Authenticator.RequestorType.PROXY);
                    if (inetSocketAddress2.isUnresolved()) {
                        inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
                    }
                    int i = c31.f1547f;
                    Map map = Collections.EMPTY_MAP;
                    if (passwordAuthenticationRequestPasswordAuthentication == null) {
                        c31Var = new c31(inetSocketAddress2, inetSocketAddress, null, null);
                    } else {
                        c31Var = new c31(inetSocketAddress2, inetSocketAddress, passwordAuthenticationRequestPasswordAuthentication.getUserName(), passwordAuthenticationRequestPasswordAuthentication.getPassword() != null ? new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()) : null);
                    }
                    return c31Var;
                }
            } catch (URISyntaxException e) {
                logger.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e);
                return null;
            }
        }
        return null;
    }
}
