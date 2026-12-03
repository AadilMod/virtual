package p000;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class ve1 {

    /* JADX INFO: renamed from: c */
    public static final Logger f13341c = Logger.getLogger(ve1.class.getName());

    /* JADX INFO: renamed from: d */
    public static ve1 f13342d;

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f13343a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f13344b = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public static synchronized ve1 m7981a() {
        try {
            if (f13342d == null) {
                List<ue1> listM7895q = v41.m7895q(ue1.class, hl0.m3745j(), new p41(18), new ae0(29));
                f13342d = new ve1();
                for (ue1 ue1Var : listM7895q) {
                    f13341c.fine("Service loader found " + ue1Var);
                    ve1 ve1Var = f13342d;
                    synchronized (ve1Var) {
                        ue1Var.getClass();
                        ve1Var.f13343a.add(ue1Var);
                    }
                }
                f13342d.m7983c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13342d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized ue1 m7982b(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.f13344b;
        wx0.m8388l(str, "policy");
        return (ue1) linkedHashMap.get(str);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m7983c() {
        this.f13344b.clear();
        for (ue1 ue1Var : this.f13343a) {
            String strMo1027a = ue1Var.mo1027a();
            if (((ue1) this.f13344b.get(strMo1027a)) == null) {
                this.f13344b.put(strMo1027a, ue1Var);
            }
        }
    }
}
