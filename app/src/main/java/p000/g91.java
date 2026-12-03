package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class g91 extends hf1 implements ta0, y41 {

    /* JADX INFO: renamed from: m */
    public q91 f4407m;

    @Override // p000.y41
    /* JADX INFO: renamed from: b */
    public final ur1 mo1031b() {
        return null;
    }

    @Override // p000.ta0
    /* JADX INFO: renamed from: c */
    public final void mo1391c() {
        m3292p().m6696L(this);
    }

    public c91 getParent() {
        return m3292p();
    }

    @Override // p000.y41
    public final boolean isActive() {
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final q91 m3292p() {
        q91 q91Var = this.f4407m;
        if (q91Var != null) {
            return q91Var;
        }
        mb1.m5284A("job");
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo2239q();

    /* JADX INFO: renamed from: r */
    public abstract void mo2240r(Throwable th);

    @Override // p000.hf1
    public final String toString() {
        return getClass().getSimpleName() + '@' + f40.m2937l(this) + "[job@" + f40.m2937l(m3292p()) + ']';
    }
}
