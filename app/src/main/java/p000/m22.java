package p000;

/* JADX INFO: loaded from: classes.dex */
public final class m22 extends o22 {

    /* JADX INFO: renamed from: a */
    public final n42 f7595a;

    public m22(n42 n42Var) {
        this.f7595a = n42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m22) && this.f7595a.equals(((m22) obj).f7595a);
    }

    public final int hashCode() {
        return this.f7595a.hashCode();
    }

    @Override // p000.o22
    public final String toString() {
        return "PipelineWrapper(pipeline=" + this.f7595a + ')';
    }
}
