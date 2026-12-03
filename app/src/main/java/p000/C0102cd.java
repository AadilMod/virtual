package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: cd */
/* JADX INFO: loaded from: classes.dex */
public final class C0102cd extends ue1 {

    /* JADX INFO: renamed from: b */
    public final ve1 f1649b;

    /* JADX INFO: renamed from: c */
    public final ue1 f1650c;

    public C0102cd(String str) {
        ve1 ve1VarM7981a = ve1.m7981a();
        wx0.m8388l(ve1VarM7981a, "registry");
        this.f1649b = ve1VarM7981a;
        wx0.m8388l(str, "defaultPolicy");
        ue1 ue1VarM7982b = ve1VarM7981a.m7982b(str);
        if (ue1VarM7982b == null) {
            ak2 ak2VarM242h = ak2.f308m.m242h("Could not find policy '" + str + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
            ue1VarM7982b = new lo0(new oe1(qe1.m6742a(ak2VarM242h)), ak2VarM242h);
        }
        this.f1650c = ue1VarM7982b;
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: a */
    public final String mo1027a() {
        return "auto_configured_internal";
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: b */
    public final v41 mo1028b(f40 f40Var) {
        return new C0066bd(this, f40Var);
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: c */
    public final up1 mo1029c(Map map) {
        List listM3342I;
        if (map != null) {
            try {
                listM3342I = gf2.m3342I(gf2.m3363q(map));
            } catch (RuntimeException e) {
                return new up1(ak2.f302g.m242h("can't parse load balancer configuration").m241g(e));
            }
        } else {
            listM3342I = null;
        }
        if (listM3342I == null || listM3342I.isEmpty()) {
            return null;
        }
        return gf2.m3336A(listM3342I, this.f1649b);
    }
}
