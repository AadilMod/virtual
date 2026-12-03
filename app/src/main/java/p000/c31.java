package p000;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c31 extends SocketAddress {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f1547f = 0;

    /* JADX INFO: renamed from: a */
    public final InetSocketAddress f1548a;

    /* JADX INFO: renamed from: b */
    public final InetSocketAddress f1549b;

    /* JADX INFO: renamed from: c */
    public final Map f1550c;

    /* JADX INFO: renamed from: d */
    public final String f1551d;

    /* JADX INFO: renamed from: e */
    public final String f1552e;

    public c31(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        Map map = Collections.EMPTY_MAP;
        wx0.m8388l(inetSocketAddress2, "targetAddress");
        wx0.m8392p(inetSocketAddress, "The proxy address %s is not resolved", !inetSocketAddress.isUnresolved());
        this.f1548a = inetSocketAddress;
        this.f1549b = inetSocketAddress2;
        this.f1550c = map;
        this.f1551d = str;
        this.f1552e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c31)) {
            return false;
        }
        c31 c31Var = (c31) obj;
        return Objects.equals(this.f1548a, c31Var.f1548a) && Objects.equals(this.f1549b, c31Var.f1549b) && Objects.equals(this.f1550c, c31Var.f1550c) && Objects.equals(this.f1551d, c31Var.f1551d) && Objects.equals(this.f1552e, c31Var.f1552e);
    }

    public final int hashCode() {
        return Objects.hash(this.f1548a, this.f1549b, this.f1551d, this.f1552e, this.f1550c);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f1548a, "proxyAddr");
        y90VarM8980u.m8760d(this.f1549b, "targetAddr");
        y90VarM8980u.m8760d(this.f1550c, "headers");
        y90VarM8980u.m8760d(this.f1551d, "username");
        y90VarM8980u.m8762g("hasPassword", this.f1552e != null);
        return y90VarM8980u.toString();
    }
}
