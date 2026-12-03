package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.widget.LinearLayout;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import com.aadil.virtual.ui.fragments.mods.AppData;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f11 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3741b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3742c;

    public /* synthetic */ f11(int i, Object obj, Object obj2) {
        this.f3740a = i;
        this.f3741b = obj;
        this.f3742c = obj2;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        LinearLayout linearLayout;
        long j;
        switch (this.f3740a) {
            case 0:
                ((g11) this.f3741b).f4327c.removeCallbacks((bo0) this.f3742c);
                return fu2.f4218a;
            case 1:
                C0598m9.m5272d((C0331f) this.f3741b, (C0782r) this.f3742c, ((Boolean) obj).booleanValue());
                return fu2.f4218a;
            case 2:
                C0257cz c0257cz = (C0257cz) this.f3741b;
                Context context = (Context) this.f3742c;
                EnumC0513jz enumC0513jz = (EnumC0513jz) obj;
                enumC0513jz.getClass();
                ns0 ns0Var = c0257cz.f2784e0;
                if (ns0Var != null && (linearLayout = ns0Var.f8653a) != null) {
                    linearLayout.post(new RunnableC0563lb(c0257cz, enumC0513jz, context, 3));
                }
                return fu2.f4218a;
            case 3:
                ArrayList arrayList = (ArrayList) this.f3741b;
                Context context2 = (Context) this.f3742c;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i = 5;
                if (zBooleanValue) {
                    C0661nz.f8750i = 0;
                    C0661nz.f8749h = 0L;
                } else {
                    Exception exc = C0661nz.f8748g;
                    vm0 vm0Var = exc instanceof vm0 ? (vm0) exc : null;
                    um0 um0Var = vm0Var != null ? vm0Var.f13444a : null;
                    boolean z = um0Var == um0.PERMISSION_DENIED || um0Var == um0.INVALID_ARGUMENT || um0Var == um0.RESOURCE_EXHAUSTED || um0Var == um0.OUT_OF_RANGE || um0Var == um0.UNAUTHENTICATED;
                    int i2 = C0661nz.f8750i;
                    if (i2 > 5) {
                        i2 = 5;
                    }
                    C0661nz.f8750i = i2 + 1;
                    if (z) {
                        j = 3600000;
                    } else {
                        j = 30000 << i2;
                        if (j > 900000) {
                            j = 900000;
                        }
                    }
                    C0661nz.f8749h = SystemClock.elapsedRealtime() + j;
                }
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    File file = (File) ((wv1) obj2).f14111a;
                    C0661nz.f8747f.remove(file.getName());
                    if (zBooleanValue) {
                        File file2 = C0661nz.f8742a;
                        try {
                            File filesDir = context2.getFilesDir();
                            filesDir.getClass();
                            File fileM5734k = C0661nz.m5734k(filesDir, "sent");
                            if (!file.renameTo(new File(fileM5734k, file.getName()))) {
                                file.delete();
                            }
                            Object[] objArrListFiles = fileM5734k.listFiles();
                            if (objArrListFiles == null) {
                                objArrListFiles = new File[0];
                            }
                            kj2 kj2Var = new kj2(i);
                            if (objArrListFiles.length != 0) {
                                objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
                                if (objArrListFiles.length > 1) {
                                    Arrays.sort(objArrListFiles, kj2Var);
                                }
                            }
                            List listAsList = Arrays.asList(objArrListFiles);
                            listAsList.getClass();
                            Iterator it = AbstractC0617ms.m5425K(30, listAsList).iterator();
                            while (it.hasNext()) {
                                ((File) it.next()).delete();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                return fu2.f4218a;
            case 4:
                CancellationSignal cancellationSignal = (CancellationSignal) this.f3741b;
                i00 i00Var = (i00) this.f3742c;
                Context context3 = i00Var.f5303d;
                C0986wh c0986wh = (C0986wh) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!x00.m8421a(cancellationSignal)) {
                    Intent intent = new Intent(context3, (Class<?>) HiddenActivity.class);
                    j00.m4325a(i00Var.f5307h, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", c0986wh.f13881a);
                    try {
                        context3.startActivity(intent);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!x00.m8421a(cancellationSignal)) {
                            i00Var.m3916e().execute(new RunnableC0590m1(i00Var, 13));
                        }
                    }
                    break;
                }
                return fu2.f4218a;
            case 5:
                CancellationSignal cancellationSignal2 = (CancellationSignal) this.f3741b;
                p00 p00Var = (p00) this.f3742c;
                Context context4 = p00Var.f10043d;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!x00.m8421a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context4, (Class<?>) HiddenActivity.class);
                    j00.m4325a(p00Var.f10047h, intent2, "SIGN_IN_INTENT");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context4.startActivity(intent2);
                    } catch (Exception unused3) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!x00.m8421a(cancellationSignal2)) {
                            p00Var.m6372e().execute(new RunnableC0590m1(p00Var, 14));
                        }
                    }
                    break;
                }
                return fu2.f4218a;
            case 6:
                DialogInterfaceC0787r4 dialogInterfaceC0787r4 = (DialogInterfaceC0787r4) this.f3741b;
                C0782r c0782r = (C0782r) this.f3742c;
                v70 v70Var = (v70) obj;
                v70Var.getClass();
                dialogInterfaceC0787r4.dismiss();
                c0782r.invoke(v70Var.f13191a);
                return fu2.f4218a;
            default:
                wv0 wv0Var = (wv0) this.f3741b;
                String str = (String) this.f3742c;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                fu2 fu2Var = fu2.f4218a;
                ps0 ps0Var = wv0Var.f14105e0;
                if (ps0Var != null) {
                    ps0Var.f10476o.setVisibility(8);
                    C1015x9.INSTANCE.getClass();
                    AppData appDataM8494b = C1015x9.m8494b(str);
                    if (!zBooleanValue2 || appDataM8494b == null) {
                        ci2.m1398f(ps0Var.f10462a, "Couldn't load this game.", 0).m1399g();
                        if (wv0Var.m3861v()) {
                            wv0Var.m3857r().m681N();
                        }
                    } else {
                        wv0Var.f14106f0 = appDataM8494b;
                        ps0Var.f10473l.setVisibility(0);
                        wv0Var.m8357W(appDataM8494b);
                    }
                }
                return fu2Var;
        }
    }
}
