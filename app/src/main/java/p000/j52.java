package p000;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j52 extends u42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f6023a;

    public j52(RecyclerView recyclerView) {
        this.f6023a = recyclerView;
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: a */
    public final void mo4380a() {
        RecyclerView recyclerView = this.f6023a;
        recyclerView.m526g(null);
        recyclerView.f774m0.f8225f = true;
        recyclerView.m513S(true);
        if (recyclerView.f761d.m4354l()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: b */
    public final void mo4381b(int i, Object obj, int i2) {
        RecyclerView recyclerView = this.f6023a;
        recyclerView.m526g(null);
        C0482j4 c0482j4 = recyclerView.f761d;
        ArrayList arrayList = (ArrayList) c0482j4.f5989c;
        if (i2 < 1) {
            return;
        }
        arrayList.add(c0482j4.m4356n(obj, 4, i, i2));
        c0482j4.f5987a |= 4;
        if (arrayList.size() == 1) {
            m4385f();
        }
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: c */
    public final void mo4382c(int i, int i2) {
        RecyclerView recyclerView = this.f6023a;
        recyclerView.m526g(null);
        C0482j4 c0482j4 = recyclerView.f761d;
        ArrayList arrayList = (ArrayList) c0482j4.f5989c;
        if (i2 < 1) {
            return;
        }
        arrayList.add(c0482j4.m4356n(null, 1, i, i2));
        c0482j4.f5987a |= 1;
        if (arrayList.size() == 1) {
            m4385f();
        }
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: d */
    public final void mo4383d(int i, int i2) {
        RecyclerView recyclerView = this.f6023a;
        recyclerView.m526g(null);
        C0482j4 c0482j4 = recyclerView.f761d;
        ArrayList arrayList = (ArrayList) c0482j4.f5989c;
        if (i == i2) {
            return;
        }
        arrayList.add(c0482j4.m4356n(null, 8, i, i2));
        c0482j4.f5987a |= 8;
        if (arrayList.size() == 1) {
            m4385f();
        }
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: e */
    public final void mo4384e(int i, int i2) {
        RecyclerView recyclerView = this.f6023a;
        recyclerView.m526g(null);
        C0482j4 c0482j4 = recyclerView.f761d;
        ArrayList arrayList = (ArrayList) c0482j4.f5989c;
        if (i2 < 1) {
            return;
        }
        arrayList.add(c0482j4.m4356n(null, 2, i, i2));
        c0482j4.f5987a |= 2;
        if (arrayList.size() == 1) {
            m4385f();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4385f() {
        int[] iArr = RecyclerView.f724F0;
        RecyclerView recyclerView = this.f6023a;
        if (!recyclerView.f797y || !recyclerView.f795x) {
            recyclerView.f737F = true;
            recyclerView.requestLayout();
        } else {
            q42 q42Var = recyclerView.f775n;
            WeakHashMap weakHashMap = fz2.f4305a;
            recyclerView.postOnAnimation(q42Var);
        }
    }
}
