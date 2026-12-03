package p000;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ad1 {

    /* JADX INFO: renamed from: a */
    public boolean f183a;

    /* JADX INFO: renamed from: b */
    public int f184b;

    /* JADX INFO: renamed from: c */
    public int f185c;

    /* JADX INFO: renamed from: d */
    public int f186d;

    /* JADX INFO: renamed from: e */
    public int f187e;

    /* JADX INFO: renamed from: f */
    public int f188f;

    /* JADX INFO: renamed from: g */
    public int f189g;

    /* JADX INFO: renamed from: h */
    public int f190h;

    /* JADX INFO: renamed from: i */
    public int f191i;

    /* JADX INFO: renamed from: j */
    public int f192j;

    /* JADX INFO: renamed from: k */
    public List f193k;

    /* JADX INFO: renamed from: l */
    public boolean f194l;

    /* JADX INFO: renamed from: a */
    public final void m146a(View view) {
        int iM6641c;
        int size = this.f193k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((q52) this.f193k.get(i2)).f10702a;
            c52 c52Var = (c52) view3.getLayoutParams();
            if (view3 != view && !c52Var.f1572a.m6646h() && (iM6641c = (c52Var.f1572a.m6641c() - this.f186d) * this.f187e) >= 0 && iM6641c < i) {
                view2 = view3;
                if (iM6641c == 0) {
                    break;
                } else {
                    i = iM6641c;
                }
            }
        }
        if (view2 == null) {
            this.f186d = -1;
        } else {
            this.f186d = ((c52) view2.getLayoutParams()).f1572a.m6641c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final View m147b(h52 h52Var) {
        List list = this.f193k;
        if (list == null) {
            View viewM3617d = h52Var.m3617d(this.f186d);
            this.f186d += this.f187e;
            return viewM3617d;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((q52) this.f193k.get(i)).f10702a;
            c52 c52Var = (c52) view.getLayoutParams();
            if (!c52Var.f1572a.m6646h() && this.f186d == c52Var.f1572a.m6641c()) {
                m146a(view);
                return view;
            }
        }
        return null;
    }
}
