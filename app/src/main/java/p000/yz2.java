package p000;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class yz2 extends LinearLayoutManager {

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ ViewPager2 f15184E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz2(ViewPager2 viewPager2) {
        super(1);
        this.f15184E = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: D0 */
    public final void mo450D0(n52 n52Var, int[] iArr) {
        ViewPager2 viewPager2 = this.f15184E;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.mo450D0(n52Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // p000.b52
    /* JADX INFO: renamed from: V */
    public final void mo946V(h52 h52Var, n52 n52Var, C0517k2 c0517k2) {
        super.mo946V(h52Var, n52Var, c0517k2);
        this.f15184E.f880z.getClass();
    }

    @Override // p000.b52
    /* JADX INFO: renamed from: i0 */
    public final boolean mo949i0(h52 h52Var, n52 n52Var, int i, Bundle bundle) {
        this.f15184E.f880z.getClass();
        return super.mo949i0(h52Var, n52Var, i, bundle);
    }

    @Override // p000.b52
    /* JADX INFO: renamed from: n0 */
    public final boolean mo954n0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
