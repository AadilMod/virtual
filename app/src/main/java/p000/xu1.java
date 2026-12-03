package p000;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class xu1 implements na1 {

    /* JADX INFO: renamed from: b */
    public final C0353fl f14589b = new C0353fl(0);

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            C0353fl c0353fl = this.f14589b;
            if (i >= c0353fl.f277c) {
                return;
            }
            uu1 uu1Var = (uu1) c0353fl.m213g(i);
            Object objM217k = this.f14589b.m217k(i);
            tu1 tu1Var = uu1Var.f13003b;
            if (uu1Var.f13005d == null) {
                uu1Var.f13005d = uu1Var.f13004c.getBytes(na1.f8329a);
            }
            tu1Var.mo7229a(uu1Var.f13005d, objM217k, messageDigest);
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m8648c(uu1 uu1Var) {
        C0353fl c0353fl = this.f14589b;
        return c0353fl.containsKey(uu1Var) ? c0353fl.get(uu1Var) : uu1Var.f13002a;
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof xu1) {
            return this.f14589b.equals(((xu1) obj).f14589b);
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        return this.f14589b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f14589b + '}';
    }
}
