package p000;

/* JADX INFO: renamed from: ks */
/* JADX INFO: loaded from: classes.dex */
public final class C0543ks extends j22 {
    /* JADX INFO: renamed from: c */
    public final nb0 m4862c(String str) {
        yx0.m8961b(str, "Provided document path must not be null.");
        v82 v82Var = (v82) this.f5950a.f5344e.m7278a(v82.m7942z(str));
        if (v82Var.f11958a.size() % 2 == 0) {
            return new nb0(new jb0(v82Var), this.f5951b);
        }
        throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + v82Var.mo5642q() + " has " + v82Var.f11958a.size());
    }
}
