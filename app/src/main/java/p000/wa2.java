package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wa2 {

    /* JADX INFO: renamed from: a */
    public int f13795a;

    /* JADX INFO: renamed from: b */
    public int f13796b;

    /* JADX INFO: renamed from: c */
    public int f13797c;

    /* JADX INFO: renamed from: d */
    public int f13798d;

    /* JADX INFO: renamed from: e */
    public int f13799e;

    /* JADX INFO: renamed from: f */
    public int f13800f;

    /* JADX INFO: renamed from: g */
    public boolean f13801g;

    /* JADX INFO: renamed from: h */
    public boolean f13802h;

    /* JADX INFO: renamed from: a */
    public final void m8219a(int i, int i2) {
        this.f13797c = i;
        this.f13798d = i2;
        this.f13802h = true;
        if (this.f13801g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f13795a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f13796b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f13795a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f13796b = i2;
        }
    }
}
