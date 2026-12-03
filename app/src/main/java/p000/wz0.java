package p000;

import android.content.Context;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wz0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i01 f14157b;

    public /* synthetic */ wz0(int i, i01 i01Var) {
        this.f14156a = i;
        this.f14157b = i01Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        String strConcat;
        String strM5068i;
        int i = 7;
        switch (this.f14156a) {
            case 0:
                i01 i01Var = this.f14157b;
                i01Var.m3918W("Creating account slot...", new C0561l9(i, i01Var, bx2.f1480a));
                return fu2.f4218a;
            case 1:
                i01 i01Var2 = this.f14157b;
                i01Var2.m3918W("Creating account slot...", new C0561l9(i, i01Var2, bx2.f1481b));
                return fu2.f4218a;
            case 2:
                this.f14157b.m3926e0(-1, null);
                return fu2.f4218a;
            case 3:
                i01 i01Var3 = this.f14157b;
                i01Var3.m3918W("Updating Google services...\nThis can take a while", new wz0(4, i01Var3));
                return fu2.f4218a;
            case 4:
                i01 i01Var4 = this.f14157b;
                dx2 dx2Var = dx2.f3223a;
                Context context = i01Var4.f5309f0;
                if (context == null) {
                    mb1.m5284A("appCtx");
                    throw null;
                }
                e01 e01Var = new e01(0, i01Var4);
                StringBuilder sb = new StringBuilder();
                Context applicationContext = context.getApplicationContext();
                try {
                    List list = dz0.f3262a;
                    applicationContext.getClass();
                    ArrayList arrayListM2479a = dz0.m2479a(applicationContext, e01Var);
                    e01Var.invoke("Updating Google services...");
                    List listM2432q = dx2.m2432q();
                    ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM2432q, 10));
                    Iterator it = listM2432q.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((cx2) it.next()).f2749a));
                    }
                    for (String str : dx2.f3229g) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            dx2.m2431p(((Number) obj).intValue(), str);
                        }
                    }
                    try {
                        Thread.sleep(500L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    int size2 = arrayListM2479a.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        int i4 = i3 + 1;
                        wv1 wv1Var = (wv1) arrayListM2479a.get(i3);
                        cz0 cz0Var = (cz0) wv1Var.f14111a;
                        File file = (File) wv1Var.f14112b;
                        String str2 = cz0Var.f2795c;
                        String str3 = cz0Var.f2794b;
                        e01Var.invoke("Updating " + str2 + "...");
                        ArrayList arrayList2 = new ArrayList();
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj2 = arrayList.get(i5);
                            i5++;
                            int i6 = size3;
                            int iIntValue = ((Number) obj2).intValue();
                            dx2 dx2Var2 = dx2.f3223a;
                            if (dx2.m2430o(iIntValue, str3)) {
                                arrayList2.add(obj2);
                            }
                            size3 = i6;
                        }
                        int size4 = arrayList2.size();
                        int i7 = 0;
                        boolean z = true;
                        while (i7 < size4) {
                            i7++;
                            e01Var = e01Var;
                            int iIntValue2 = ((Number) arrayList2.get(i7)).intValue();
                            try {
                                strM5068i = wx0.m8368D(file, str3, iIntValue2);
                            } catch (Throwable th) {
                                strM5068i = li2.m5068i(th.getClass().getSimpleName(), " ", th.getMessage());
                            }
                            if (strM5068i != null) {
                                sb.append(str3 + " (slot " + iIntValue2 + "): update failed: " + strM5068i);
                                sb.append('\n');
                                z = false;
                            }
                        }
                        e01 e01Var2 = e01Var;
                        if (z) {
                            List list2 = dz0.f3262a;
                            dz0.m2482d(applicationContext, cz0Var.f2793a, cz0Var.f2796d);
                            sb.append(str3.concat(": updated"));
                            sb.append('\n');
                        }
                        i3 = i4;
                        e01Var = e01Var2;
                    }
                    strConcat = sb.toString();
                    File file2 = C0661nz.f8742a;
                    String strConcat2 = "Update Google services:\n".concat(strConcat);
                    File file3 = C0661nz.f8742a;
                    if (file3 != null) {
                        C0661nz.m5721S(file3, "GOOGLE SERVICES", strConcat2, null);
                    }
                } catch (Throwable th2) {
                    File file4 = C0661nz.f8742a;
                    File file5 = C0661nz.f8742a;
                    if (file5 != null) {
                        C0661nz.m5721S(file5, "GOOGLE SERVICES", "Update Google services: files not available", th2);
                    }
                    strConcat = "Download failed: ".concat(C0661nz.m5712J(th2.getMessage()));
                }
                i01Var4.m3931j0(i01Var4.m3930i0(strConcat, "Google services updated"));
                i01Var4.m3928g0(true);
                return fu2.f4218a;
            case 5:
                this.f14157b.m3926e0(-1, null);
                return fu2.f4218a;
            case 6:
                C0463il c0463il = this.f14157b.f5308e0;
                c0463il.getClass();
                ((TextView) c0463il.f5650h).setText("Preparing Google services…");
                return fu2.f4218a;
            case 7:
                this.f14157b.m3931j0("Couldn't install Google services in this slot. Check your internet and try again.");
                return fu2.f4218a;
            case 8:
                C0463il c0463il2 = this.f14157b.f5308e0;
                c0463il2.getClass();
                ((TextView) c0463il2.f5650h).setText("Preparing Google services…");
                return fu2.f4218a;
            case 9:
                C0463il c0463il3 = this.f14157b.f5308e0;
                c0463il3.getClass();
                ((TextView) c0463il3.f5650h).setText("Opening Google sign-in…");
                return fu2.f4218a;
            default:
                this.f14157b.m3926e0(1, "Loading account slots...");
                return fu2.f4218a;
        }
    }
}
