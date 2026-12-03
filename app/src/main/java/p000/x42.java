package p000;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class x42 {

    /* JADX INFO: renamed from: a */
    public b02 f14235a;

    /* JADX INFO: renamed from: b */
    public ArrayList f14236b;

    /* JADX INFO: renamed from: c */
    public long f14237c;

    /* JADX INFO: renamed from: d */
    public long f14238d;

    /* JADX INFO: renamed from: e */
    public long f14239e;

    /* JADX INFO: renamed from: f */
    public long f14240f;

    /* JADX INFO: renamed from: b */
    public static void m8474b(q52 q52Var) {
        RecyclerView recyclerView;
        int i = q52Var.f10710i;
        if (q52Var.m6644f() || (i & 4) != 0 || (recyclerView = q52Var.f10718q) == null) {
            return;
        }
        recyclerView.m500E(q52Var);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo4371a(q52 q52Var, q52 q52Var2, C0361ft c0361ft, C0361ft c0361ft2);

    /* JADX INFO: renamed from: c */
    public final void m8475c(q52 q52Var) {
        b02 b02Var = this.f14235a;
        if (b02Var != null) {
            RecyclerView recyclerView = (RecyclerView) b02Var.f1076a;
            boolean z = true;
            q52Var.m6652n(true);
            View view = q52Var.f10702a;
            if (q52Var.f10708g != null && q52Var.f10709h == null) {
                q52Var.f10708g = null;
            }
            q52Var.f10709h = null;
            if ((q52Var.f10710i & 16) != 0) {
                return;
            }
            h52 h52Var = recyclerView.f757b;
            recyclerView.m521a0();
            o51 o51Var = recyclerView.f763e;
            C0444i1 c0444i1 = (C0444i1) o51Var.f8860c;
            w73 w73Var = (w73) o51Var.f8859b;
            int iIndexOfChild = ((RecyclerView) w73Var.f13766a).indexOfChild(view);
            if (iIndexOfChild == -1) {
                o51Var.m5784Q(view);
            } else if (c0444i1.m3937d(iIndexOfChild)) {
                c0444i1.m3939f(iIndexOfChild);
                o51Var.m5784Q(view);
                w73Var.m8167w(iIndexOfChild);
            } else {
                z = false;
            }
            if (z) {
                q52 q52VarM491G = RecyclerView.m491G(view);
                h52Var.m3624k(q52VarM491G);
                h52Var.m3621h(q52VarM491G);
            }
            recyclerView.m522b0(!z);
            if (z || !q52Var.m6648j()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo4372d(q52 q52Var);

    /* JADX INFO: renamed from: e */
    public abstract void mo4373e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo4374f();
}
