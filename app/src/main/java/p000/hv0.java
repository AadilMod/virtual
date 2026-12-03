package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.aadil.virtual.data.model.DeviceInfo;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class hv0 {

    /* JADX INFO: renamed from: a */
    public static final hv0 f5238a = new hv0();

    /* JADX INFO: renamed from: b */
    public static final Handler f5239b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public static volatile boolean f5240c;

    /* JADX INFO: renamed from: a */
    public static void m3885a(hv0 hv0Var, final gv0 gv0Var, final String str, final boolean z, final int i, int i2) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        boolean z2 = (i2 & 16) == 0;
        gv0Var.f4700b.m7193U("Checking access", "Please wait a moment", "lock");
        b40 b40Var = b40.INSTANCE;
        vt0 vt0Var = new vt0() { // from class: cv0
            @Override // p000.vt0
            public final Object invoke(Object obj) {
                final gv0 gv0Var2 = gv0Var;
                final int i3 = i;
                final String str2 = str;
                final boolean z3 = z;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                fu2 fu2Var = fu2.f4218a;
                hv0 hv0Var2 = hv0.f5238a;
                boolean zM3887c = hv0.m3887c(gv0Var2);
                s31 s31Var = gv0Var2.f4700b;
                if (zM3887c) {
                    s31Var.m7180G();
                    gv0Var2.m3520a();
                    return fu2Var;
                }
                if (zBooleanValue) {
                    b40.INSTANCE.getClass();
                    if (!b40.m901i() && i3 < 10) {
                        hv0.f5239b.postDelayed(new Runnable() { // from class: dv0
                            @Override // java.lang.Runnable
                            public final void run() {
                                hv0.m3885a(hv0.f5238a, gv0Var2, str2, z3, i3 + 1, 16);
                            }
                        }, 300L);
                        return fu2Var;
                    }
                }
                if (zBooleanValue) {
                    b40.INSTANCE.getClass();
                    if (b40.m901i()) {
                        Context applicationContext = gv0Var2.f4699a.getApplicationContext();
                        x03 x03Var = x03.INSTANCE;
                        applicationContext.getClass();
                        ev0 ev0Var = new ev0(gv0Var2, str2, z3);
                        x03Var.getClass();
                        x03.m8437e(applicationContext, ev0Var);
                        return fu2Var;
                    }
                }
                File file = C0661nz.f8742a;
                File file2 = C0661nz.f8742a;
                if (file2 != null) {
                    C0661nz.m5721S(file2, "SERVER", "Access check: no connection to the server", null);
                }
                s31Var.m7180G();
                hv0.m3886b(gv0Var2, str2);
                return fu2Var;
            }
        };
        b40Var.getClass();
        b40.m906n(12000L, z2, vt0Var);
    }

    /* JADX INFO: renamed from: b */
    public static void m3886b(gv0 gv0Var, String str) {
        DialogInterfaceC0787r4 dialogInterfaceC0787r4M158j = ae0.m158j(gv0Var.f4699a, "wifi_off", "Server is busy", "Our server is under high demand right now, so your game access couldn't be checked. Please wait a moment and try again. If it keeps happening, check your internet connection.", null, new C0829s9("Try again", new bv0(gv0Var, str, 3)), null, "Close", null, null, null, 16208);
        if (dialogInterfaceC0787r4M158j == null) {
            gv0Var.m3520a();
        } else {
            m3890g(gv0Var, dialogInterfaceC0787r4M158j);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3887c(gv0 gv0Var) {
        return gv0Var.f4699a.isFinishing() || gv0Var.f4699a.isDestroyed();
    }

    /* JADX INFO: renamed from: d */
    public static void m3888d(gv0 gv0Var, String str) {
        int i = 4;
        DialogInterfaceC0787r4 dialogInterfaceC0787r4M158j = ae0.m158j(gv0Var.f4699a, "lock", "Lock Game Access", "Choose how you want to activate game access. Subscribe to Premium for convenient access, or continue for free by completing a link activation.", null, new C0829s9("Activate for free", new bv0(gv0Var, str, i)), new C0829s9("Purchase VIP", new C0331f(gv0Var, i)), "Close", null, null, null, 16144);
        if (dialogInterfaceC0787r4M158j == null) {
            gv0Var.m3520a();
        } else {
            m3890g(gv0Var, dialogInterfaceC0787r4M158j);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m3889f(gv0 gv0Var, String str) {
        gv0Var.f4700b.m7193U("Creating link", "Please wait a moment", "link");
        c40.INSTANCE.getClass();
        y30 y30VarM1291b = c40.m1291b(6, "linkshortner");
        if (y30VarM1291b != null) {
            y30VarM1291b.m8724c().addOnCompleteListener(new C0058b5(12, gv0Var, str));
            return;
        }
        gv0Var.f4700b.m7180G();
        Toast.makeText(gv0Var.f4699a, "Couldn't create the link. Try again.", 1).show();
        m3888d(gv0Var, str);
    }

    /* JADX INFO: renamed from: g */
    public static void m3890g(gv0 gv0Var, DialogInterfaceC0787r4 dialogInterfaceC0787r4) {
        gv0Var.f4704f = false;
        dialogInterfaceC0787r4.setOnDismissListener(new h80(gv0Var, 1));
    }

    /* JADX INFO: renamed from: e */
    public final void m3891e(ks0 ks0Var, s31 s31Var, tt0 tt0Var, tt0 tt0Var2) {
        if (f5240c) {
            return;
        }
        f5240c = true;
        gv0 gv0Var = new gv0(ks0Var, s31Var, tt0Var, tt0Var2);
        DeviceInfo.Companion companion = DeviceInfo.Companion;
        Context applicationContext = ks0Var.getApplicationContext();
        applicationContext.getClass();
        m3885a(this, gv0Var, companion.uniqueId(applicationContext), false, 0, 24);
    }
}
