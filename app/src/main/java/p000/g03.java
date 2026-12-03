package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g03 {

    /* JADX INFO: renamed from: a */
    public final o22 f4315a;

    /* JADX INFO: renamed from: b */
    public final qb0 f4316b;

    /* JADX INFO: renamed from: c */
    public final qb0 f4317c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f4318d;

    /* JADX INFO: renamed from: e */
    public final boolean f4319e;

    /* JADX INFO: renamed from: f */
    public final d41 f4320f;

    /* JADX INFO: renamed from: g */
    public final boolean f4321g;

    /* JADX INFO: renamed from: h */
    public final boolean f4322h;

    /* JADX INFO: renamed from: i */
    public final boolean f4323i;

    public g03(o22 o22Var, qb0 qb0Var, qb0 qb0Var2, ArrayList arrayList, boolean z, d41 d41Var, boolean z2, boolean z3, boolean z4) {
        this.f4315a = o22Var;
        this.f4316b = qb0Var;
        this.f4317c = qb0Var2;
        this.f4318d = arrayList;
        this.f4319e = z;
        this.f4320f = d41Var;
        this.f4321g = z2;
        this.f4322h = z3;
        this.f4323i = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g03)) {
            return false;
        }
        g03 g03Var = (g03) obj;
        if (this.f4319e == g03Var.f4319e && this.f4321g == g03Var.f4321g && this.f4322h == g03Var.f4322h && this.f4315a.equals(g03Var.f4315a) && this.f4320f.equals(g03Var.f4320f) && this.f4316b.equals(g03Var.f4316b) && this.f4317c.equals(g03Var.f4317c) && this.f4323i == g03Var.f4323i) {
            return this.f4318d.equals(g03Var.f4318d);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f4320f.f2849a.hashCode() + ((this.f4318d.hashCode() + ((this.f4317c.hashCode() + ((this.f4316b.hashCode() + (this.f4315a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + (this.f4319e ? 1 : 0)) * 31) + (this.f4321g ? 1 : 0)) * 31) + (this.f4322h ? 1 : 0)) * 31) + (this.f4323i ? 1 : 0);
    }

    public final String toString() {
        return "ViewSnapshot(" + this.f4315a + ", " + this.f4316b + ", " + this.f4317c + ", " + this.f4318d + ", isFromCache=" + this.f4319e + ", mutatedKeys=" + this.f4320f.f2849a.size() + ", didSyncStateChange=" + this.f4321g + ", excludesMetadataChanges=" + this.f4322h + ", hasCachedResults=" + this.f4323i + ")";
    }
}
