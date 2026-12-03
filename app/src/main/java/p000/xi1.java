package p000;

/* JADX INFO: loaded from: classes.dex */
public final class xi1 {

    /* JADX INFO: renamed from: a */
    public final kw1 f14424a;

    /* JADX INFO: renamed from: b */
    public final int[] f14425b;

    /* JADX INFO: renamed from: c */
    public final int f14426c;

    /* JADX INFO: renamed from: d */
    public final ja2 f14427d;

    /* JADX INFO: renamed from: e */
    public final int f14428e;

    /* JADX INFO: renamed from: f */
    public boolean f14429f;

    /* JADX INFO: renamed from: g */
    public boolean f14430g;

    /* JADX INFO: renamed from: h */
    public int f14431h;

    public xi1(kw1 kw1Var, String str) {
        this.f14424a = kw1Var;
        int i = kw1Var.f6983b.f8177d;
        this.f14426c = i;
        this.f14425b = new int[(i * 2) + 2];
        ja2 ja2Var = new ja2(23, false);
        ja2Var.f6097b = str;
        this.f14427d = ja2Var;
        this.f14428e = str.length();
        this.f14429f = false;
        this.f14430g = false;
    }

    /* JADX INFO: renamed from: a */
    public final String m8558a(int i) {
        m8559b(i);
        int i2 = i * 2;
        int[] iArr = this.f14425b;
        int i3 = iArr[i2];
        m8559b(i);
        int i4 = iArr[i2 + 1];
        if (i3 >= 0 || i4 >= 0) {
            return ((CharSequence) this.f14427d.f6097b).subSequence(i3, i4).toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m8559b(int i) {
        int i2;
        if (i < 0 || i > (i2 = this.f14426c)) {
            p41.m6406e(hl0.m3740e(i, "Group index out of bounds: "));
            return;
        }
        if (!this.f14429f) {
            C0933v1.m7860g("perhaps no match attempted");
            return;
        }
        if (i == 0 || this.f14430g) {
            return;
        }
        int[] iArr = this.f14425b;
        int i3 = iArr[1] + 1;
        int i4 = this.f14428e;
        if (this.f14424a.f6983b.m5540a(this.f14427d, iArr[0], i3 > i4 ? i4 : i3, this.f14431h, iArr, i2 + 1)) {
            this.f14430g = true;
        } else {
            C0933v1.m7860g("inconsistency in matching group data");
        }
    }
}
