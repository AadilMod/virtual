package p000;

/* JADX INFO: renamed from: el */
/* JADX INFO: loaded from: classes.dex */
public final class C0316el {

    /* JADX INFO: renamed from: a */
    public final i51 f3541a;

    /* JADX INFO: renamed from: b */
    public final boolean f3542b;

    /* JADX INFO: renamed from: c */
    public final boolean f3543c;

    public C0316el(i51 i51Var, boolean z, boolean z2) {
        this.f3541a = i51Var;
        this.f3542b = z;
        this.f3543c = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2751a(C1067yo c1067yo) {
        return (this.f3542b && !this.f3543c) || this.f3541a.f5391a.mo1775l(c1067yo);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2752b(iw1 iw1Var) {
        if (iw1Var.isEmpty()) {
            return this.f3542b && !this.f3543c;
        }
        return m2751a(iw1Var.m4226v());
    }
}
