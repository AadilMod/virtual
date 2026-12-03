package p000;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t13 extends cy0 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ int f12199A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ v13 f12200B;

    public /* synthetic */ t13(v13 v13Var, int i) {
        this.f12199A = i;
        this.f12200B = v13Var;
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: a */
    public final void mo2874a() {
        View view;
        int i = this.f12199A;
        v13 v13Var = this.f12200B;
        switch (i) {
            case 0:
                if (v13Var.f13102o && (view = v13Var.f13094g) != null) {
                    view.setTranslationY(0.0f);
                    v13Var.f13091d.setTranslationY(0.0f);
                }
                v13Var.f13091d.setVisibility(8);
                v13Var.f13091d.setTransitioning(false);
                v13Var.f13106s = null;
                C0097c8 c0097c8 = v13Var.f13098k;
                if (c0097c8 != null) {
                    c0097c8.m1339p(v13Var.f13097j);
                    v13Var.f13097j = null;
                    v13Var.f13098k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = v13Var.f13090c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = fz2.f4305a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                v13Var.f13106s = null;
                v13Var.f13091d.requestLayout();
                break;
        }
    }
}
