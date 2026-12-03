package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ip3 implements rg3 {

    /* JADX INFO: renamed from: a */
    public final HashMap f5721a;

    /* JADX INFO: renamed from: b */
    public final HashMap f5722b;

    /* JADX INFO: renamed from: c */
    public final HashMap f5723c;

    /* JADX INFO: renamed from: d */
    public final HashMap f5724d;

    public /* synthetic */ ip3(ya3 ya3Var) {
        this.f5721a = new HashMap((HashMap) ya3Var.f14817c);
        this.f5722b = new HashMap((HashMap) ya3Var.f14816b);
        this.f5723c = new HashMap((HashMap) ya3Var.f14818d);
        this.f5724d = new HashMap((HashMap) ya3Var.f14819e);
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: f */
    public final ye3 mo1790f(ry0 ry0Var) {
        String str = (String) ry0Var.f11742b;
        HashMap map = this.f5722b;
        if (map.containsKey(str)) {
            return ((yn3) map.get(str)).f15059b.mo2256f(ry0Var);
        }
        throw new GeneralSecurityException(hl0.m3742g("No Key Parser for requested key type ", str, " available"));
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: g */
    public final ry0 mo1791g(ye3 ye3Var) {
        Class<?> cls = ye3Var.getClass();
        HashMap map = this.f5721a;
        if (map.containsKey(cls)) {
            return ((ao3) map.get(ye3Var.getClass())).f904b.mo1127c(ye3Var);
        }
        throw new GeneralSecurityException(hl0.m3742g("No Key serializer for ", String.valueOf(ye3Var.getClass()), " available"));
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: h */
    public final za3 mo1792h(hg3 hg3Var) throws GeneralSecurityException {
        Class<?> cls = hg3Var.getClass();
        HashMap map = this.f5723c;
        if (map.containsKey(cls)) {
            return ((so3) map.get(hg3Var.getClass())).f12080b.mo2724k(hg3Var);
        }
        throw new GeneralSecurityException(hl0.m3742g("No Key Format serializer for ", String.valueOf(hg3Var.getClass()), " available"));
    }

    @Override // p000.rg3
    /* JADX INFO: renamed from: i */
    public final hg3 mo1793i(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        HashMap map = this.f5724d;
        if (map.containsKey(str)) {
            return ((qo3) map.get(str)).f11089b.mo2721b(za3Var);
        }
        throw new GeneralSecurityException(hl0.m3742g("No Parameters Parser for requested key type ", str, " available"));
    }
}
