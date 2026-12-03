package p000;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class cq1 extends FrameLayout implements iq1 {

    /* JADX INFO: renamed from: a */
    public boolean f2538a;

    /* JADX INFO: renamed from: b */
    public boolean f2539b;

    /* JADX INFO: renamed from: c */
    public boolean f2540c;

    @Override // p000.tl1
    /* JADX INFO: renamed from: a */
    public final void mo304a(hl1 hl1Var) {
        m1797b();
    }

    /* JADX INFO: renamed from: b */
    public final void m1797b() {
        setVisibility((!this.f2540c || (!this.f2538a && this.f2539b)) ? 8 : 0);
    }

    @Override // p000.tl1
    public hl1 getItemData() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setDividersEnabled(boolean z) {
        this.f2540c = z;
        m1797b();
    }

    @Override // p000.iq1
    public void setExpanded(boolean z) {
        this.f2538a = z;
        m1797b();
    }

    @Override // p000.iq1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.f2539b = z;
        m1797b();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setIcon(Drawable drawable) {
    }

    public void setTitle(CharSequence charSequence) {
    }
}
