package p000;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sm0 {

    /* JADX INFO: renamed from: a */
    public final HashMap f12055a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final hm0 f12056b;

    /* JADX INFO: renamed from: c */
    public final C0006a5 f12057c;

    /* JADX INFO: renamed from: d */
    public final C0006a5 f12058d;

    public sm0(hm0 hm0Var, vu1 vu1Var, vu1 vu1Var2) {
        this.f12056b = hm0Var;
        this.f12057c = new C0006a5(vu1Var, 1);
        this.f12058d = new C0006a5(vu1Var2, 0);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized rm0 m7316a(m72 m72Var) {
        rm0 rm0Var;
        try {
            rm0Var = (rm0) this.f12055a.get(m72Var);
            if (rm0Var == null) {
                t30 t30Var = new t30();
                t30Var.f12224h = 2;
                t30Var.f12226j = false;
                hm0 hm0Var = this.f12056b;
                hm0Var.m3763b();
                if (!"[DEFAULT]".equals(hm0Var.f5067b)) {
                    hm0 hm0Var2 = this.f12056b;
                    hm0Var2.m3763b();
                    String str = hm0Var2.f5067b;
                    synchronized (t30Var) {
                        if (t30Var.f12226j) {
                            throw new v30("Modifications to DatabaseConfig objects must occur before they are in use");
                        }
                        if (str == null || str.isEmpty()) {
                            throw new IllegalArgumentException("Session identifier is not allowed to be empty or null!");
                        }
                        t30Var.f12222f = str;
                    }
                }
                hm0 hm0Var3 = this.f12056b;
                synchronized (t30Var) {
                    t30Var.f12225i = hm0Var3;
                }
                t30Var.f12219c = this.f12057c;
                t30Var.f12220d = this.f12058d;
                rm0 rm0Var2 = new rm0(t30Var, m72Var);
                this.f12055a.put(m72Var, rm0Var2);
                rm0Var = rm0Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return rm0Var;
    }
}
