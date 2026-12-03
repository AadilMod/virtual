package p000;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ij2 extends AbstractC0861t3 implements cl1 {

    /* JADX INFO: renamed from: c */
    public Context f5622c;

    /* JADX INFO: renamed from: d */
    public ActionBarContextView f5623d;

    /* JADX INFO: renamed from: e */
    public C0097c8 f5624e;

    /* JADX INFO: renamed from: f */
    public WeakReference f5625f;

    /* JADX INFO: renamed from: m */
    public boolean f5626m;

    /* JADX INFO: renamed from: n */
    public el1 f5627n;

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: a */
    public final void mo4115a() {
        if (this.f5626m) {
            return;
        }
        this.f5626m = true;
        this.f5624e.m1339p(this);
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: b */
    public final View mo4116b() {
        WeakReference weakReference = this.f5625f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: c */
    public final el1 mo4117c() {
        return this.f5627n;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: d */
    public final MenuInflater mo4118d() {
        return new an2(this.f5623d.getContext());
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: e */
    public final CharSequence mo4119e() {
        return this.f5623d.getSubtitle();
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: f */
    public final CharSequence mo4120f() {
        return this.f5623d.getTitle();
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: g */
    public final void mo4121g() {
        this.f5624e.m1340q(this, this.f5627n);
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: h */
    public final boolean mo1444h(el1 el1Var, MenuItem menuItem) {
        return ((if2) this.f5624e.f1599b).m4050Z(this, menuItem);
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: i */
    public final boolean mo4122i() {
        return this.f5623d.f485y;
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: j */
    public final void mo4123j(View view) {
        this.f5623d.setCustomView(view);
        this.f5625f = view != null ? new WeakReference(view) : null;
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: k */
    public final void mo1445k(el1 el1Var) {
        mo4121g();
        C0711p3 c0711p3 = this.f5623d.f470d;
        if (c0711p3 != null) {
            c0711p3.m6401n();
        }
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: l */
    public final void mo4124l(int i) {
        mo4125m(this.f5622c.getString(i));
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: m */
    public final void mo4125m(CharSequence charSequence) {
        this.f5623d.setSubtitle(charSequence);
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: n */
    public final void mo4126n(int i) {
        mo4127o(this.f5622c.getString(i));
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: o */
    public final void mo4127o(CharSequence charSequence) {
        this.f5623d.setTitle(charSequence);
    }

    @Override // p000.AbstractC0861t3
    /* JADX INFO: renamed from: p */
    public final void mo4128p(boolean z) {
        this.f12216b = z;
        this.f5623d.setTitleOptional(z);
    }
}
