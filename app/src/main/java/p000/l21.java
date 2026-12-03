package p000;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l21 implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7033a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f7034b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC0741px f7035c;

    public /* synthetic */ l21(AbstractC0741px abstractC0741px, View view, int i) {
        this.f7033a = i;
        this.f7035c = abstractC0741px;
        this.f7034b = view;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        int i = this.f7033a;
        View view = this.f7034b;
        AbstractC0741px abstractC0741px = this.f7035c;
        switch (i) {
            case 0:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) abstractC0741px;
                if (z && hideBottomViewOnScrollBehavior.f1975j == 1) {
                    hideBottomViewOnScrollBehavior.m1535v(view);
                    break;
                }
                break;
            default:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) abstractC0741px;
                if (z && hideViewOnScrollBehavior.f1988j == 1) {
                    hideViewOnScrollBehavior.m1538w(view);
                    break;
                }
                break;
        }
    }
}
