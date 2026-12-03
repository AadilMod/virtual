package p000;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* JADX INFO: renamed from: i8 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0451i8 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5414a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5415b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0451i8(Object obj, int i) {
        this.f5414a = i;
        this.f5415b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.f5414a;
        Object obj = this.f5415b;
        switch (i) {
            case 0:
                C0754q8 c0754q8 = (C0754q8) obj;
                if (!c0754q8.getInternalPopup().mo4399a()) {
                    c0754q8.f10803f.mo4407m(c0754q8.getTextDirection(), c0754q8.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = c0754q8.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                C0634n8 c0634n8 = (C0634n8) obj;
                C0754q8 c0754q9 = c0634n8.f8282M;
                if (c0754q9.isAttachedToWindow() && c0754q9.getGlobalVisibleRect(c0634n8.f8280K)) {
                    c0634n8.m5570s();
                    c0634n8.mo5360c();
                } else {
                    c0634n8.dismiss();
                }
                break;
            case 2:
                ((C0611mm) obj).f7910i.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                break;
            case 3:
                ViewOnKeyListenerC0954vm viewOnKeyListenerC0954vm = (ViewOnKeyListenerC0954vm) obj;
                ArrayList arrayList = viewOnKeyListenerC0954vm.f13431n;
                if (viewOnKeyListenerC0954vm.mo5359a() && arrayList.size() > 0) {
                    int i2 = 0;
                    if (!((C0917um) arrayList.get(0)).f12872a.f14891E) {
                        View view = viewOnKeyListenerC0954vm.f13438u;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i2 < size) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                ((C0917um) obj2).f12872a.mo5360c();
                            }
                        } else {
                            viewOnKeyListenerC0954vm.dismiss();
                        }
                    }
                    break;
                }
                break;
            case 4:
                ((zn1) obj).f15661i.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                break;
            default:
                mj2 mj2Var = (mj2) obj;
                ql1 ql1Var = mj2Var.f7870n;
                if (mj2Var.mo5359a() && !ql1Var.f14891E) {
                    View view2 = mj2Var.f7875s;
                    if (view2 != null && view2.isShown()) {
                        ql1Var.mo5360c();
                    } else {
                        mj2Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
