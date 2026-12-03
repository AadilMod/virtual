package p000;

import android.content.Context;
import android.widget.LinearLayout;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: sy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0854sy implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f12159b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f12160c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0257cz f12161d;

    public /* synthetic */ RunnableC0854sy(Context context, C0257cz c0257cz, boolean z) {
        this.f12158a = 0;
        this.f12159b = context;
        this.f12161d = c0257cz;
        this.f12160c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        switch (this.f12158a) {
            case 0:
                Context context = this.f12159b;
                C0257cz c0257cz = this.f12161d;
                boolean z = this.f12160c;
                File file = C0661nz.f8742a;
                C0097c8 c0097c8M5723U = C0661nz.m5723U(context, hl0.m3742g("aadil-virtual-log-", new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date()), ".txt"), C0661nz.m5747x(context), "Download");
                ns0 ns0Var = c0257cz.f2784e0;
                if (ns0Var != null && (linearLayout = ns0Var.f8653a) != null) {
                    linearLayout.post(new RunnableC1040xy(c0257cz, c0097c8M5723U, context, z));
                    break;
                }
                break;
            case 1:
                Context context2 = this.f12159b;
                boolean z2 = this.f12160c;
                C0257cz c0257cz2 = this.f12161d;
                File file2 = C0661nz.f8742a;
                context2.getClass();
                File filesDir = context2.getFilesDir();
                filesDir.getClass();
                C0661nz.m5711I(filesDir, "floatingIcon", Boolean.valueOf(z2));
                ns0 ns0Var2 = c0257cz2.f2784e0;
                if (ns0Var2 != null && (linearLayout2 = ns0Var2.f8653a) != null) {
                    linearLayout2.post(new RunnableC0929uy(c0257cz2, context2, 1));
                    break;
                }
                break;
            default:
                Context context3 = this.f12159b;
                boolean z3 = this.f12160c;
                C0257cz c0257cz3 = this.f12161d;
                File file3 = C0661nz.f8742a;
                context3.getClass();
                File filesDir2 = context3.getFilesDir();
                filesDir2.getClass();
                C0661nz.m5715M(filesDir2, z3);
                ns0 ns0Var3 = c0257cz3.f2784e0;
                if (ns0Var3 != null && (linearLayout3 = ns0Var3.f8653a) != null) {
                    linearLayout3.post(new RunnableC1114zy(c0257cz3, 0));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0854sy(Context context, boolean z, C0257cz c0257cz, int i) {
        this.f12158a = i;
        this.f12159b = context;
        this.f12160c = z;
        this.f12161d = c0257cz;
    }
}
