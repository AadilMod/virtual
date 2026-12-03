package p000;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: xy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1040xy implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14623a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f14624b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f14625c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0257cz f14626d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f14627e;

    public /* synthetic */ RunnableC1040xy(C0257cz c0257cz, C0097c8 c0097c8, Context context, boolean z) {
        this.f14626d = c0257cz;
        this.f14627e = c0097c8;
        this.f14624b = context;
        this.f14625c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        int i = 0;
        switch (this.f14623a) {
            case 0:
                C0257cz c0257cz = this.f14626d;
                C0097c8 c0097c8 = (C0097c8) this.f14627e;
                Context context = this.f14624b;
                boolean z = this.f14625c;
                c0257cz.m2104Y(false);
                ns0 ns0Var = c0257cz.f2784e0;
                if (ns0Var != null) {
                    TextView textView = ns0Var.f8665m;
                    if (c0097c8 != null) {
                        c0257cz.f2786g0 = c0097c8;
                        c0257cz.f2789j0 = System.currentTimeMillis();
                        textView.setVisibility(0);
                        textView.setText("Saved to: ".concat((String) c0097c8.f1599b));
                        if (z) {
                            c0257cz.m2105Z(c0097c8);
                        }
                    } else {
                        File file = C0661nz.f8742a;
                        C0661nz.m5742s(context, "SERVER", "Could not save the log file (storage full or no access)", null);
                        Toast.makeText(context, "Couldn't save the file", 1).show();
                    }
                    break;
                }
                break;
            default:
                Context context2 = this.f14624b;
                String str = (String) this.f14627e;
                boolean z2 = this.f14625c;
                C0257cz c0257cz2 = this.f14626d;
                File file2 = C0661nz.f8742a;
                File filesDir = context2.getFilesDir();
                List listM269X = al2.m269X(str, new char[]{','});
                ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM269X, 10));
                Iterator it = listM269X.iterator();
                while (it.hasNext()) {
                    arrayList.add(al2.m275d0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                String strM5431Q = AbstractC0617ms.m5431Q(AbstractC0617ms.m5442b0(new LinkedHashSet(arrayList2)), ", ", null, null, null, 62);
                filesDir.getClass();
                C0661nz.m5711I(filesDir, "tagFilter", strM5431Q);
                C0661nz.m5711I(filesDir, "tagExclude", Boolean.valueOf(z2));
                C0661nz.m5725b(filesDir, "\n===== Tag filter: " + (strM5431Q.length() == 0 ? "none" : (z2 ? "all except " : "only ").concat(strM5431Q)) + " " + new Date() + " =====\n");
                C0661nz.m5726c(context2);
                ns0 ns0Var2 = c0257cz2.f2784e0;
                if (ns0Var2 != null && (linearLayout = ns0Var2.f8653a) != null) {
                    linearLayout.post(new RunnableC1114zy(c0257cz2, 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC1040xy(Context context, String str, boolean z, C0257cz c0257cz) {
        this.f14624b = context;
        this.f14627e = str;
        this.f14625c = z;
        this.f14626d = c0257cz;
    }
}
