package p000;

/* JADX INFO: loaded from: classes.dex */
public final class tp1 {

    /* JADX INFO: renamed from: a */
    public final int f12478a;

    /* JADX INFO: renamed from: b */
    public final k12 f12479b;

    /* JADX INFO: renamed from: c */
    public final fo2 f12480c;

    /* JADX INFO: renamed from: d */
    public final uc2 f12481d;

    /* JADX INFO: renamed from: e */
    public final oh1 f12482e;

    /* JADX INFO: renamed from: f */
    public final C0731pn f12483f;

    /* JADX INFO: renamed from: g */
    public final hh1 f12484g;

    /* JADX INFO: renamed from: h */
    public final sn1 f12485h;

    /* JADX INFO: renamed from: i */
    public final xp1 f12486i;

    public tp1(C0640ne c0640ne) {
        Integer num = (Integer) c0640ne.f8396a;
        wx0.m8388l(num, "defaultPort not set");
        this.f12478a = num.intValue();
        k12 k12Var = (k12) c0640ne.f8397b;
        wx0.m8388l(k12Var, "proxyDetector not set");
        this.f12479b = k12Var;
        fo2 fo2Var = (fo2) c0640ne.f8398c;
        wx0.m8388l(fo2Var, "syncContext not set");
        this.f12480c = fo2Var;
        uc2 uc2Var = (uc2) c0640ne.f8399d;
        wx0.m8388l(uc2Var, "serviceConfigParser not set");
        this.f12481d = uc2Var;
        this.f12482e = (oh1) c0640ne.f8400e;
        this.f12483f = (C0731pn) c0640ne.f8401f;
        this.f12484g = (hh1) c0640ne.f8402g;
        sn1 sn1Var = (C0777qv) c0640ne.f8403h;
        this.f12485h = sn1Var == null ? new sg1(2) : sn1Var;
        this.f12486i = (xp1) c0640ne.f8404i;
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8763h("defaultPort", String.valueOf(this.f12478a));
        y90VarM8980u.m8760d(this.f12479b, "proxyDetector");
        y90VarM8980u.m8760d(this.f12480c, "syncContext");
        y90VarM8980u.m8760d(this.f12481d, "serviceConfigParser");
        y90VarM8980u.m8760d(null, "customArgs");
        y90VarM8980u.m8760d(this.f12482e, "scheduledExecutorService");
        y90VarM8980u.m8760d(this.f12483f, "channelLogger");
        y90VarM8980u.m8760d(this.f12484g, "executor");
        y90VarM8980u.m8760d(null, "overrideAuthority");
        y90VarM8980u.m8760d(this.f12485h, "metricRecorder");
        y90VarM8980u.m8760d(this.f12486i, "nameResolverRegistry");
        return y90VarM8980u.toString();
    }
}
