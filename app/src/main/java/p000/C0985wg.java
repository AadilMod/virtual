package p000;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: renamed from: wg */
/* JADX INFO: loaded from: classes.dex */
public final class C0985wg {

    /* JADX INFO: renamed from: a */
    public C0863t5 f13868a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f13869b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f13870c;

    public /* synthetic */ C0985wg(View view, int i) {
        this.f13869b = i;
        this.f13870c = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m8258a(Drawable drawable) {
        int i = this.f13869b;
        View view = this.f13870c;
        switch (i) {
            case 0:
                AbstractC1022xg abstractC1022xg = (AbstractC1022xg) view;
                abstractC1022xg.setIndeterminate(false);
                abstractC1022xg.mo1606c(abstractC1022xg.f14380b);
                break;
            case 1:
                AbstractC1022xg abstractC1022xg2 = (AbstractC1022xg) view;
                if (!abstractC1022xg2.f14385m) {
                    abstractC1022xg2.setVisibility(abstractC1022xg2.f14386n);
                }
                break;
            default:
                ColorStateList colorStateList = ((oj1) view).f9097u;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8259b(Drawable drawable) {
        switch (this.f13869b) {
            case 2:
                oj1 oj1Var = (oj1) this.f13870c;
                ColorStateList colorStateList = oj1Var.f9097u;
                if (colorStateList != null) {
                    drawable.setTint(colorStateList.getColorForState(oj1Var.f9101y, colorStateList.getDefaultColor()));
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8260c(Drawable drawable) {
    }
}
