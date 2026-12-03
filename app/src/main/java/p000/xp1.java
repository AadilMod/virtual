package p000;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.ServiceConfigurationError;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class xp1 {

    /* JADX INFO: renamed from: d */
    public static final Logger f14536d = Logger.getLogger(xp1.class.getName());

    /* JADX INFO: renamed from: e */
    public static xp1 f14537e;

    /* JADX INFO: renamed from: a */
    public String f14538a = "unknown";

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f14539b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    public t62 f14540c = t62.f12265m;

    /* JADX INFO: renamed from: a */
    public static synchronized xp1 m8623a() {
        try {
            if (f14537e == null) {
                try {
                    List<wp1> listM7895q = v41.m7895q(wp1.class, Arrays.asList(new ab0()).iterator(), new p41(29), new eh1(2));
                    if (listM7895q.isEmpty()) {
                        f14536d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                    }
                    f14537e = new xp1();
                    for (wp1 wp1Var : listM7895q) {
                        f14536d.fine("Service loader found " + wp1Var);
                        xp1 xp1Var = f14537e;
                        synchronized (xp1Var) {
                            wp1Var.getClass();
                            xp1Var.f14539b.add(wp1Var);
                        }
                    }
                    f14537e.m8625c();
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14537e;
    }

    /* JADX INFO: renamed from: b */
    public final wp1 m8624b(String str) {
        t62 t62Var;
        if (str == null) {
            return null;
        }
        synchronized (this) {
            t62Var = this.f14540c;
        }
        return (wp1) t62Var.get(str.toLowerCase(Locale.US));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m8625c() {
        try {
            HashMap map = new HashMap();
            String str = "unknown";
            byte b = -2147483648;
            for (wp1 wp1Var : this.f14539b) {
                wp1Var.getClass();
                if (((wp1) map.get("dns")) == null) {
                    map.put("dns", wp1Var);
                }
                if (b < 5) {
                    str = "dns";
                    b = 5;
                }
            }
            this.f14540c = t62.m7423b(map);
            this.f14538a = str;
        } catch (Throwable th) {
            throw th;
        }
    }
}
