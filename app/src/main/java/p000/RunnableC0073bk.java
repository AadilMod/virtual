package p000;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: bk */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0073bk implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1319a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1320b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1321c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1322d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1323e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f1324f;

    public /* synthetic */ RunnableC0073bk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f1319a = i;
        this.f1320b = obj;
        this.f1321c = obj2;
        this.f1322d = obj3;
        this.f1323e = obj4;
        this.f1324f = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1319a;
        Object obj = this.f1324f;
        Object obj2 = this.f1323e;
        Object obj3 = this.f1322d;
        Object obj4 = this.f1321c;
        Object obj5 = this.f1320b;
        switch (i) {
            case 0:
                String str = (String) obj5;
                String str2 = (String) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                if2 if2Var = (if2) ((o51) obj).f8861d;
                if (str != null) {
                    ((TextView) if2Var.f5506b).setText(str);
                }
                if (str2 != null) {
                    ((TextView) if2Var.f5509e).setText(str2);
                }
                if (str3 != null) {
                    ((TextView) if2Var.f5508d).setText(str3);
                }
                if (str4 != null) {
                    ((TextView) if2Var.f5507c).setText(str4);
                }
                break;
            case 1:
                w52 w52Var = (w52) obj4;
                List list = (List) obj3;
                o51 o51Var = (o51) obj2;
                o80 o80Var = (o80) obj;
                if (((DialogInterfaceC0787r4) obj5).isShowing()) {
                    w52Var.f13714a = list;
                    ((LinearProgressIndicator) o51Var.f8860c).setVisibility(8);
                    s80.m7222c0(o51Var, w52Var, o80Var);
                    break;
                }
                break;
            case 2:
                zd0 zd0Var = (zd0) obj5;
                mo2 mo2Var = (mo2) obj4;
                mo2 mo2Var2 = (mo2) obj3;
                View view = (View) obj;
                Window window = ((AbstractActivityC1012x6) obj2).getWindow();
                window.getClass();
                vt0 vt0Var = mo2Var.f7957d;
                Resources resources = view.getResources();
                resources.getClass();
                boolean zBooleanValue = ((Boolean) vt0Var.invoke(resources)).booleanValue();
                vt0 vt0Var2 = mo2Var2.f7957d;
                Resources resources2 = view.getResources();
                resources2.getClass();
                zd0Var.mo7235b(mo2Var, mo2Var2, window, view, zBooleanValue, ((Boolean) vt0Var2.invoke(resources2)).booleanValue());
                break;
            default:
                try {
                    ((C0463il) obj5).m4144a((Context) obj3, (vv2) Tasks.await(((TaskCompletionSource) obj4).getTask()), (C0640ne) obj2, (pm0) obj);
                } catch (InterruptedException | ExecutionException e) {
                    qm0.m6797h(e);
                }
                break;
        }
    }
}
