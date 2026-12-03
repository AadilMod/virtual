package p000;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final class rr2 implements o40 {

    /* JADX INFO: renamed from: a */
    public Toolbar f11647a;

    /* JADX INFO: renamed from: b */
    public int f11648b;

    /* JADX INFO: renamed from: c */
    public View f11649c;

    /* JADX INFO: renamed from: d */
    public Drawable f11650d;

    /* JADX INFO: renamed from: e */
    public Drawable f11651e;

    /* JADX INFO: renamed from: f */
    public Drawable f11652f;

    /* JADX INFO: renamed from: g */
    public boolean f11653g;

    /* JADX INFO: renamed from: h */
    public CharSequence f11654h;

    /* JADX INFO: renamed from: i */
    public CharSequence f11655i;

    /* JADX INFO: renamed from: j */
    public CharSequence f11656j;

    /* JADX INFO: renamed from: k */
    public Window.Callback f11657k;

    /* JADX INFO: renamed from: l */
    public boolean f11658l;

    /* JADX INFO: renamed from: m */
    public C0711p3 f11659m;

    /* JADX INFO: renamed from: n */
    public int f11660n;

    /* JADX INFO: renamed from: o */
    public Drawable f11661o;

    /* JADX INFO: renamed from: a */
    public final void m7082a(int i) {
        View view;
        Toolbar toolbar = this.f11647a;
        int i2 = this.f11648b ^ i;
        this.f11648b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m7083b();
                }
                if ((this.f11648b & 4) != 0) {
                    Drawable drawable = this.f11652f;
                    if (drawable == null) {
                        drawable = this.f11661o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                m7084c();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    toolbar.setTitle(this.f11654h);
                    toolbar.setSubtitle(this.f11655i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f11649c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7083b() {
        if ((this.f11648b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f11656j);
            Toolbar toolbar = this.f11647a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f11660n);
            } else {
                toolbar.setNavigationContentDescription(this.f11656j);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7084c() {
        Drawable drawable;
        int i = this.f11648b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f11651e) == null) {
            drawable = this.f11650d;
        }
        this.f11647a.setLogo(drawable);
    }
}
