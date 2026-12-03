package p000;

import android.content.Context;
import android.text.format.DateUtils;
import android.text.format.Formatter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: uy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0929uy implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0257cz f13042b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f13043c;

    public /* synthetic */ RunnableC0929uy(C0257cz c0257cz, Context context, int i) {
        this.f13041a = i;
        this.f13042b = c0257cz;
        this.f13043c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        switch (this.f13041a) {
            case 0:
                Context context = this.f13043c;
                C0257cz c0257cz = this.f13042b;
                File file = C0661nz.f8742a;
                context.getClass();
                File filesDir = context.getFilesDir();
                filesDir.getClass();
                C0661nz.m5731h(filesDir);
                ns0 ns0Var = c0257cz.f2784e0;
                if (ns0Var == null || (linearLayout = ns0Var.f8653a) == null) {
                    return;
                }
                linearLayout.post(new RunnableC0929uy(c0257cz, context, 2));
                return;
            case 1:
                C0257cz c0257cz2 = this.f13042b;
                Context context2 = this.f13043c;
                ks0 ks0VarM3852m = c0257cz2.m3852m();
                if (ks0VarM3852m != null) {
                    WeakHashMap weakHashMap = ro0.f11617a;
                    File filesDir2 = context2.getFilesDir();
                    filesDir2.getClass();
                    ro0.m7070a(ks0VarM3852m, filesDir2);
                    return;
                }
                return;
            case 2:
                C0257cz c0257cz3 = this.f13042b;
                Context context3 = this.f13043c;
                c0257cz3.f2786g0 = null;
                ns0 ns0Var2 = c0257cz3.f2784e0;
                if (ns0Var2 != null) {
                    ns0Var2.f8665m.setVisibility(8);
                }
                c0257cz3.m2103X();
                Toast.makeText(context3, "Log cleared", 0).show();
                return;
            default:
                final Context context4 = this.f13043c;
                final C0257cz c0257cz4 = this.f13042b;
                File file2 = C0661nz.f8742a;
                final C0441hz c0441hzM5746w = C0661nz.m5746w(context4);
                File filesDir3 = context4.getFilesDir();
                StringBuilder sb = new StringBuilder();
                synchronized (C0661nz.f8755n) {
                    filesDir3.getClass();
                    for (File file3 : AbstractC0617ms.m5435U(C0661nz.m5743t(filesDir3))) {
                        if (sb.length() < 30000 && file3.isFile()) {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                            try {
                                long length = randomAccessFile.length() - (((long) (30000 - sb.length())) * 2);
                                if (length < 0) {
                                    length = 0;
                                }
                                randomAccessFile.seek(length);
                                byte[] bArr = new byte[(int) (randomAccessFile.length() - length)];
                                randomAccessFile.readFully(bArr);
                                sb.insert(0, new String(bArr, AbstractC0077bo.f1357a));
                                randomAccessFile.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ho3.m3799c(randomAccessFile, th);
                                    throw th2;
                                }
                            }
                        }
                    }
                }
                final String strM274c0 = al2.m274c0(30000, sb.toString());
                File file4 = C0661nz.f8742a;
                final boolean zM5749z = C0661nz.m5749z(context4);
                File filesDir4 = context4.getFilesDir();
                filesDir4.getClass();
                final String strM5741r = C0661nz.m5741r(C0661nz.m5744u(filesDir4));
                ns0 ns0Var3 = c0257cz4.f2784e0;
                if (ns0Var3 == null || (linearLayout2 = ns0Var3.f8653a) == null) {
                    return;
                }
                linearLayout2.post(new Runnable() { // from class: ty
                    @Override // java.lang.Runnable
                    public final void run() {
                        String strConcat;
                        C0441hz c0441hz = c0441hzM5746w;
                        long j = c0441hz.f5291a;
                        C0257cz c0257cz5 = c0257cz4;
                        ns0 ns0Var4 = c0257cz5.f2784e0;
                        if (ns0Var4 == null) {
                            return;
                        }
                        TextView textView = ns0Var4.f8666n;
                        c0257cz5.f2792m0 = false;
                        long j2 = c0441hz.f5292b;
                        c0257cz5.f2790k0 = j;
                        c0257cz5.m2107c0();
                        String strConcat2 = zM5749z ? "Level: ".concat(strM5741r) : "Logging is OFF (nothing new is recorded)";
                        TextView textView2 = ns0Var4.f8667o;
                        if (j == 0) {
                            strConcat = strConcat2.concat(" • Nothing recorded yet.");
                        } else {
                            strConcat = strConcat2 + " • Log size: " + Formatter.formatShortFileSize(context4, j) + " • Crashes: " + c0441hz.f5293c + " • Last entry: " + ((Object) DateUtils.getRelativeTimeSpanString(j2));
                        }
                        textView2.setText(strConcat);
                        textView.setText(strM274c0);
                        textView.post(new RunnableC0590m1(ns0Var4, 12));
                        if (c0257cz5.f2786g0 == null || j2 <= c0257cz5.f2789j0) {
                            return;
                        }
                        c0257cz5.f2786g0 = null;
                    }
                });
                return;
        }
    }

    public /* synthetic */ RunnableC0929uy(Context context, C0257cz c0257cz, int i) {
        this.f13041a = i;
        this.f13043c = context;
        this.f13042b = c0257cz;
    }
}
