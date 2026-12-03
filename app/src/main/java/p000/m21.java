package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class m21 extends r43 {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f7594g;

    @Override // p000.r43
    /* JADX INFO: renamed from: j */
    public final int mo5209j(View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        int measuredHeight;
        int i;
        switch (this.f7594g) {
            case 0:
                measuredHeight = view.getMeasuredHeight();
                i = marginLayoutParams.bottomMargin;
                break;
            case 1:
                measuredHeight = view.getMeasuredWidth();
                i = marginLayoutParams.leftMargin;
                break;
            default:
                measuredHeight = view.getMeasuredWidth();
                i = marginLayoutParams.rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // p000.r43
    /* JADX INFO: renamed from: k */
    public final int mo5210k() {
        switch (this.f7594g) {
            case 0:
                return 1;
            case 1:
                return 2;
            default:
                return 0;
        }
    }

    @Override // p000.r43
    /* JADX INFO: renamed from: l */
    public final ViewPropertyAnimator mo5211l(View view, int i) {
        switch (this.f7594g) {
            case 0:
                return view.animate().translationY(i);
            case 1:
                return view.animate().translationX(-i);
            default:
                return view.animate().translationX(i);
        }
    }
}
