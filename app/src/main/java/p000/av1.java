package p000;

/* JADX INFO: loaded from: classes.dex */
public final class av1 {

    /* JADX INFO: renamed from: a */
    public final ni0 f1018a;

    /* JADX INFO: renamed from: b */
    public final zu1 f1019b;

    public av1(ni0 ni0Var, zu1 zu1Var) {
        ni0Var.getClass();
        zu1Var.getClass();
        this.f1018a = ni0Var;
        this.f1019b = zu1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av1)) {
            return false;
        }
        av1 av1Var = (av1) obj;
        return mb1.m5298b(this.f1018a, av1Var.f1018a) && this.f1019b == av1Var.f1019b;
    }

    public final int hashCode() {
        return this.f1019b.hashCode() + (this.f1018a.hashCode() * 31);
    }
}
