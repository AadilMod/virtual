package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import android.view.View;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.database.DatabaseRegistrar;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: v1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0933v1 implements InterfaceC0813ru, eu1, InterfaceC1112zw, InterfaceC1008x2, Continuation, sb1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13079a;

    public /* synthetic */ C0933v1(int i) {
        this.f13079a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m7855b(int i, int i2, String str) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m7856c(hs0 hs0Var, String str) {
        throw new IllegalStateException(str + ((Object) hs0Var.toString()) + ((Object) " is already attached to a FragmentManager."));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7857d(Object obj) {
        throw new AssertionError(obj);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m7858e(Object obj, Object obj2, String str) {
        throw new v30(str + obj + obj2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m7859f(Object obj, String str) {
        throw new v30(str + obj);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m7860g(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m7861h(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m7862i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m7863j(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m7864k(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m7865l(String str) {
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m7866m(String str, Object obj, Object obj2, Object obj3) {
        throw new RuntimeException(str + obj + obj2 + obj3);
    }

    @Override // p000.sb1
    /* JADX INFO: renamed from: a */
    public String mo6800a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        switch (this.f13079a) {
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                Log.e("FIAM.Headless", "Impression store write failure");
                break;
            default:
                Log.e("FIAM.Headless", "Rate limiter client write failure");
                break;
        }
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        switch (this.f13079a) {
            case 0:
                return AbtRegistrar.lambda$getComponents$0(c0865t7);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return DatabaseRegistrar.lambda$getComponents$0(c0865t7);
            case 15:
                Set setMo5689c = c0865t7.mo5689c(d22.m2178a(C0603me.class));
                my0 my0Var = my0.f8101c;
                if (my0Var == null) {
                    synchronized (my0.class) {
                        try {
                            my0Var = my0.f8101c;
                            if (my0Var == null) {
                                my0Var = new my0(0);
                                my0.f8101c = my0Var;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return new b60(setMo5689c, my0Var);
            case 23:
                return (ScheduledExecutorService) ExecutorsRegistrar.f2418a.get();
            case 24:
                return (ScheduledExecutorService) ExecutorsRegistrar.f2420c.get();
            case 25:
                return (ScheduledExecutorService) ExecutorsRegistrar.f2419b.get();
            default:
                fb1 fb1Var = ExecutorsRegistrar.f2418a;
                return wt2.f14088a;
        }
    }

    @Override // p000.eu1
    /* JADX INFO: renamed from: r */
    public y23 mo2816r(View view, y23 y23Var) {
        view.getClass();
        v23 v23Var = y23Var.f14701a;
        a61 a61VarMo5527h = v23Var.mo5527h(519);
        a61VarMo5527h.getClass();
        a61 a61VarMo5527h2 = v23Var.mo5527h(8);
        a61VarMo5527h2.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(a61VarMo5527h.f79d, a61VarMo5527h2.f79d));
        return y23Var;
    }

    @Override // p000.InterfaceC1008x2
    public void run() {
        switch (this.f13079a) {
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                zx0.m9300q();
                break;
            default:
                zx0.m9300q();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        int i;
        switch (this.f13079a) {
            case 27:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }
}
