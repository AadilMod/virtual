package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class dg0 {

    /* JADX INFO: renamed from: a */
    public final lh2 f2991a;

    /* JADX INFO: renamed from: b */
    public final Executor f2992b;

    public dg0(lh2 lh2Var, Executor executor) {
        this.f2991a = lh2Var;
        this.f2992b = executor;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof dg0) && this.f2991a == ((dg0) obj).f2991a;
    }

    public final int hashCode() {
        return this.f2991a.hashCode();
    }
}
