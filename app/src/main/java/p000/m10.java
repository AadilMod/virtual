package p000;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class m10 implements dp2 {

    /* JADX INFO: renamed from: a */
    public final int f7579a;

    /* JADX INFO: renamed from: b */
    public final int f7580b;

    /* JADX INFO: renamed from: c */
    public r72 f7581c;

    public m10() {
        if (!iw2.m4229A(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            pt1.m6581o("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
            throw null;
        }
        this.f7579a = Integer.MIN_VALUE;
        this.f7580b = Integer.MIN_VALUE;
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: a */
    public final r72 mo2341a() {
        return this.f7581c;
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: e */
    public final void mo2343e(lh2 lh2Var) throws Throwable {
        lh2Var.m5054k(this.f7579a, this.f7580b);
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: f */
    public final void mo2344f(r72 r72Var) {
        this.f7581c = r72Var;
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: j */
    public final void mo3036j() {
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: k */
    public final void mo3037k() {
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: b */
    public void mo1112b(Drawable drawable) {
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: d */
    public final void mo2342d(lh2 lh2Var) {
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: g */
    public final void mo2345g(Drawable drawable) {
    }
}
