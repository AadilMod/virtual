package p000;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: m8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0597m8 implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0451i8 f7654a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0634n8 f7655b;

    public C0597m8(C0634n8 c0634n8, ViewTreeObserverOnGlobalLayoutListenerC0451i8 viewTreeObserverOnGlobalLayoutListenerC0451i8) {
        this.f7655b = c0634n8;
        this.f7654a = viewTreeObserverOnGlobalLayoutListenerC0451i8;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f7655b.f8282M.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f7654a);
        }
    }
}
