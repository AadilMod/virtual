package p000;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class wm2 extends ActionMode {

    /* JADX INFO: renamed from: a */
    public final Context f13973a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0861t3 f13974b;

    public wm2(Context context, AbstractC0861t3 abstractC0861t3) {
        this.f13973a = context;
        this.f13974b = abstractC0861t3;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f13974b.mo4115a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f13974b.mo4116b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new vl1(this.f13973a, this.f13974b.mo4117c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f13974b.mo4118d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f13974b.mo4119e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f13974b.f12215a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f13974b.mo4120f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f13974b.f12216b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f13974b.mo4121g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f13974b.mo4122i();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f13974b.mo4123j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f13974b.mo4125m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f13974b.f12215a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f13974b.mo4127o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.f13974b.mo4128p(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.f13974b.mo4124l(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.f13974b.mo4126n(i);
    }
}
