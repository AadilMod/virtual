package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: k7 */
/* JADX INFO: loaded from: classes.dex */
public final class C0522k7 extends cy0 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ int f6643A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ Object f6644B;

    public /* synthetic */ C0522k7(Object obj, int i) {
        this.f6643A = i;
        this.f6644B = obj;
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: a */
    public final void mo2874a() {
        int i = this.f6643A;
        Object obj = this.f6644B;
        switch (i) {
            case 0:
                LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = ((RunnableC0485j7) obj).f6041b;
                layoutInflaterFactory2C0752q7.f10740A.setAlpha(1.0f);
                layoutInflaterFactory2C0752q7.f10743D.m2491d(null);
                layoutInflaterFactory2C0752q7.f10743D = null;
                break;
            case 1:
                LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q8 = (LayoutInflaterFactory2C0752q7) obj;
                layoutInflaterFactory2C0752q8.f10740A.setAlpha(1.0f);
                layoutInflaterFactory2C0752q8.f10743D.m2491d(null);
                layoutInflaterFactory2C0752q8.f10743D = null;
                break;
            default:
                LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q9 = (LayoutInflaterFactory2C0752q7) ((C0097c8) obj).f1600c;
                layoutInflaterFactory2C0752q9.f10740A.setVisibility(8);
                PopupWindow popupWindow = layoutInflaterFactory2C0752q9.f10741B;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C0752q9.f10740A.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0752q9.f10740A.getParent();
                    WeakHashMap weakHashMap = fz2.f4305a;
                    view.requestApplyInsets();
                }
                layoutInflaterFactory2C0752q9.f10740A.m317e();
                layoutInflaterFactory2C0752q9.f10743D.m2491d(null);
                layoutInflaterFactory2C0752q9.f10743D = null;
                ViewGroup viewGroup = layoutInflaterFactory2C0752q9.f10746G;
                WeakHashMap weakHashMap2 = fz2.f4305a;
                viewGroup.requestApplyInsets();
                break;
        }
    }

    @Override // p000.cy0, p000.f03
    /* JADX INFO: renamed from: c */
    public void mo2097c() {
        int i = this.f6643A;
        Object obj = this.f6644B;
        switch (i) {
            case 0:
                ((RunnableC0485j7) obj).f6041b.f10740A.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) obj;
                layoutInflaterFactory2C0752q7.f10740A.setVisibility(0);
                if (layoutInflaterFactory2C0752q7.f10740A.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0752q7.f10740A.getParent();
                    WeakHashMap weakHashMap = fz2.f4305a;
                    view.requestApplyInsets();
                }
                break;
        }
    }
}
