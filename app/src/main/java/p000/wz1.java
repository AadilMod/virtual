package p000;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsController;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.identitycredentials.internal.C0144b;
import com.google.android.gms.identitycredentials.internal.IIdentityCredentialService;
import com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000.e20;
import p000.nw1;

/* JADX INFO: loaded from: classes.dex */
public final class wz1 implements xz1, kr2, fo1, ys1, InterfaceC0822s2, w62, fc3, rb3, Continuation, sp3, sg3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14158a;

    /* JADX INFO: renamed from: b */
    public Object f14159b;

    public wz1(int i) {
        this.f14158a = i;
        switch (i) {
            case 5:
                this.f14159b = new ConcurrentHashMap();
                break;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                this.f14159b = new ArrayList();
                break;
        }
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: a */
    public void mo6938a(Status status, gx1 gx1Var) {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        ec3 ec3Var = (ec3) this.f14159b;
        int i = ec3Var.f3413a;
        sb.append(i);
        do0.m2309l(sb.toString(), i == 2);
        sg3 sg3Var = ec3Var.f3418f;
        if (sg3Var != null) {
            sg3Var.zzb(status);
        }
        ec3Var.f3422j = gx1Var;
        sg3 sg3Var2 = ec3Var.f3418f;
        if (sg3Var2 != null) {
            sg3Var2.zzb(status);
        }
        ec3Var.m2648e(status);
    }

    @Override // p000.w62
    public void accept(Object obj, Object obj2) throws RemoteException {
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (this.f14158a) {
            case 10:
                s63 s63Var = (s63) ((t53) obj).m5869i();
                s53 s53Var = (s53) this.f14159b;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(s63Var.f12647c);
                int i = c63.f1581a;
                parcelObtain.writeInt(1);
                s53Var.writeToParcel(parcelObtain, 0);
                try {
                    s63Var.f12646b.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            default:
                GetCredentialRequest getCredentialRequest = (GetCredentialRequest) this.f14159b;
                IdentityCredentialBaseCallbacks identityCredentialBaseCallbacks = new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$getCredential$1$callback$1
                    @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
                    public void onGetCredential(Status status, nw1 nw1Var) {
                        status.getClass();
                        e20.m2526S(status, nw1Var, taskCompletionSource);
                    }
                };
                IIdentityCredentialService iIdentityCredentialService = (IIdentityCredentialService) ((C0144b) obj).m5869i();
                C0901u6 c0901u6 = new C0901u6(new C1072yt(-1, -1, 0, true), false);
                c0901u6.f12659c = false;
                iIdentityCredentialService.getCredential(identityCredentialBaseCallbacks, getCredentialRequest, c0901u6);
                return;
        }
    }

    @Override // p000.dl3
    /* JADX INFO: renamed from: b */
    public void mo817b(pc3 pc3Var, va3 va3Var) {
        FirebaseAuth.m1719i((FirebaseAuth) this.f14159b, va3Var, pc3Var, true, true);
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: c */
    public void mo6939c(sy2 sy2Var) {
        ec3 ec3Var = (ec3) this.f14159b;
        ec3Var.f3423k = sy2Var;
        ec3Var.m2648e(mb1.m5288F("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    @Override // p000.ys1
    /* JADX INFO: renamed from: d */
    public Object mo4556d() {
        Object obj;
        ng2 ng2Var = (ng2) this.f14159b;
        og2 og2Var = og2.f9031d;
        synchronized (og2Var) {
            try {
                mg2 mg2Var = (mg2) og2Var.f9032a.get(ng2Var);
                if (mg2Var == null) {
                    mg2Var = new mg2(ng2Var.mo5624e());
                    og2Var.f9032a.put(ng2Var, mg2Var);
                }
                ScheduledFuture scheduledFuture = mg2Var.f7771c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    mg2Var.f7771c = null;
                }
                mg2Var.f7770b++;
                obj = mg2Var.f7769a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // p000.kr2
    /* JADX INFO: renamed from: e */
    public void mo4856e(String str) {
        l72 l72Var = (l72) this.f14159b;
        l72Var.f7105i.m7205p("App check token changed, triggering app check token refresh", null, new Object[0]);
        fx1 fx1Var = l72Var.f7099c;
        fx1Var.f4282y.m7205p("App check token refreshed.", null, new Object[0]);
        fx1Var.f4276s = str;
        if (fx1Var.m3175a()) {
            if (str != null) {
                fx1Var.m3183i(false);
                return;
            }
            xx0.m8679h(fx1Var.m3175a(), "Must be connected to send unauth.", new Object[0]);
            xx0.m8679h(fx1Var.f4276s == null, "App check token must not be set.", new Object[0]);
            fx1Var.m3188n("unappcheck", false, Collections.EMPTY_MAP, null);
        }
    }

    @Override // p000.InterfaceC0822s2
    /* JADX INFO: renamed from: f */
    public boolean mo819f(View view) {
        if2 if2Var = (if2) this.f14159b;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) if2Var.f5509e;
        if (viewPager2.f878x) {
            viewPager2.m587c(currentItem, true);
        }
        return true;
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: g */
    public void mo6940g(sy2 sy2Var) {
        Status status = (Status) sy2Var.f12164b;
        wh3 wh3Var = (wh3) sy2Var.f12165c;
        ec3 ec3Var = (ec3) this.f14159b;
        sg3 sg3Var = ec3Var.f3418f;
        if (sg3Var != null) {
            sg3Var.zzb(status);
        }
        ec3Var.f3422j = wh3Var;
        sg3 sg3Var2 = ec3Var.f3418f;
        if (sg3Var2 != null) {
            sg3Var2.zzb(status);
        }
        ec3Var.m2648e(status);
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: h */
    public void mo6941h(pc3 pc3Var, nc3 nc3Var) {
        StringBuilder sb = new StringBuilder("Unexpected response type: ");
        ec3 ec3Var = (ec3) this.f14159b;
        int i = ec3Var.f3413a;
        sb.append(i);
        do0.m2309l(sb.toString(), i == 2);
        ec3Var.f3420h = pc3Var;
        ec3Var.f3421i = nc3Var;
        ec3Var.mo2645b();
        do0.m2309l("no success or failure set on method implementation", ec3Var.f3425m);
    }

    @Override // p000.sp3
    /* JADX INFO: renamed from: i */
    public Iterator mo820i(z42 z42Var, CharSequence charSequence) {
        return new io3(charSequence, (vi3) this.f14159b, 0);
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: j */
    public void mo6942j(pc3 pc3Var) {
        StringBuilder sb = new StringBuilder("Unexpected response type: ");
        ec3 ec3Var = (ec3) this.f14159b;
        int i = ec3Var.f3413a;
        sb.append(i);
        do0.m2309l(sb.toString(), i == 1);
        ec3Var.f3420h = pc3Var;
        ec3Var.mo2645b();
        do0.m2309l("no success or failure set on method implementation", ec3Var.f3425m);
    }

    @Override // p000.rb3
    /* JADX INFO: renamed from: k */
    public void mo6943k(oc3 oc3Var) {
        ec3 ec3Var = (ec3) this.f14159b;
        ec3Var.f3424l = oc3Var;
        ec3Var.mo2645b();
        do0.m2309l("no success or failure set on method implementation", ec3Var.f3425m);
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void mo821l(cc3 cc3Var) {
        ((sy2) this.f14159b).mo6942j((pc3) cc3Var);
    }

    @Override // p000.xz1
    /* JADX INFO: renamed from: m */
    public void mo2260m(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
        ((ProfileInstallReceiver) this.f14159b).setResultCode(i);
    }

    @Override // p000.ys1
    /* JADX INFO: renamed from: n */
    public void mo4557n(Object obj) {
        ng2 ng2Var = (ng2) this.f14159b;
        og2 og2Var = og2.f9031d;
        synchronized (og2Var) {
            try {
                mg2 mg2Var = (mg2) og2Var.f9032a.get(ng2Var);
                if (mg2Var == null) {
                    throw new IllegalArgumentException("No cached instance found for " + ng2Var);
                }
                wx0.m8383g("Releasing the wrong instance", obj == mg2Var.f7769a);
                wx0.m8393q("Refcount has already reached zero", mg2Var.f7770b > 0);
                int i = mg2Var.f7770b - 1;
                mg2Var.f7770b = i;
                if (i == 0) {
                    wx0.m8393q("Destroy task already scheduled", mg2Var.f7771c == null);
                    if (og2Var.f9034c == null) {
                        og2Var.f9033b.getClass();
                        og2Var.f9034c = Executors.newSingleThreadScheduledExecutor(x01.m8425d("grpc-shared-destroyer-%d"));
                    }
                    mg2Var.f7771c = og2Var.f9034c.schedule(new pf1(new RunnableC0707p(og2Var, mg2Var, ng2Var, obj, 6)), 1L, TimeUnit.SECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m8412o(ob2 ob2Var) {
        while (true) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f14159b;
            ev1 ev1Var = null;
            if (!concurrentHashMap.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                Iterator it = concurrentHashMap.keySet().iterator();
                int i = 0;
                while (it.hasNext() && arrayList.size() < 900) {
                    rb2 rb2Var = (rb2) it.next();
                    qb2 qb2Var = (qb2) concurrentHashMap.remove(rb2Var);
                    if (qb2Var != null) {
                        i++;
                        arrayList.add(rb2Var.f11431a);
                        int size = arrayList.size();
                        arrayList.add(Integer.valueOf(rb2Var.f11432b));
                        int size2 = arrayList.size();
                        arrayList.add(Integer.valueOf(rb2Var.f11433c));
                        int size3 = arrayList.size();
                        arrayList.add(Integer.valueOf(qb2Var.f10836a));
                        int size4 = arrayList.size();
                        sb.append(" WHEN path=?");
                        sb.append(size);
                        sb.append(" AND read_time_seconds=?");
                        sb.append(size2);
                        sb.append(" AND read_time_nanos=?");
                        sb.append(size3);
                        sb.append(" THEN ?");
                        sb.append(size4);
                        if (sb2.length() > 0) {
                            sb2.append(" OR");
                        }
                        sb2.append(" (path=?");
                        sb2.append(size);
                        sb2.append(" AND read_time_seconds=?");
                        sb2.append(size2);
                        sb2.append(" AND read_time_nanos=?");
                        sb2.append(size3);
                        sb2.append(')');
                    }
                }
                if (i != 0) {
                    ev1Var = new ev1(15, "UPDATE remote_documents SET document_type = CASE" + ((Object) sb) + " ELSE NULL END WHERE" + ((Object) sb2), arrayList.toArray());
                }
            }
            if (ev1Var == null) {
                return;
            } else {
                ob2Var.m5835b((String) ev1Var.f3682b, (Object[]) ev1Var.f3683c);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public HashMap m8413p(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((String) entry.getKey(), m8414q((gx2) entry.getValue()));
        }
        return map2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: q */
    public Object m8414q(gx2 gx2Var) {
        gx2 gx2VarM2090t;
        boolean z = false;
        z = false;
        z = false;
        switch (rx2.m7114K(gx2Var)) {
            case 0:
                return null;
            case 1:
                return wn1.f13979a;
            case 2:
                return Boolean.valueOf(gx2Var.m3548H());
            case 3:
            case 4:
                if (gx2Var.m3559T() == 11) {
                    if (rx2.m7106C(gx2Var)) {
                        return new n61((int) ((gx2) gx2Var.m3555P().m7004w().get("__int__")).m3554O());
                    }
                    if (rx2.m7104A(gx2Var)) {
                        return new g40(((gx2) gx2Var.m3555P().m7004w().get("__decimal128__")).m3557R());
                    }
                }
                return gx2Var.m3562W() ? Long.valueOf(gx2Var.m3554O()) : Double.valueOf(gx2Var.m3550K());
            case 5:
                er2 er2VarM3558S = gx2Var.m3558S();
                return new fr2(er2VarM3558S.m2797w(), er2VarM3558S.m2798x());
            case 6:
                Map mapM7004w = ((gx2) gx2Var.m3555P().m7004w().get("__request_timestamp__")).m3555P().m7004w();
                return new C0727pj(((gx2) mapM7004w.get("seconds")).m3554O(), ((gx2) mapM7004w.get("increment")).m3554O());
            case 7:
                int iM5079t = li2.m5079t(1);
                if (iM5079t == 1) {
                    er2 er2VarM2086p = cy0.m2086p(gx2Var);
                    return new fr2(er2VarM2086p.m2797w(), er2VarM2086p.m2798x());
                }
                if (iM5079t == 2 && (gx2VarM2090t = cy0.m2090t(gx2Var)) != null) {
                    return m8414q(gx2VarM2090t);
                }
                return null;
            case 8:
                return gx2Var.m3557R();
            case 9:
                if (gx2Var.m3559T() == 7) {
                    AbstractC0074bl abstractC0074blM3549I = gx2Var.m3549I();
                    yx0.m8961b(abstractC0074blM3549I, "Provided ByteString must not be null.");
                    return new C0644ni(0, abstractC0074blM3549I);
                }
                AbstractC0074bl abstractC0074blM3549I2 = ((gx2) gx2Var.m3555P().m7004w().get("__binary__")).m3549I();
                int iMo1090s = abstractC0074blM3549I2.mo1090s(0) & 255;
                AbstractC0074bl abstractC0074blMo1085F = abstractC0074blM3549I2.mo1085F(1, abstractC0074blM3549I2.size());
                yx0.m8961b(abstractC0074blMo1085F, "Provided ByteString must not be null.");
                if (iMo1090s >= 0 && iMo1090s <= 255) {
                    return new C0644ni(iMo1090s, abstractC0074blMo1085F);
                }
                pt1.m6581o("The subtype for Blob must be a value in the inclusive [0, 255] range.");
                return null;
            case 10:
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f14159b;
                v82 v82VarM7942z = v82.m7942z(gx2Var.m3556Q());
                if (v82VarM7942z.f11958a.size() > 3 && v82VarM7942z.m7282v(0).equals("projects") && v82VarM7942z.m7282v(2).equals("databases")) {
                    z = true;
                }
                iw2.m4271v(z, "Tried to parse an invalid resource name: %s", v82VarM7942z);
                String strM7282v = v82VarM7942z.m7282v(1);
                String strM7282v2 = v82VarM7942z.m7282v(3);
                w30 w30Var = new w30(strM7282v, strM7282v2);
                jb0 jb0VarM4436d = jb0.m4436d(gx2Var.m3556Q());
                w30 w30Var2 = firebaseFirestore.f2424c;
                if (!w30Var.equals(w30Var2)) {
                    xx0.m8677e(2, "DocumentSnapshot", "Document %s contains a document reference within a different database (%s/%s) which is not supported. It will be treated as a reference in the current database (%s/%s) instead.", jb0VarM4436d.f6106a, strM7282v, strM7282v2, w30Var2.f13703a, w30Var2.f13704b);
                }
                return new nb0(jb0VarM4436d, firebaseFirestore);
            case 11:
                return new C0682oj(((gx2) gx2Var.m3555P().m7004w().get("__oid__")).m3557R());
            case 12:
                return new ow0(gx2Var.m3553N().m1008w(), gx2Var.m3553N().m1009x());
            case 13:
                Map mapM7004w2 = ((gx2) gx2Var.m3555P().m7004w().get("__regex__")).m3555P().m7004w();
                return new d62(((gx2) mapM7004w2.get("pattern")).m3557R(), ((gx2) mapM7004w2.get("options")).m3557R());
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                C0306eb c0306ebM3547G = gx2Var.m3547G();
                ArrayList arrayList = new ArrayList(c0306ebM3547G.m2635z());
                Iterator it = c0306ebM3547G.mo2206a().iterator();
                while (it.hasNext()) {
                    arrayList.add(m8414q((gx2) it.next()));
                }
                return arrayList;
            case 15:
                List listMo2206a = ((gx2) gx2Var.m3555P().m7004w().get("value")).m3547G().mo2206a();
                double[] dArr = new double[listMo2206a.size()];
                for (int i = 0; i < listMo2206a.size(); i++) {
                    dArr[i] = ((gx2) listMo2206a.get(i)).m3550K();
                }
                return new cy2(dArr);
            case 16:
                return m8413p(gx2Var.m3555P().m7004w());
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return wj1.f13946a;
            default:
                iw2.m4262l("Unknown value type: ".concat(hl0.m3747l(gx2Var.m3559T())), new Object[0]);
                throw null;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m8415r(C0447i4 c0447i4) {
        RecyclerView recyclerView = (RecyclerView) this.f14159b;
        int i = c0447i4.f5353a;
        if (i == 1) {
            recyclerView.f785s.mo421Y(c0447i4.f5354b, c0447i4.f5356d);
            return;
        }
        if (i == 2) {
            recyclerView.f785s.mo424b0(c0447i4.f5354b, c0447i4.f5356d);
        } else if (i == 4) {
            recyclerView.f785s.mo425c0(c0447i4.f5354b, c0447i4.f5356d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.f785s.mo423a0(c0447i4.f5354b, c0447i4.f5356d);
        }
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new C0526kb((Resources) this.f14159b, if2Var.m4066j(Uri.class, AssetFileDescriptor.class));
    }

    /* JADX INFO: renamed from: t */
    public q52 m8416t(int i) {
        RecyclerView recyclerView = (RecyclerView) this.f14159b;
        int iM5774E = recyclerView.f763e.m5774E();
        q52 q52Var = null;
        for (int i2 = 0; i2 < iM5774E; i2++) {
            q52 q52VarM491G = RecyclerView.m491G(recyclerView.f763e.m5773D(i2));
            if (q52VarM491G != null && !q52VarM491G.m6646h() && q52VarM491G.f10704c == i) {
                if (!((ArrayList) recyclerView.f763e.f8861d).contains(q52VarM491G.f10702a)) {
                    q52Var = q52VarM491G;
                    break;
                }
                q52Var = q52VarM491G;
            }
        }
        if (q52Var != null) {
            if (!((ArrayList) recyclerView.f763e.f8861d).contains(q52Var.f10702a)) {
                return q52Var;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* bridge */ /* synthetic */ Object then(Task task) {
        if (task.isSuccessful()) {
            return ((RecaptchaTasksClient) task.getResult()).executeTask((RecaptchaAction) this.f14159b);
        }
        Exception exception = task.getException();
        do0.m2306i(exception);
        if (!(exception instanceof qf3)) {
            return Tasks.forException(exception);
        }
        if (Log.isLoggable("RecaptchaHandler", 4)) {
            "Ignoring error related to fetching recaptcha config - ".concat(String.valueOf(exception.getMessage()));
        }
        return Tasks.forResult("");
    }

    /* JADX INFO: renamed from: u */
    public void m8417u(int i, Object obj, int i2) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.f14159b;
        int iM5774E = recyclerView.f763e.m5774E();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iM5774E; i6++) {
            View viewM5773D = recyclerView.f763e.m5773D(i6);
            q52 q52VarM491G = RecyclerView.m491G(viewM5773D);
            if (q52VarM491G != null && !q52VarM491G.m6653o() && (i4 = q52VarM491G.f10704c) >= i && i4 < i5) {
                q52VarM491G.m6639a(2);
                if (obj == null) {
                    q52VarM491G.m6639a(1024);
                } else if ((1024 & q52VarM491G.f10710i) == 0) {
                    if (q52VarM491G.f10711j == null) {
                        ArrayList arrayList = new ArrayList();
                        q52VarM491G.f10711j = arrayList;
                        q52VarM491G.f10712k = Collections.unmodifiableList(arrayList);
                    }
                    q52VarM491G.f10711j.add(obj);
                }
                ((c52) viewM5773D.getLayoutParams()).f1574c = true;
            }
        }
        h52 h52Var = recyclerView.f757b;
        ArrayList arrayList2 = h52Var.f4843c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            q52 q52Var = (q52) arrayList2.get(size);
            if (q52Var != null && (i3 = q52Var.f10704c) >= i && i3 < i5) {
                q52Var.m6639a(2);
                h52Var.m3619f(size);
            }
        }
        recyclerView.f782q0 = true;
    }

    /* JADX INFO: renamed from: v */
    public void m8418v(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.f14159b;
        int iM5774E = recyclerView.f763e.m5774E();
        for (int i3 = 0; i3 < iM5774E; i3++) {
            q52 q52VarM491G = RecyclerView.m491G(recyclerView.f763e.m5773D(i3));
            if (q52VarM491G != null && !q52VarM491G.m6653o() && q52VarM491G.f10704c >= i) {
                q52VarM491G.m6650l(i2, false);
                recyclerView.f774m0.f8225f = true;
            }
        }
        ArrayList arrayList = recyclerView.f757b.f4843c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            q52 q52Var = (q52) arrayList.get(i4);
            if (q52Var != null && q52Var.f10704c >= i) {
                q52Var.m6650l(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f780p0 = true;
    }

    /* JADX INFO: renamed from: w */
    public void m8419w(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.f14159b;
        int iM5774E = recyclerView.f763e.m5774E();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iM5774E; i11++) {
            q52 q52VarM491G = RecyclerView.m491G(recyclerView.f763e.m5773D(i11));
            if (q52VarM491G != null && (i9 = q52VarM491G.f10704c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    q52VarM491G.m6650l(i2 - i, false);
                } else {
                    q52VarM491G.m6650l(i5, false);
                }
                recyclerView.f774m0.f8225f = true;
            }
        }
        ArrayList arrayList = recyclerView.f757b.f4843c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            q52 q52Var = (q52) arrayList.get(i12);
            if (q52Var != null && (i8 = q52Var.f10704c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    q52Var.m6650l(i2 - i, false);
                } else {
                    q52Var.m6650l(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f780p0 = true;
    }

    /* JADX INFO: renamed from: x */
    public void m8420x(int i, Object obj, fe3 fe3Var) {
        oe3 oe3Var = (oe3) this.f14159b;
        bd3 bd3Var = (bd3) obj;
        oe3Var.mo4731e0(i, 2);
        oe3Var.mo4733g0(bd3Var.mo1021c(fe3Var));
        fe3Var.mo179e(bd3Var, this);
    }

    @Override // p000.fc3
    public void zza(String str) {
        ((sy2) this.f14159b).zzh(mb1.m5288F(str));
    }

    @Override // p000.sg3
    public void zzb(Status status) {
        int i = status.f1894a;
        if (i == 17011 || i == 17021 || i == 17005) {
            ((FirebaseAuth) this.f14159b).m1723g();
        }
    }

    @Override // p000.rb3
    public void zzh(Status status) {
        ec3 ec3Var = (ec3) this.f14159b;
        String str = status.f1895b;
        if (str != null) {
            if (str.contains("MISSING_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17081, null, null, null);
            } else if (str.contains("MISSING_MFA_ENROLLMENT_ID")) {
                status = new Status(17082, null, null, null);
            } else if (str.contains("INVALID_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17083, null, null, null);
            } else if (str.contains("MFA_ENROLLMENT_NOT_FOUND")) {
                status = new Status(17084, null, null, null);
            } else if (str.contains("ADMIN_ONLY_OPERATION")) {
                status = new Status(17085, null, null, null);
            } else if (str.contains("UNVERIFIED_EMAIL")) {
                status = new Status(17086, null, null, null);
            } else if (str.contains("SECOND_FACTOR_EXISTS")) {
                status = new Status(17087, null, null, null);
            } else if (str.contains("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                status = new Status(17088, null, null, null);
            } else if (str.contains("UNSUPPORTED_FIRST_FACTOR")) {
                status = new Status(17089, null, null, null);
            } else if (str.contains("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                status = new Status(17090, null, null, null);
            }
        }
        if (ec3Var.f3413a == 8) {
            ec3Var.f3425m = true;
            throw null;
        }
        sg3 sg3Var = ec3Var.f3418f;
        if (sg3Var != null) {
            sg3Var.zzb(status);
        }
        ec3Var.m2648e(status);
    }

    public /* synthetic */ wz1(Object obj, int i) {
        this.f14158a = i;
        this.f14159b = obj;
    }

    public wz1(ry0 ry0Var, RecaptchaAction recaptchaAction) {
        this.f14158a = 17;
        this.f14159b = recaptchaAction;
        Objects.requireNonNull(ry0Var);
    }

    public wz1(z42 z42Var, sy2 sy2Var) {
        this.f14158a = 12;
        this.f14159b = sy2Var;
        Objects.requireNonNull(z42Var);
    }

    public wz1(oe3 oe3Var) {
        this.f14158a = 15;
        this.f14159b = oe3Var;
        oe3Var.f8967a = this;
    }

    public wz1(ArrayList arrayList) {
        this.f14158a = 14;
        this.f14159b = Collections.unmodifiableList(arrayList);
    }

    public wz1(View view) {
        this.f14158a = 7;
        if (Build.VERSION.SDK_INT >= 30) {
            ki2 ki2Var = new ki2(view);
            ki2Var.f6795b = view;
            this.f14159b = ki2Var;
            return;
        }
        this.f14159b = new z42(view);
    }

    public wz1(WindowInsetsController windowInsetsController) {
        this.f14158a = 7;
        ki2 ki2Var = new ki2(null);
        ki2Var.f6796c = windowInsetsController;
        this.f14159b = ki2Var;
    }
}
