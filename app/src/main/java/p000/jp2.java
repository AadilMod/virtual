package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jp2 extends iw2 {

    /* JADX INFO: renamed from: n */
    public final n42 f6312n;

    public jp2(n42 n42Var) {
        this.f6312n = n42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jp2) && this.f6312n.equals(((jp2) obj).f6312n);
    }

    public final int hashCode() {
        return this.f6312n.hashCode();
    }

    public final String toString() {
        return "PipelineWrapper(pipeline=" + this.f6312n + ')';
    }
}
