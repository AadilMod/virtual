package p000;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.helper.AppExitService;
import com.aadil.virtual.helper.VaGoogle$startAddAccountImpl$response$1;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: t9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0867t9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f12305b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12306c;

    public /* synthetic */ RunnableC0867t9(int i, Object obj, int i2) {
        this.f12304a = i2;
        this.f12306c = obj;
        this.f12305b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12304a;
        int i2 = this.f12305b;
        Object obj = this.f12306c;
        switch (i) {
            case 0:
                Context context = (Context) obj;
                int i3 = AppExitService.f1810a;
                b62 b62Var = AbstractC0910uf.f12763a;
                context.getClass();
                AbstractC0910uf.m7688c(context, i2, false);
                break;
            case 1:
                ur2 ur2Var = ((C0650no) obj).f8599e0;
                if (ur2Var != null) {
                    ((RecyclerView) ur2Var.f12964m).m519Y(i2);
                }
                break;
            case 2:
                C1019xd c1019xd = (C1019xd) obj;
                ob2 ob2Var = (ob2) c1019xd.f14349b;
                SparseArray sparseArray = (SparseArray) c1019xd.f14358k;
                ip2 ip2Var = (ip2) sparseArray.get(i2);
                iw2.m4271v(ip2Var != null, "Tried to release nonexistent target: %s", Integer.valueOf(i2));
                Iterator it = ((ev1) c1019xd.f14356i).m2826J(i2).iterator();
                while (true) {
                    C0078bp c0078bp = (C0078bp) it;
                    if (!((Iterator) c0078bp.f1368b).hasNext()) {
                        jb2 jb2VarM5839f = ob2Var.m5839f();
                        jb2VarM5839f.f6110a.f8926c.m7680e(ip2Var.m4191b(jb2VarM5839f.m4442a()));
                        sparseArray.remove(i2);
                        ((HashMap) c1019xd.f14348a).remove(ip2Var.f5713a);
                    } else {
                        ob2Var.m5839f().m4443b((jb0) c0078bp.next());
                    }
                    break;
                }
                break;
            case 3:
                ((ye3) obj).mo6918s(i2);
                break;
            case 4:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                WeakReference weakReference = sideSheetBehavior.f2147p;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    sideSheetBehavior.m1610y(view, i2, false);
                }
                break;
            default:
                VaGoogle$startAddAccountImpl$response$1.onResult$lambda$0((Intent) obj, i2);
                break;
        }
    }
}
