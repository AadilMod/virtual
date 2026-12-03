package p000;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: renamed from: eh */
/* JADX INFO: loaded from: classes.dex */
public final class C0312eh extends C1044y1 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f3492d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f3493e;

    public /* synthetic */ C0312eh(Object obj, int i) {
        this.f3492d = i;
        this.f3493e = obj;
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: c */
    public void mo2701c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f3492d) {
            case 2:
                super.mo2701c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f3493e).f2128d);
                break;
            default:
                super.mo2701c(view, accessibilityEvent);
                break;
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: d */
    public final void mo1798d(View view, C0517k2 c0517k2) {
        int i = this.f3492d;
        Object obj = this.f3493e;
        View.AccessibilityDelegate accessibilityDelegate = this.f14657a;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = c0517k2.f6481a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(1048576);
                accessibilityNodeInfo.setDismissable(true);
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = c0517k2.f6481a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                if (!((DialogC0608mj) obj).f7834q) {
                    accessibilityNodeInfo2.setDismissable(false);
                } else {
                    accessibilityNodeInfo2.addAction(1048576);
                    accessibilityNodeInfo2.setDismissable(true);
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo3 = c0517k2.f6481a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo3.setCheckable(checkableImageButton.f2129e);
                accessibilityNodeInfo3.setChecked(checkableImageButton.f2128d);
                break;
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: g */
    public boolean mo2702g(View view, int i, Bundle bundle) {
        int i2 = this.f3492d;
        Object obj = this.f3493e;
        switch (i2) {
            case 0:
                if (i != 1048576) {
                    return super.mo2702g(view, i, bundle);
                }
                ((ci2) ((AbstractC0459ih) obj)).m4099a(3);
                return true;
            case 1:
                if (i == 1048576) {
                    DialogC0608mj dialogC0608mj = (DialogC0608mj) obj;
                    if (dialogC0608mj.f7834q) {
                        dialogC0608mj.cancel();
                        return true;
                    }
                }
                return super.mo2702g(view, i, bundle);
            default:
                return super.mo2702g(view, i, bundle);
        }
    }
}
