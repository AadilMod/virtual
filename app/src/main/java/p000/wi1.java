package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wi1 {

    /* JADX INFO: renamed from: a */
    public final String f13906a;

    /* JADX INFO: renamed from: b */
    public final t61 f13907b;

    public wi1(String str, t61 t61Var) {
        this.f13906a = str;
        this.f13907b = t61Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi1)) {
            return false;
        }
        wi1 wi1Var = (wi1) obj;
        return this.f13906a.equals(wi1Var.f13906a) && this.f13907b.equals(wi1Var.f13907b);
    }

    public final int hashCode() {
        return this.f13907b.hashCode() + (this.f13906a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f13906a + ", range=" + this.f13907b + ')';
    }
}
