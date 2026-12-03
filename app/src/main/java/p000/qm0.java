package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.aadil.virtual.ui.activities.imageview.ImageViewActivity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.firestore.FirestoreRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qm0 implements sb1, tu0, OnSuccessListener, InterfaceC0813ru, OnFailureListener, InterfaceC0057b4, ky0, eu1, ku0, InterfaceC1112zw, vy1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11048a;

    public /* synthetic */ qm0(int i) {
        this.f11048a = i;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6792b() {
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m6793c(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m6794d(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m6795e(String str) throws IOException {
        throw new IOException(str);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m6796f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m6797h(Throwable th) {
        throw new RuntimeException(th);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m6798i(int i, String str) throws IOException {
        throw new IOException(str + i);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m6799j(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    @Override // p000.sb1
    /* JADX INFO: renamed from: a */
    public String mo6800a(Context context) {
        switch (this.f11048a) {
            case 0:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
            case 1:
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    return "tv";
                }
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                    return "watch";
                }
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                    return "auto";
                }
                return (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                return installerPackageName != null ? FirebaseCommonRegistrar.m1716a(installerPackageName) : "";
        }
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        switch (this.f11048a) {
            case 24:
                zx0.m9300q();
                break;
            case 25:
            default:
                Locale locale = Locale.US;
                ((yj0) obj).m8869w().size();
                zx0.m9301r();
                break;
            case 26:
                zx0.m9301r();
                break;
        }
    }

    @Override // p000.tu0, p000.ku0
    public Object apply(Object obj) {
        switch (this.f11048a) {
            case 3:
                wm0 wm0Var = (wm0) obj;
                wm0Var.getClass();
                C0640ne c0640ne = new C0640ne();
                c0640ne.f8398c = new ry0();
                c0640ne.f8397b = wm0Var;
                return c0640ne;
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return ((C0990wl) obj).m8288u();
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                List list = (List) obj;
                xk1.m8604v(list, "source is null");
                return new gt1(list);
            default:
                return ((C0916ul) obj).m7770v();
        }
    }

    @Override // p000.InterfaceC0057b4
    /* JADX INFO: renamed from: g */
    public void mo892g(Object obj) {
        ((C0005a4) obj).getClass();
    }

    @Override // p000.ky0
    public Object get() {
        boolean z = false;
        if (Build.VERSION.SDK_INT == 34) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmapCreateBitmap.recycle();
            z = bitmapCopy == null;
            Log.isLoggable("GainmapWorkaroundCalc", 2);
            if (bitmapCopy != null) {
                bitmapCopy.recycle();
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        exc.getClass();
        File file = C0661nz.f8742a;
        File file2 = C0661nz.f8742a;
        if (file2 == null) {
            return;
        }
        C0661nz.m5721S(file2, "SERVER", "VIP device timestamp could not be written", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f11048a) {
            case 4:
                zx0.m9301r();
                break;
            default:
                ((AbstractC0772qq) obj).mo4979b();
                break;
        }
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        switch (this.f11048a) {
            case 5:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(c0865t7);
            default:
                return FirestoreRegistrar.lambda$getComponents$0(c0865t7);
        }
    }

    @Override // p000.eu1
    /* JADX INFO: renamed from: r */
    public y23 mo2816r(View view, y23 y23Var) {
        int i = ImageViewActivity.f1816H;
        view.getClass();
        a61 a61VarMo5527h = y23Var.f14701a.mo5527h(519);
        a61VarMo5527h.getClass();
        view.setPadding(view.getPaddingLeft(), a61VarMo5527h.f77b, view.getPaddingRight(), 0);
        return y23Var;
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        switch (this.f11048a) {
            case 27:
                return !((Boolean) obj).booleanValue();
            default:
                C0492je c0492je = (C0492je) obj;
                return (TextUtils.isEmpty(c0492je.f6150a) || TextUtils.isEmpty(c0492je.f6151b.f7200a)) ? false : true;
        }
    }
}
