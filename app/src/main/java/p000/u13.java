package p000;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class u13 extends AbstractC0861t3 implements cl1 {

    /* JADX INFO: renamed from: c */
    public final Context f12609c;

    /* JADX INFO: renamed from: d */
    public final el1 f12610d;

    /* JADX INFO: renamed from: e */
    public C0097c8 f12611e;

    /* JADX INFO: renamed from: f */
    public WeakReference f12612f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ v13 f12613m;

    public u13(v13 v13Var, Context context, C0097c8 c0097c8) {
        this.f12613m = v13Var;
        this.f12609c = context;
        this.f12611e = c0097c8;
        el1 el1Var = new el1(context);
        el1Var.f3560r = 1;
        this.f12610d = el1Var;
        el1Var.f3553e = this;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: a */
    public final void mo4115a() {
        v13 v13Var = this.f12613m;
        if (v13Var.f13096i != this) {
            return;
        }
        if (v13Var.f13103p) {
            v13Var.f13097j = this;
            v13Var.f13098k = this.f12611e;
        } else {
            this.f12611e.m1339p(this);
        }
        this.f12611e = null;
        v13Var.m7867a(false);
        ActionBarContextView actionBarContextView = v13Var.f13093f;
        if (actionBarContextView.f477q == null) {
            actionBarContextView.m317e();
        }
        v13Var.f13090c.setHideOnContentScrollEnabled(v13Var.f13108u);
        v13Var.f13096i = null;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: b */
    public final View mo4116b() {
        WeakReference weakReference = this.f12612f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: c */
    public final el1 mo4117c() {
        return this.f12610d;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: d */
    public final MenuInflater mo4118d() {
        return new an2(this.f12609c);
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: e */
    public final CharSequence mo4119e() {
        return this.f12613m.f13093f.getSubtitle();
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: f */
    public final CharSequence mo4120f() {
        return this.f12613m.f13093f.getTitle();
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: g */
    public final void mo4121g() {
        if (this.f12613m.f13096i != this) {
            return;
        }
        el1 el1Var = this.f12610d;
        el1Var.m2778w();
        try {
            this.f12611e.m1340q(this, el1Var);
        } finally {
            el1Var.m2777v();
        }
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: h */
    public final boolean mo1444h(el1 el1Var, MenuItem menuItem) {
        C0097c8 c0097c8 = this.f12611e;
        if (c0097c8 != null) {
            return ((if2) c0097c8.f1599b).m4050Z(this, menuItem);
        }
        return false;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: i */
    public final boolean mo4122i() {
        return this.f12613m.f13093f.f485y;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: j */
    public final void mo4123j(View view) {
        this.f12613m.f13093f.setCustomView(view);
        this.f12612f = new WeakReference(view);
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: k */
    public final void mo1445k(el1 el1Var) {
        if (this.f12611e == null) {
            return;
        }
        mo4121g();
        C0711p3 c0711p3 = this.f12613m.f13093f.f470d;
        if (c0711p3 != null) {
            c0711p3.m6401n();
        }
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: l */
    public final void mo4124l(int i) {
        mo4125m(this.f12613m.f13088a.getResources().getString(i));
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: m */
    public final void mo4125m(CharSequence charSequence) {
        this.f12613m.f13093f.setSubtitle(charSequence);
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: n */
    public final void mo4126n(int i) {
        mo4127o(this.f12613m.f13088a.getResources().getString(i));
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: o */
    public final void mo4127o(CharSequence charSequence) {
        this.f12613m.f13093f.setTitle(charSequence);
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: p */
    public final void mo4128p(boolean z) {
        this.f12216b = z;
        this.f12613m.f13093f.setTitleOptional(z);
    }
}
