package p000;

/* JADX INFO: loaded from: classes.dex */
public final class hp2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0074bl f5126a;

    /* JADX INFO: renamed from: b */
    public final boolean f5127b;

    /* JADX INFO: renamed from: c */
    public final d41 f5128c;

    /* JADX INFO: renamed from: d */
    public final d41 f5129d;

    /* JADX INFO: renamed from: e */
    public final d41 f5130e;

    public hp2(AbstractC0074bl abstractC0074bl, boolean z, d41 d41Var, d41 d41Var2, d41 d41Var3) {
        this.f5126a = abstractC0074bl;
        this.f5127b = z;
        this.f5128c = d41Var;
        this.f5129d = d41Var2;
        this.f5130e = d41Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hp2.class != obj.getClass()) {
            return false;
        }
        hp2 hp2Var = (hp2) obj;
        if (this.f5127b == hp2Var.f5127b && this.f5126a.equals(hp2Var.f5126a) && this.f5128c.equals(hp2Var.f5128c) && this.f5129d.equals(hp2Var.f5129d)) {
            return this.f5130e.equals(hp2Var.f5130e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5130e.f2849a.hashCode() + ((this.f5129d.f2849a.hashCode() + ((this.f5128c.f2849a.hashCode() + (((this.f5126a.hashCode() * 31) + (this.f5127b ? 1 : 0)) * 31)) * 31)) * 31);
    }
}
