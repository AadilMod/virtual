package p000;

import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public final class ao0 {

    /* JADX INFO: renamed from: g */
    public static final an1 f884g;

    /* JADX INFO: renamed from: h */
    public static final an1 f885h;

    /* JADX INFO: renamed from: i */
    public static final an1 f886i;

    /* JADX INFO: renamed from: j */
    public static volatile String f887j;

    /* JADX INFO: renamed from: a */
    public final C0980wb f888a;

    /* JADX INFO: renamed from: b */
    public final mm0 f889b;

    /* JADX INFO: renamed from: c */
    public final im0 f890c;

    /* JADX INFO: renamed from: d */
    public final C0865t7 f891d;

    /* JADX INFO: renamed from: e */
    public final String f892e;

    /* JADX INFO: renamed from: f */
    public final pm0 f893f;

    static {
        eh1 eh1Var = fn1.f4069d;
        BitSet bitSet = cn1.f1766d;
        f884g = new an1("x-goog-api-client", eh1Var);
        f885h = new an1("google-cloud-resource-prefix", eh1Var);
        f886i = new an1("x-goog-request-params", eh1Var);
        f887j = "gl-java/";
    }

    public ao0(C0980wb c0980wb, mm0 mm0Var, im0 im0Var, w30 w30Var, pm0 pm0Var, C0865t7 c0865t7) {
        this.f888a = c0980wb;
        this.f893f = pm0Var;
        this.f889b = mm0Var;
        this.f890c = im0Var;
        this.f891d = c0865t7;
        this.f892e = hl0.m3743h("projects/", w30Var.f13703a, "/databases/", w30Var.f13704b);
    }
}
