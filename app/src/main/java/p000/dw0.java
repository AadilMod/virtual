package p000;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class dw0 implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal f3206e = new ThreadLocal();

    /* JADX INFO: renamed from: f */
    public static final kj2 f3207f = new kj2(12);

    /* JADX INFO: renamed from: a */
    public ArrayList f3208a;

    /* JADX INFO: renamed from: b */
    public long f3209b;

    /* JADX INFO: renamed from: c */
    public long f3210c;

    /* JADX INFO: renamed from: d */
    public ArrayList f3211d;

    /* JADX INFO: renamed from: c */
    public static q52 m2405c(RecyclerView recyclerView, int i, long j) {
        int iM5774E = recyclerView.f763e.m5774E();
        for (int i2 = 0; i2 < iM5774E; i2++) {
            q52 q52VarM491G = RecyclerView.m491G(recyclerView.f763e.m5773D(i2));
            if (q52VarM491G.f10704c == i && !q52VarM491G.m6644f()) {
                return null;
            }
        }
        h52 h52Var = recyclerView.f757b;
        try {
            recyclerView.m508N();
            q52 q52VarM3623j = h52Var.m3623j(i, j);
            if (q52VarM3623j != null) {
                if (!q52VarM3623j.m6643e() || q52VarM3623j.m6644f()) {
                    h52Var.m3614a(q52VarM3623j, false);
                } else {
                    h52Var.m3620g(q52VarM3623j.f10702a);
                }
            }
            return q52VarM3623j;
        } finally {
            recyclerView.m509O(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2406a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.f795x && this.f3209b == 0) {
            this.f3209b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0250cs c0250cs = recyclerView.f772l0;
        c0250cs.f2549b = i;
        c0250cs.f2550c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX INFO: renamed from: b */
    public final void m2407b(long j) {
        cw0 cw0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        cw0 cw0Var2;
        ArrayList arrayList = this.f3211d;
        ArrayList arrayList2 = this.f3208a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            C0250cs c0250cs = recyclerView3.f772l0;
            if (windowVisibility == 0) {
                c0250cs.m1836d(recyclerView3, false);
                i += c0250cs.f2551d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                C0250cs c0250cs2 = recyclerView4.f772l0;
                int iAbs = Math.abs(c0250cs2.f2550c) + Math.abs(c0250cs2.f2549b);
                for (int i5 = 0; i5 < c0250cs2.f2551d * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        cw0Var2 = new cw0();
                        arrayList.add(cw0Var2);
                    } else {
                        cw0Var2 = (cw0) arrayList.get(i3);
                    }
                    int[] iArr = (int[]) c0250cs2.f2552e;
                    int i6 = iArr[i5 + 1];
                    cw0Var2.f2731a = i6 <= iAbs;
                    cw0Var2.f2732b = iAbs;
                    cw0Var2.f2733c = i6;
                    cw0Var2.f2734d = recyclerView4;
                    cw0Var2.f2735e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f3207f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (cw0Var = (cw0) arrayList.get(i7)).f2734d) != null; i7++) {
            q52 q52VarM2405c = m2405c(recyclerView, cw0Var.f2735e, cw0Var.f2731a ? Long.MAX_VALUE : j);
            if (q52VarM2405c != null && q52VarM2405c.f10703b != null && q52VarM2405c.m6643e() && !q52VarM2405c.m6644f() && (recyclerView2 = (RecyclerView) q52VarM2405c.f10703b.get()) != null) {
                if (recyclerView2.f740I && recyclerView2.f763e.m5774E() != 0) {
                    h52 h52Var = recyclerView2.f757b;
                    x42 x42Var = recyclerView2.f749R;
                    if (x42Var != null) {
                        x42Var.mo4373e();
                    }
                    b52 b52Var = recyclerView2.f785s;
                    if (b52Var != null) {
                        b52Var.m950j0(h52Var);
                        recyclerView2.f785s.m951k0(h52Var);
                    }
                    h52Var.f4841a.clear();
                    h52Var.m3618e();
                }
                C0250cs c0250cs3 = recyclerView2.f772l0;
                c0250cs3.m1836d(recyclerView2, true);
                if (c0250cs3.f2551d != 0) {
                    try {
                        int i8 = ds2.f3165a;
                        Trace.beginSection("RV Nested Prefetch");
                        n52 n52Var = recyclerView2.f774m0;
                        s42 s42Var = recyclerView2.f783r;
                        n52Var.f8223d = 1;
                        n52Var.f8224e = s42Var.mo3434a();
                        n52Var.f8226g = false;
                        n52Var.f8227h = false;
                        n52Var.f8228i = false;
                        for (int i9 = 0; i9 < c0250cs3.f2551d * 2; i9 += 2) {
                            m2405c(recyclerView2, ((int[]) c0250cs3.f2552e)[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = ds2.f3165a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            cw0Var.f2731a = false;
            cw0Var.f2732b = 0;
            cw0Var.f2733c = 0;
            cw0Var.f2734d = null;
            cw0Var.f2735e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f3208a;
        try {
            int i = ds2.f3165a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m2407b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f3210c);
                }
            }
            this.f3209b = 0L;
        } finally {
            this.f3209b = 0L;
            int i3 = ds2.f3165a;
            Trace.endSection();
        }
    }
}
