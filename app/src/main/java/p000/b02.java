package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class b02 implements co2, so0, e41, InterfaceC0822s2, w62, sg3, fc3, OnCompleteListener, sp3 {

    /* JADX INFO: renamed from: a */
    public Object f1076a;

    public b02(Context context) {
        boolean zIsEmpty;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f1076a = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                e.getMessage();
            }
        }
    }

    @Override // p000.w62
    public void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        u63 u63Var = (u63) ((d73) obj).m5869i();
        rp2 rp2Var = (rp2) this.f1076a;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(u63Var.f12647c);
        int i = c63.f1581a;
        if (rp2Var == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            rp2Var.writeToParcel(parcelObtain, 0);
        }
        try {
            u63Var.f12646b.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // p000.dl3
    /* JADX INFO: renamed from: b */
    public void mo817b(pc3 pc3Var, va3 va3Var) {
        do0.m2306i(pc3Var);
        do0.m2306i(va3Var);
        va3Var.f13239a = pc3Var;
        FirebaseAuth.m1719i((FirebaseAuth) this.f1076a, va3Var, pc3Var, true, true);
    }

    @Override // p000.co2
    /* JADX INFO: renamed from: c */
    public void mo818c(t22 t22Var, qo2 qo2Var, s31 s31Var, s31 s31Var2) {
        ((l72) this.f1076a).m4996l(new RunnableC0624mz(this, t22Var, s31Var2, 7, false));
    }

    @Override // p000.InterfaceC0822s2
    /* JADX INFO: renamed from: f */
    public boolean mo819f(View view) {
        if2 if2Var = (if2) this.f1076a;
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) if2Var.f5509e;
        if (viewPager2.f878x) {
            viewPager2.m587c(currentItem, true);
        }
        return true;
    }

    @Override // p000.sp3
    /* JADX INFO: renamed from: i */
    public Iterator mo820i(z42 z42Var, CharSequence charSequence) {
        Matcher matcher = ((im3) this.f1076a).f5668q.matcher(charSequence);
        s82 s82Var = new s82();
        matcher.getClass();
        s82Var.f11874a = matcher;
        return new io3(charSequence, s82Var, 1);
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void mo821l(cc3 cc3Var) {
        ((sy2) this.f1076a).mo6943k((oc3) cc3Var);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        ((CountDownLatch) this.f1076a).countDown();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.so0
    /* JADX INFO: renamed from: t */
    public Object mo822t(to0 to0Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        C0931v c0931v;
        vb2 vb2Var;
        if (abstractC0704ox instanceof C0931v) {
            c0931v = (C0931v) abstractC0704ox;
            int i = c0931v.f13067d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0931v.f13067d = i - Integer.MIN_VALUE;
            } else {
                c0931v = new C0931v(this, abstractC0704ox);
            }
        } else {
            c0931v = new C0931v(this, abstractC0704ox);
        }
        Object obj = c0931v.f13065b;
        int i2 = c0931v.f13067d;
        fu2 fu2Var = fu2.f4218a;
        if (i2 != 0) {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vb2Var = c0931v.f13064a;
            try {
                iw2.m4236H(obj);
                vb2Var.releaseIntercepted();
                return fu2Var;
            } catch (Throwable th) {
                th = th;
                vb2Var.releaseIntercepted();
                throw th;
            }
        }
        iw2.m4236H(obj);
        vb2 vb2Var2 = new vb2(to0Var, c0931v.getContext());
        try {
            c0931v.f13064a = vb2Var2;
            c0931v.f13067d = 1;
            try {
                Object objInvoke = ((ju0) this.f1076a).invoke(vb2Var2, c0931v);
                EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
                if (objInvoke != enumC0475iy) {
                    objInvoke = fu2Var;
                }
                if (objInvoke == enumC0475iy) {
                    return enumC0475iy;
                }
                vb2Var = vb2Var2;
                vb2Var.releaseIntercepted();
                return fu2Var;
            } catch (Throwable th2) {
                th = th2;
                vb2Var = vb2Var2;
                vb2Var.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p000.e41
    /* JADX INFO: renamed from: w */
    public Object mo823w(iw1 iw1Var, Object obj, Object obj2) {
        qn2 qn2Var = (qn2) obj;
        do2 do2Var = (do2) this.f1076a;
        co2 co2Var = do2Var.f3097f;
        if (!iw1Var.isEmpty() && qn2Var.m6827g()) {
            t22 t22Var = qn2Var.m6824d().f10589a;
            t22 t22VarM2331i = do2.m2331i(t22Var);
            do2Var.m2338k(t22Var);
            co2Var.mo816a(t22VarM2331i);
            return null;
        }
        ArrayList arrayListM6825e = qn2Var.m6825e();
        int size = arrayListM6825e.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListM6825e.get(i);
            i++;
            t22 t22Var2 = ((py2) obj3).f10589a;
            t22 t22VarM2331i2 = do2.m2331i(t22Var2);
            do2Var.m2338k(t22Var2);
            co2Var.mo816a(t22VarM2331i2);
        }
        return null;
    }

    @Override // p000.fc3
    public void zza(String str) {
        ((sy2) this.f1076a).zzh(mb1.m5288F(str));
    }

    @Override // p000.sg3
    public void zzb(Status status) {
        int i = status.f1894a;
        if (i == 17011 || i == 17021 || i == 17005 || i == 17091) {
            ((FirebaseAuth) this.f1076a).m1723g();
        }
    }

    @Override // p000.co2
    /* JADX INFO: renamed from: a */
    public void mo816a(t22 t22Var) {
    }

    public b02(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.f1076a = firebaseAuth;
    }

    public /* synthetic */ b02(Object obj) {
        this.f1076a = obj;
    }

    public b02(int i) {
        switch (i) {
            case 15:
                this.f1076a = new AtomicBoolean(false);
                break;
            default:
                this.f1076a = new AtomicLong();
                break;
        }
    }
}
