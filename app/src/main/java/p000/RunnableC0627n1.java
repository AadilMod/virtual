package p000;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: n1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0627n1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8122a;

    /* JADX INFO: renamed from: b */
    public final int f8123b;

    /* JADX INFO: renamed from: c */
    public final Object f8124c;

    public RunnableC0627n1(List list, int i, Throwable th) {
        this.f8122a = 3;
        by0.m1241f(list, "initCallbacks cannot be null");
        this.f8124c = new ArrayList(list);
        this.f8123b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8122a;
        boolean z = true;
        int i2 = 0;
        int i3 = this.f8123b;
        Object obj = this.f8124c;
        switch (i) {
            case 0:
                qt1 qt1Var = (qt1) obj;
                try {
                    pw1.m6598c();
                    try {
                        g41 g41Var = pw1.f10539a;
                        g41Var.getClass();
                        cm1 cm1Var = qt1Var.f11142a;
                        cm1Var.getClass();
                        if (i3 <= 0) {
                            z = false;
                        }
                        wx0.m8383g("numMessages must be > 0", z);
                        if (!cm1Var.isClosed()) {
                            cm1Var.f1750s += (long) i3;
                            cm1Var.m1447f();
                            break;
                        }
                        g41Var.getClass();
                        return;
                    } catch (Throwable th) {
                        try {
                            pw1.f10539a.getClass();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    qt1Var.m6847f(th3);
                    return;
                }
            case 1:
                ye3 ye3Var = (ye3) ((s82) obj).f11874a;
                if (ye3Var != null) {
                    ye3Var.mo6918s(i3);
                    return;
                }
                return;
            case 2:
                ((mh1) obj).f7800h.mo4980c(i3);
                return;
            case 3:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                if (i3 != 1) {
                    while (i2 < size) {
                        ((he0) arrayList.get(i2)).mo3688a();
                        i2++;
                    }
                    return;
                } else {
                    while (i2 < size) {
                        ((he0) arrayList.get(i2)).mo3689b();
                        i2++;
                    }
                    return;
                }
            case 4:
                ((fq1) obj).m3131k(i3);
                return;
            case 5:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.f731C) {
                    return;
                }
                b52 b52Var = recyclerView.f785s;
                if (b52Var == null) {
                    Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return;
                } else {
                    b52Var.mo449A0(recyclerView, i3);
                    return;
                }
            default:
                ((v53) obj).m7907b(i3);
                return;
        }
    }

    public RunnableC0627n1(int i, c03 c03Var) {
        this.f8122a = 5;
        this.f8123b = i;
        this.f8124c = c03Var;
    }

    public /* synthetic */ RunnableC0627n1(int i, Object obj, int i2) {
        this.f8122a = i2;
        this.f8124c = obj;
        this.f8123b = i;
    }
}
