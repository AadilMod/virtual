package p000;

/* JADX INFO: loaded from: classes.dex */
public final class z02 implements ix2 {

    /* JADX INFO: renamed from: a */
    public boolean f15193a = false;

    /* JADX INFO: renamed from: b */
    public boolean f15194b = false;

    /* JADX INFO: renamed from: c */
    public jk0 f15195c;

    /* JADX INFO: renamed from: d */
    public final y02 f15196d;

    public z02(y02 y02Var) {
        this.f15196d = y02Var;
    }

    @Override // p000.ix2
    /* JADX INFO: renamed from: b */
    public final ix2 mo4279b(String str) {
        if (this.f15193a) {
            throw new vf0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f15193a = true;
        this.f15196d.m8705f(this.f15195c, str, this.f15194b);
        return this;
    }

    @Override // p000.ix2
    /* JADX INFO: renamed from: c */
    public final ix2 mo4280c(boolean z) {
        if (this.f15193a) {
            throw new vf0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f15193a = true;
        this.f15196d.m8703b(this.f15195c, z ? 1 : 0, this.f15194b);
        return this;
    }
}
