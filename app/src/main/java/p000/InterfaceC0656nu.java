package p000;

import java.util.Set;

/* JADX INFO: renamed from: nu */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0656nu {
    /* JADX INFO: renamed from: a */
    default Object mo5687a(Class cls) {
        return mo5693g(d22.m2178a(cls));
    }

    /* JADX INFO: renamed from: b */
    d12 mo5688b(d22 d22Var);

    /* JADX INFO: renamed from: c */
    default Set mo5689c(d22 d22Var) {
        return (Set) mo5688b(d22Var).get();
    }

    /* JADX INFO: renamed from: d */
    default d12 mo5690d(Class cls) {
        return mo5692f(d22.m2178a(cls));
    }

    /* JADX INFO: renamed from: e */
    vu1 mo5691e(d22 d22Var);

    /* JADX INFO: renamed from: f */
    d12 mo5692f(d22 d22Var);

    /* JADX INFO: renamed from: g */
    default Object mo5693g(d22 d22Var) {
        d12 d12VarMo5692f = mo5692f(d22Var);
        if (d12VarMo5692f == null) {
            return null;
        }
        return d12VarMo5692f.get();
    }

    /* JADX INFO: renamed from: h */
    default vu1 mo5694h(Class cls) {
        return mo5691e(d22.m2178a(cls));
    }
}
