package p000;

import android.app.Activity;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Typeface;
import android.util.SparseArray;
import android.widget.TextView;
import android.widget.Toast;
import com.aadil.virtual.helper.NativeBridge;
import com.aadil.virtual.helper.RemoteLib;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bo0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1363a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1364b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1365c;

    public /* synthetic */ bo0(int i, Object obj, Object obj2) {
        this.f1363a = i;
        this.f1364b = obj;
        this.f1365c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i = this.f1363a;
        int i2 = 3;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.f1365c;
        Object obj2 = this.f1364b;
        switch (i) {
            case 0:
                C0463il c0463il = (C0463il) obj2;
                vv2 vv2Var = (vv2) obj;
                iw2.m4271v(((pn2) c0463il.f5648f) != null, "SyncEngine not yet initialized", new Object[0]);
                xx0.m8677e(1, "FirestoreClient", "Credential changed. Current user: %s", vv2Var.f13561a);
                pn2 pn2Var = (pn2) c0463il.f5648f;
                boolean zEquals = pn2Var.f10410l.equals(vv2Var);
                pn2Var.f10410l = vv2Var;
                if (!zEquals) {
                    HashMap map = pn2Var.f10408j;
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                        while (it2.hasNext()) {
                            ((TaskCompletionSource) it2.next()).setException(new vm0("'waitForPendingWrites' task is cancelled due to User change.", um0.CANCELLED));
                        }
                    }
                    map.clear();
                    C1019xd c1019xd = pn2Var.f10399a;
                    ob2 ob2Var = (ob2) c1019xd.f14349b;
                    List listM4351i = ((C0482j4) c1019xd.f14351d).m4351i();
                    c1019xd.m8536f(vv2Var);
                    ob2Var.m5842i(new bf1(c1019xd, 0), "Start IndexManager");
                    ob2Var.m5842i(new bf1(c1019xd, 1), "Start MutationQueue");
                    List listM4351i2 = ((C0482j4) c1019xd.f14351d).m4351i();
                    d41 d41VarM2183a = jb0.f6105c;
                    Iterator it3 = Arrays.asList(listM4351i, listM4351i2).iterator();
                    while (it3.hasNext()) {
                        Iterator it4 = ((List) it3.next()).iterator();
                        while (it4.hasNext()) {
                            Iterator it5 = ((op1) it4.next()).f9904d.iterator();
                            while (it5.hasNext()) {
                                d41VarM2183a = d41VarM2183a.m2183a(((np1) it5.next()).f8636a);
                            }
                        }
                    }
                    pn2Var.m6517b(((if2) c1019xd.f14354g).m4035H(d41VarM2183a), null);
                }
                na0 na0Var = pn2Var.f10400b;
                if (na0Var.f8319a) {
                    xx0.m8677e(1, "RemoteStore", "Restarting streams for new credential.", new Object[0]);
                    na0Var.m5593j();
                    return;
                }
                return;
            case 1:
                tt0 tt0Var = (tt0) obj;
                if (((i01) obj2).f5308e0 != null) {
                    tt0Var.invoke();
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                Context context = ((i01) obj2).f5309f0;
                if (context != null) {
                    Toast.makeText(context, str, 1).show();
                    return;
                } else {
                    mb1.m5284A("appCtx");
                    throw null;
                }
            case 3:
                ((C0464im) obj2).m4160D((g11) obj);
                return;
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((o31) obj2).m5766f());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 5:
                int i3 = JobInfoSchedulerService.f1843a;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                return;
            case 6:
                ((TextView) obj2).setText((String) obj);
                return;
            case 7:
                C1019xd c1019xd2 = (C1019xd) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                SparseArray sparseArray = (SparseArray) c1019xd2.f14358k;
                ev1 ev1Var = (ev1) c1019xd2.f14356i;
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    df1 df1Var = (df1) obj3;
                    int i5 = df1Var.f2980a;
                    d41 d41Var = df1Var.f2982c;
                    ev1Var.getClass();
                    Iterator it6 = d41Var.iterator();
                    while (true) {
                        C0078bp c0078bp = (C0078bp) it6;
                        if (((Iterator) c0078bp.f1368b).hasNext()) {
                            mb0 mb0Var = new mb0((jb0) c0078bp.next(), i5);
                            ev1Var.f3682b = ((d41) ev1Var.f3682b).m2183a(mb0Var);
                            ev1Var.f3683c = ((d41) ev1Var.f3683c).m2183a(mb0Var);
                        } else {
                            d41 d41Var2 = df1Var.f2983d;
                            Iterator it7 = d41Var2.iterator();
                            while (true) {
                                C0078bp c0078bp2 = (C0078bp) it7;
                                if (((Iterator) c0078bp2.f1368b).hasNext()) {
                                    ((ob2) c1019xd2.f14349b).m5839f().m4443b((jb0) c0078bp2.next());
                                } else {
                                    Iterator it8 = d41Var2.iterator();
                                    while (true) {
                                        C0078bp c0078bp3 = (C0078bp) it8;
                                        if (((Iterator) c0078bp3.f1368b).hasNext()) {
                                            mb0 mb0Var2 = new mb0((jb0) c0078bp3.next(), i5);
                                            ev1Var.f3682b = ((d41) ev1Var.f3682b).m2185q(mb0Var2);
                                            ev1Var.f3683c = ((d41) ev1Var.f3683c).m2185q(mb0Var2);
                                        } else {
                                            if (df1Var.f2981b) {
                                                arrayList = arrayList2;
                                            } else {
                                                ip2 ip2Var = (ip2) sparseArray.get(i5);
                                                iw2.m4271v(ip2Var != null ? z2 : z, "Can't set limbo-free snapshot version for unknown target: %s", Integer.valueOf(i5));
                                                gi2 gi2Var = ip2Var.f5717e;
                                                arrayList = arrayList2;
                                                ip2 ip2Var2 = new ip2(ip2Var.f5713a, ip2Var.f5714b, ip2Var.f5715c, ip2Var.f5716d, gi2Var, gi2Var, ip2Var.f5719g, ip2Var.f5720h);
                                                sparseArray.put(i5, ip2Var2);
                                                if (C1019xd.m8530g(ip2Var, ip2Var2, null)) {
                                                    ((ub2) c1019xd2.f14357j).m7680e(ip2Var2);
                                                }
                                            }
                                            arrayList2 = arrayList;
                                            z = false;
                                            z2 = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            case 8:
                AbstractC0074bl abstractC0074bl = (AbstractC0074bl) obj;
                C0482j4 c0482j4 = (C0482j4) ((C1019xd) obj2).f14351d;
                c0482j4.getClass();
                abstractC0074bl.getClass();
                c0482j4.f5992f = abstractC0074bl;
                c0482j4.m4342A();
                return;
            case 9:
                Context context2 = (Context) obj2;
                LoginActivity loginActivity = (LoginActivity) obj;
                int i6 = LoginActivity.f1818K;
                RemoteLib remoteLib = RemoteLib.INSTANCE;
                context2.getClass();
                loginActivity.runOnUiThread(new RunnableC0563lb(loginActivity, remoteLib.sync(context2, new xf1(loginActivity, i2)), context2, 17));
                return;
            case 10:
                List list = (List) obj2;
                Context context3 = (Context) obj;
                int i7 = MainActivity.f1823M;
                try {
                    Thread.sleep(150L);
                    break;
                } catch (InterruptedException unused) {
                }
                int i8 = AbstractC0910uf.f12765c.get();
                try {
                    e20.m2528V(AbstractC0617ms.m5433S(AbstractC0617ms.m5434T(dx2.f3229g, "com.google.android.play.games"), list));
                    break;
                } catch (Throwable unused2) {
                }
                try {
                    Thread.sleep(600L);
                    break;
                } catch (InterruptedException unused3) {
                }
                b62 b62Var = AbstractC0910uf.f12763a;
                context3.getClass();
                AbstractC0910uf.m7688c(context3, i8, true);
                return;
            case 11:
                t12.m7406a((Activity) obj2, (u12) obj);
                return;
            case 12:
                na0 na0Var2 = (na0) obj2;
                EnumC0048aw enumC0048aw = (EnumC0048aw) obj;
                ru1 ru1Var = (ru1) na0Var2.f8324f;
                if (enumC0048aw.equals(EnumC0048aw.f1022b) && li2.m5061b(ru1Var.f11678a, 2)) {
                    return;
                }
                if (!(enumC0048aw.equals(EnumC0048aw.f1021a) && li2.m5061b(ru1Var.f11678a, 3)) && na0Var2.f8319a) {
                    xx0.m8677e(1, "RemoteStore", "Restarting streams for network reachability change.", new Object[0]);
                    na0Var2.m5593j();
                    return;
                }
                return;
            case 13:
                ((TaskCompletionSource) obj2).trySetResult((t20) obj);
                return;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                ((ye3) obj2).mo6919t((Typeface) obj);
                return;
            case 15:
                ((b00) obj2).onResult((xw0) obj);
                return;
            default:
                ((Runnable) obj).run();
                ((Semaphore) ((hh1) obj2).f4983c).release();
                return;
        }
    }
}
