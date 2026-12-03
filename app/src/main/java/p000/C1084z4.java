package p000;

import android.content.ClipData;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import com.aadil.virtual.R;
import com.aadil.virtual.data.model.DeviceInfo;
import com.aadil.virtual.helper.NativeBridge;
import com.aadil.virtual.helper.RemoteLib;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingRegistrar;
import com.google.firebase.inappmessaging.display.FirebaseInAppMessagingDisplayRegistrar;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: z4 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1084z4 implements c60, OnSuccessListener, InterfaceC0057b4, tu0, InterfaceC1112zw, InterfaceC0813ru, ky0, Continuation, um2, ln2, OnCompleteListener, oq1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15246a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15247b;

    public /* synthetic */ C1084z4(ExecutorService executorService, kr2 kr2Var) {
        this.f15246a = 1;
        this.f15247b = executorService;
    }

    @Override // p000.c60
    /* JADX INFO: renamed from: a */
    public void mo918a(d12 d12Var) {
        switch (this.f15246a) {
            case 0:
                AtomicReference atomicReference = ((C0006a5) this.f15247b).f58c;
                if (d12Var.get() == null) {
                    atomicReference.set(null);
                    return;
                } else {
                    qm0.m6792b();
                    return;
                }
            case 1:
                d12Var.get().getClass();
                throw new ClassCastException();
            case 2:
                ((C0006a5) this.f15247b).f58c.set((b71) d12Var.get());
                return;
            case 11:
                synchronized (((im0) this.f15247b)) {
                    try {
                        if (d12Var.get() != null) {
                            throw new ClassCastException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                mm0 mm0Var = (mm0) this.f15247b;
                synchronized (mm0Var) {
                    mm0Var.f7917j = (b71) d12Var.get();
                    mm0Var.m5384U();
                    mm0Var.f7917j.mo980b(mm0Var.f7916i);
                    break;
                }
                return;
        }
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        int i = this.f15246a;
        Object obj2 = this.f15247b;
        switch (i) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                xm0 xm0Var = (xm0) obj2;
                gt2 gt2Var = (gt2) obj;
                C0058b5 c0058b5 = xm0Var.f14505c;
                if (c0058b5 != null) {
                    l41 l41Var = gt2Var.f4690a;
                    ur2 ur2Var = xm0Var.f14503a;
                    c0058b5.displayMessage(l41Var, new na0((k41) ur2Var.f12958a, (no2) ur2Var.f12959b, (ld2) ur2Var.f12960c, (d42) ur2Var.f12961d, (C1020xe) ur2Var.f12962e, (vn1) ur2Var.f12963f, (C0097c8) ur2Var.f12964m, l41Var, gt2Var.f4691b));
                }
                break;
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                C0899u4 c0899u4 = (C0899u4) obj2;
                c0899u4.getClass();
                HashSet hashSet = new HashSet();
                Iterator it = ((yj0) obj).m8869w().iterator();
                while (it.hasNext()) {
                    for (C0287dt c0287dt : ((C0023am) it.next()).m286z()) {
                        if (!TextUtils.isEmpty(c0287dt.m2385t().m9249u())) {
                            hashSet.add(c0287dt.m2385t().m9249u());
                        }
                    }
                }
                if (hashSet.size() > 50) {
                    zx0.m9301r();
                }
                hashSet.toString();
                zx0.m9300q();
                c0899u4.f12642c.m3945c(hashSet);
                break;
            default:
                C0616mr c0616mr = (C0616mr) obj2;
                yj0 yj0Var = (yj0) obj;
                z42 z42Var = (z42) c0616mr.f7994e;
                if (!c0616mr.f7991b) {
                    if (c0616mr.f7992c) {
                        int i2 = c0616mr.f7993d + 1;
                        c0616mr.f7993d = i2;
                        if (i2 >= 5) {
                            c0616mr.f7992c = false;
                            z42Var.m9064l("fresh_install", false);
                        }
                    }
                    Iterator it2 = yj0Var.m8869w().iterator();
                    while (it2.hasNext()) {
                        if (((C0023am) it2.next()).m283w()) {
                            c0616mr.f7991b = true;
                            z42Var.m9064l("test_device", true);
                            zx0.m9301r();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // p000.tu0, p000.ku0
    public Object apply(Object obj) {
        C0463il c0463il;
        boolean zM3959d;
        int i = this.f15246a;
        Object obj2 = this.f15247b;
        switch (i) {
            case 13:
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) obj2;
                C0980wb c0980wb = (C0980wb) obj;
                synchronized (firebaseFirestore.f2430i) {
                    w30 w30Var = firebaseFirestore.f2424c;
                    String str = firebaseFirestore.f2425d;
                    firebaseFirestore.f2429h.getClass();
                    firebaseFirestore.f2429h.getClass();
                    firebaseFirestore.f2429h.getClass();
                    c0463il = new C0463il(firebaseFirestore.f2423b, new x30(w30Var, str), firebaseFirestore.f2426e, firebaseFirestore.f2427f, c0980wb, firebaseFirestore.f2431j, (C0640ne) firebaseFirestore.f2422a.apply(firebaseFirestore.f2429h));
                    break;
                }
                return c0463il;
            case 26:
                zM3959d = ((i22) obj2).m3959d((kp1) obj);
                break;
            default:
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                zM3959d = !((n42) obj2).m5541a(AbstractC0694on.m6243i(kp1Var)).isEmpty();
                break;
        }
        return Boolean.valueOf(zM3959d);
    }

    @Override // p000.ln2
    /* JADX INFO: renamed from: b */
    public void mo4112b() {
        ((j61) this.f15247b).m4387W(true);
    }

    /* JADX INFO: renamed from: c */
    public C0991wm m9054c(if2 if2Var) {
        String str;
        C1028xm c1028xm = (C1028xm) this.f15247b;
        URL url = (URL) if2Var.f5507c;
        if (Log.isLoggable(ay0.m756n("CctTransportBackend"), 4)) {
            String.format("Making request to: %s", url);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c1028xm.f14502g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/5.0.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str2 = (String) if2Var.f5506b;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("Cookie", "NID=".concat(str2));
        }
        String str3 = (String) if2Var.f5509e;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str3);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    w73 w73Var = c1028xm.f14496a;
                    C0833sd c0833sd = (C0833sd) if2Var.f5508d;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    v91 v91Var = (v91) w73Var.f13766a;
                    z91 z91Var = new z91(bufferedWriter, v91Var.f13213a, v91Var.f13214b, v91Var.f13215c, v91Var.f13216d);
                    z91Var.m9089f(c0833sd);
                    z91Var.m9091h();
                    z91Var.f15321b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable(ay0.m756n("CctTransportBackend"), 4)) {
                        String.format("Status Code: %d", numValueOf);
                    }
                    ay0.m751h("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    ay0.m751h("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C0991wm(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L, null);
                    }
                    if (responseCode != 200) {
                        return new C0991wm(responseCode, null, 0L, null);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            long j = C0760qe.m6741a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f10879a;
                            String headerField = httpURLConnection.getHeaderField("Set-Cookie");
                            if (headerField == null) {
                                str = null;
                                break;
                            }
                            String[] strArrSplit = headerField.split(";");
                            int length = strArrSplit.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    str = null;
                                    break;
                                }
                                String[] strArrSplit2 = strArrSplit[i].trim().split("=", 2);
                                if (strArrSplit2.length == 2) {
                                    String str4 = strArrSplit2[0];
                                    str = strArrSplit2[1];
                                    if (str4.equals("NID")) {
                                        break;
                                    }
                                }
                                i++;
                            }
                            C0991wm c0991wm = new C0991wm(responseCode, null, j, str);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c0991wm;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (ConnectException e) {
            e = e;
            ay0.m753k(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new C0991wm(500, null, 0L, null);
        } catch (UnknownHostException e2) {
            e = e2;
            ay0.m753k(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new C0991wm(500, null, 0L, null);
        } catch (IOException e3) {
            e = e3;
            ay0.m753k(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new C0991wm(400, null, 0L, null);
        } catch (vf0 e4) {
            e = e4;
            ay0.m753k(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new C0991wm(400, null, 0L, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m9055d(w73 w73Var, int i, Bundle bundle) {
        InterfaceC0255cx w73Var2;
        C0976w7 c0976w7 = (C0976w7) this.f15247b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((w51) w73Var.f13766a).mo7201i();
                Parcelable parcelable = (Parcelable) ((w51) w73Var.f13766a).mo7199d();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        w51 w51Var = (w51) w73Var.f13766a;
        ClipData clipData = new ClipData(w51Var.mo7198c(), new ClipData.Item(w51Var.mo7200e()));
        if (i2 >= 31) {
            w73Var2 = new w73(clipData, 2);
        } else {
            C0291dx c0291dx = new C0291dx();
            c0291dx.f3213b = clipData;
            c0291dx.f3214c = 2;
            w73Var2 = c0291dx;
        }
        w73Var2.mo2056d(w51Var.mo7202j());
        w73Var2.setExtras(bundle);
        return fz2.m3209i(c0976w7, w73Var2.build()) == null;
    }

    @Override // p000.InterfaceC0057b4
    /* JADX INFO: renamed from: g */
    public void mo892g(Object obj) {
        s80 s80Var = (s80) this.f15247b;
        Uri uri = (Uri) obj;
        if (uri != null) {
            String absolutePath = null;
            if (Build.VERSION.SDK_INT >= 30 && Environment.isExternalStorageManager() && s80Var.f11868j0.length() > 0) {
                try {
                    String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
                    treeDocumentId.getClass();
                    String strM272a0 = al2.m272a0(treeDocumentId, ':');
                    String strSubstring = "";
                    int iM257L = al2.m257L(treeDocumentId, ':', 0, 6);
                    if (iM257L != -1) {
                        strSubstring = treeDocumentId.substring(iM257L + 1, treeDocumentId.length());
                    }
                    String strM276e0 = al2.m276e0(strSubstring, '/');
                    String absolutePath2 = strM272a0.equalsIgnoreCase("primary") ? Environment.getExternalStorageDirectory().getAbsolutePath() : "/storage/".concat(strM272a0);
                    if (strM276e0.length() != 0) {
                        absolutePath2 = absolutePath2 + "/" + strM276e0;
                    }
                    File file = new File(absolutePath2);
                    if (file.isDirectory()) {
                        absolutePath = file.getAbsolutePath();
                    }
                } catch (Throwable unused) {
                }
            }
            if (absolutePath != null) {
                e80 e80Var = e80.INSTANCE;
                Context contextM3841R = s80Var.m3841R();
                String str = s80Var.f11868j0;
                e80Var.getClass();
                str.getClass();
                contextM3841R.getApplicationContext().getSharedPreferences("dev_apps", 0).edit().putString("dir_".concat(str), absolutePath).apply();
            } else {
                Context contextM3841R2 = s80Var.m3841R();
                try {
                    contextM3841R2.getContentResolver().takePersistableUriPermission(uri, 1);
                } catch (Throwable unused2) {
                }
                e80 e80Var2 = e80.INSTANCE;
                String string = uri.toString();
                string.getClass();
                e80Var2.getClass();
                contextM3841R2.getApplicationContext().getSharedPreferences("dev_apps", 0).edit().putString("lib_folder", string).apply();
            }
            s80Var.m7223W();
        }
    }

    @Override // p000.ky0
    public Object get() {
        hb2 hb2Var;
        String str;
        C0309ee c0309ee;
        f51 f51Var;
        Map mapM4033F;
        hb2 hb2Var2;
        int i;
        if2 if2Var;
        int i2;
        HashMap map;
        int i3 = this.f15246a;
        Object obj = this.f15247b;
        switch (i3) {
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new C0873tf((ComponentCallbacks2C0115a) obj);
            default:
                C0851sv c0851sv = (C0851sv) obj;
                f51 f51Var2 = (f51) c0851sv.f12122d;
                hb2 hb2Var3 = (hb2) f51Var2.f3793b.f14350c;
                HashSet hashSet = new HashSet();
                int i4 = c0851sv.f12119a;
                int size = i4;
                while (size > 0) {
                    iw2.m4271v(hb2Var3.f4908h, "IndexManager not started", new Object[0]);
                    C0273de c0273de = (C0273de) hb2Var3.f4907g.peek();
                    String str2 = c0273de != null ? c0273de.f2955b : null;
                    if (str2 == null || hashSet.contains(str2)) {
                        return Integer.valueOf(i4 - size);
                    }
                    xx0.m8677e(1, "IndexBackfiller", "Processing collection: %s", str2);
                    hb2 hb2Var4 = (hb2) f51Var2.f3793b.f14350c;
                    if2 if2Var2 = (if2) ((f51) c0851sv.f12123e).f3793b.f14354g;
                    Collection collectionM3678e = hb2Var4.m3678e(str2);
                    iw2.m4271v(!collectionM3678e.isEmpty(), "minOffset was called for collection without indexes", new Object[0]);
                    C0309ee c0309eeM3674f = hb2.m3674f(collectionM3678e);
                    if2 if2Var3 = (if2) if2Var2.f5506b;
                    List listM3676c = ((hb2) if2Var3.f5508d).m3676c(str2);
                    ArrayList arrayList = new ArrayList(listM3676c.size());
                    Iterator it = listM3676c.iterator();
                    while (it.hasNext()) {
                        arrayList.add((v82) ((v82) it.next()).m7279d(str2));
                    }
                    if (arrayList.isEmpty()) {
                        mapM4033F = Collections.EMPTY_MAP;
                        f51Var = f51Var2;
                        hb2Var = hb2Var4;
                        str = "IndexBackfiller";
                        c0309ee = c0309eeM3674f;
                    } else if (arrayList.size() * 9 < 900) {
                        c0309ee = c0309eeM3674f;
                        str = "IndexBackfiller";
                        hb2Var = hb2Var4;
                        mapM4033F = if2Var3.m4033F(arrayList, c0309ee, size, null, null, null);
                        f51Var = f51Var2;
                    } else {
                        hb2Var = hb2Var4;
                        str = "IndexBackfiller";
                        c0309ee = c0309eeM3674f;
                        HashMap map2 = new HashMap();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            HashMap map3 = map2;
                            int i6 = i5 + 100;
                            map3.putAll(if2Var3.m4033F(arrayList.subList(i5, Math.min(arrayList.size(), i6)), c0309ee, size, null, null, null));
                            map2 = map3;
                            i5 = i6;
                            arrayList = arrayList;
                            f51Var2 = f51Var2;
                        }
                        f51Var = f51Var2;
                        HashMap map4 = map2;
                        ib0 ib0Var = C0309ee.f3467e;
                        SecureRandom secureRandom = jw2.f6436a;
                        if (map4.size() > size) {
                            ArrayList arrayList2 = new ArrayList(map4.entrySet());
                            Collections.sort(arrayList2, new pb0(ib0Var, 1));
                            map4 = new HashMap();
                            for (int i7 = 0; i7 < size; i7++) {
                                map4.put(((Map.Entry) arrayList2.get(i7)).getKey(), ((Map.Entry) arrayList2.get(i7)).getValue());
                            }
                        }
                        mapM4033F = map4;
                    }
                    if (size - mapM4033F.size() > 0) {
                        final s31 s31Var = (s31) if2Var2.f5508d;
                        int i8 = c0309ee.f3470c;
                        int size2 = size - mapM4033F.size();
                        s31Var.getClass();
                        final HashMap map5 = new HashMap();
                        final String[] strArr = new String[1];
                        hb2Var2 = hb2Var3;
                        final String[] strArr2 = new String[1];
                        final int[] iArr = new int[1];
                        final C1021xf c1021xf = new C1021xf();
                        ob2 ob2Var = (ob2) s31Var.f11801b;
                        s31 s31VarM5840g = ob2Var.m5840g("SELECT overlay_mutation, largest_batch_id, collection_path, document_id  FROM document_overlays WHERE uid = ? AND collection_group = ? AND largest_batch_id > ? ORDER BY largest_batch_id, collection_path, document_id LIMIT ?");
                        i = i4;
                        s31VarM5840g.m7203m((String) s31Var.f11803d, str2, Integer.valueOf(i8), Integer.valueOf(size2));
                        InterfaceC1075yw interfaceC1075yw = new InterfaceC1075yw() { // from class: ab2
                            @Override // p000.InterfaceC1075yw
                            public final void accept(Object obj2) {
                                Cursor cursor = (Cursor) obj2;
                                iArr[0] = cursor.getInt(1);
                                strArr[0] = cursor.getString(2);
                                strArr2[0] = cursor.getString(3);
                                s31Var.m7187O(c1021xf, map5, cursor);
                            }
                        };
                        map = map5;
                        s31VarM5840g.m7209t(interfaceC1075yw);
                        if (strArr[0] == null) {
                            if2Var = if2Var2;
                            i2 = 1;
                        } else {
                            s31 s31VarM5840g2 = ob2Var.m5840g("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_group = ? AND (collection_path > ? OR (collection_path = ? AND document_id > ?)) AND largest_batch_id = ?");
                            String str3 = (String) s31Var.f11803d;
                            String str4 = strArr[0];
                            if2Var = if2Var2;
                            i2 = 1;
                            s31VarM5840g2.m7203m(str3, str2, str4, str4, strArr2[0], Integer.valueOf(iArr[0]));
                            Cursor cursorM7194V = s31VarM5840g2.m7194V();
                            while (cursorM7194V.moveToNext()) {
                                try {
                                    s31Var.m7187O(c1021xf, map, cursorM7194V);
                                } catch (Throwable th) {
                                    if (cursorM7194V == null) {
                                        throw th;
                                    }
                                    try {
                                        cursorM7194V.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                        throw th;
                                    }
                                }
                            }
                            cursorM7194V.close();
                            c1021xf.m8540a();
                        }
                    } else {
                        hb2Var2 = hb2Var3;
                        i = i4;
                        if2Var = if2Var2;
                        i2 = 1;
                        map = new HashMap();
                    }
                    int iMax = -1;
                    for (C0834se c0834se : map.values()) {
                        if (!mapM4033F.containsKey(c0834se.f11933b.f8636a)) {
                            np1 np1Var = c0834se.f11933b;
                            jb0 jb0Var = np1Var.f8636a;
                            mapM4033F.put(jb0Var, np1Var instanceof fw1 ? ((if2) if2Var.f5506b).m4028A(jb0Var) : kp1.m4846f(jb0Var));
                        }
                        iMax = Math.max(iMax, c0834se.f11932a);
                    }
                    if2Var.m4056d0(map, mapM4033F.keySet());
                    af1 af1VarM181a = af1.m181a(iMax, if2Var.m4081t(mapM4033F, map, Collections.EMPTY_SET));
                    b41 b41Var = af1VarM181a.f232b;
                    hb2Var.m3681i(b41Var);
                    Iterator it2 = b41Var.iterator();
                    C0309ee c0309ee2 = c0309ee;
                    while (it2.hasNext()) {
                        C0309ee c0309eeM2680c = C0309ee.m2680c((kp1) ((Map.Entry) it2.next()).getValue());
                        if (c0309eeM2680c.compareTo(c0309ee2) > 0) {
                            c0309ee2 = c0309eeM2680c;
                        }
                    }
                    C0309ee c0309ee3 = new C0309ee(c0309ee2.f3468a, c0309ee2.f3469b, Math.max(af1VarM181a.f231a, c0309ee.f3470c));
                    xx0.m8677e(i2, str, "Updating offset: %s", c0309ee3);
                    iw2.m4271v(hb2Var.f4908h, "IndexManager not started", new Object[0]);
                    hb2Var.f4910j++;
                    for (C0273de c0273de2 : hb2Var.m3678e(str2)) {
                        C0273de c0273de3 = new C0273de(c0273de2.f2954a, c0273de2.f2955b, c0273de2.f2956c, new C0346fe(hb2Var.f4910j, c0309ee3));
                        ob2 ob2Var2 = hb2Var.f4901a;
                        Integer numValueOf = Integer.valueOf(c0273de2.f2954a);
                        String str5 = hb2Var.f4903c;
                        Long lValueOf = Long.valueOf(hb2Var.f4910j);
                        gi2 gi2Var = c0309ee3.f3468a;
                        ob2Var2.m5835b("REPLACE INTO index_state (index_id, uid,  sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id) VALUES(?, ?, ?, ?, ?, ?, ?)", numValueOf, str5, lValueOf, Long.valueOf(gi2Var.f4542a.f4184a), Integer.valueOf(gi2Var.f4542a.f4185b), mb1.m5304h(c0309ee3.f3469b.f6106a), Integer.valueOf(c0309ee3.f3470c));
                        hb2Var.m3680h(c0273de3);
                    }
                    size -= b41Var.size();
                    hashSet.add(str2);
                    hb2Var3 = hb2Var2;
                    c0851sv = c0851sv;
                    f51Var2 = f51Var;
                    i4 = i;
                }
                return Integer.valueOf(i4 - size);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) throws NoSuchAlgorithmException {
        String strM5071l;
        String string;
        Task taskM8726e;
        gr3 gr3Var;
        LoginActivity loginActivity = (LoginActivity) this.f15247b;
        int i = LoginActivity.f1818K;
        task.getClass();
        va3 va3Var = (!task.isSuccessful() || (gr3Var = (gr3) task.getResult()) == null) ? null : gr3Var.f4665a;
        if (!task.isSuccessful() || va3Var == null) {
            Exception exception = task.getException();
            nm0 nm0Var = exception instanceof nm0 ? (nm0) exception : null;
            String str = nm0Var != null ? nm0Var.f8534a : null;
            File file = C0661nz.f8742a;
            if (va3Var == null && task.isSuccessful()) {
                strM5071l = "Firebase sign-in returned no user";
            } else {
                String simpleName = exception != null ? exception.getClass().getSimpleName() : null;
                if (str == null) {
                    str = "-";
                }
                String message = exception != null ? exception.getMessage() : null;
                if (message == null) {
                    message = "";
                }
                strM5071l = li2.m5071l(li2.m5074o("Firebase sign-in failed: ", simpleName, " code=", str, " msg="), al2.m273b0(300, message), exception instanceof tn0 ? " (no internet)" : "");
            }
            C0661nz.m5742s(loginActivity, "GOOGLE SIGN-IN", strM5071l, exception);
            loginActivity.m1482v(loginActivity.getString(R.string.sign_in_failed));
            return;
        }
        yv2 yv2Var = yv2.INSTANCE;
        Context applicationContext = loginActivity.getApplicationContext();
        applicationContext.getClass();
        yv2Var.getClass();
        DeviceInfo.Companion companion = DeviceInfo.Companion;
        DeviceInfo deviceInfoCurrent = companion.current(applicationContext);
        String strUniqueId = companion.uniqueId(applicationContext);
        Pattern patternCompile = Pattern.compile("[.#$\\[\\]/]");
        patternCompile.getClass();
        strUniqueId.getClass();
        String strReplaceAll = patternCompile.matcher(strUniqueId).replaceAll("_");
        strReplaceAll.getClass();
        String strConcat = "devices/".concat(strReplaceAll);
        h83 h83Var = va3Var.f13240b;
        wv1 wv1Var = new wv1("uid", h83Var.f4863a);
        String str2 = h83Var.f4865c;
        if (str2 == null) {
            str2 = "";
        }
        wv1 wv1Var2 = new wv1("name", str2);
        String str3 = h83Var.f4868f;
        if (str3 == null) {
            str3 = "";
        }
        wv1 wv1Var3 = new wv1("email", str3);
        Uri uriM7962c = va3Var.m7962c();
        if (uriM7962c == null || (string = uriM7962c.toString()) == null) {
            string = "";
        }
        HashMap mapM7720Q = ui1.m7720Q(wv1Var, wv1Var2, wv1Var3, new wv1("pp", string), new wv1(strConcat.concat("/model"), deviceInfoCurrent.getModel()), new wv1(strConcat.concat("/buildName"), deviceInfoCurrent.getBuildName()), new wv1(strConcat.concat("/apiLevel"), Integer.valueOf(deviceInfoCurrent.getApiLevel())), new wv1(strConcat.concat("/release"), deviceInfoCurrent.getRelease()), new wv1(strConcat.concat("/fingerprint"), deviceInfoCurrent.getFingerprint()), new wv1(strConcat.concat("/uniqueDeviceId"), deviceInfoCurrent.getUniqueDeviceId()), new wv1(strConcat.concat("/lastLogin"), cf2.f1683a));
        c40 c40Var = c40.INSTANCE;
        String str4 = va3Var.f13240b.f4863a;
        str4.getClass();
        c40Var.getClass();
        y30 y30VarM1291b = c40.m1291b(4, str4);
        if (y30VarM1291b != null) {
            Object objM2880f = f10.m2880f(mapM7720Q);
            mb1.m5311s(objM2880f instanceof Map);
            Map map = (Map) objM2880f;
            iw1 iw1Var = y30VarM1291b.f14709b;
            Pattern pattern = ex2.f3692a;
            TreeMap treeMap = new TreeMap();
            for (Map.Entry entry : map.entrySet()) {
                iw1 iw1Var2 = new iw1((String) entry.getKey());
                Object value = entry.getValue();
                new yl1(iw1Var.m4222q(iw1Var2)).m8892g(value);
                String str5 = !iw1Var2.isEmpty() ? iw1Var2.m4225u().f15063a : "";
                if (str5.equals(".sv") || str5.equals(".value")) {
                    throw new v30("Path '" + iw1Var2 + "' contains disallowed child name: " + str5);
                }
                rr1 rr1VarM2062C = str5.equals(".priority") ? cy0.m2062C(iw1Var2, value) : k61.m4667a(value, jf0.f6169e);
                ex2.m2856c(value);
                treeMap.put(iw1Var2, rr1VarM2062C);
            }
            iw1 iw1Var3 = null;
            for (iw1 iw1Var4 : treeMap.keySet()) {
                mb1.m5311s(iw1Var3 == null || iw1Var3.compareTo(iw1Var4) < 0);
                if (iw1Var3 != null && iw1Var3.m4224t(iw1Var4)) {
                    throw new v30("Path '" + iw1Var3 + "' is an ancestor of '" + iw1Var4 + "' in an update.");
                }
                iw1Var3 = iw1Var4;
            }
            C0363fv c0363fvM3159u = C0363fv.m3159u(treeMap);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            mw2 mw2Var = new mw2(taskCompletionSource);
            Task task2 = taskCompletionSource.getTask();
            y30VarM1291b.f14708a.m4996l(new RunnableC0707p(y30VarM1291b, c0363fvM3159u, new xv1(task2, mw2Var), map, 2));
            if (task2 != null) {
                task2.addOnFailureListener(new pt1(29));
            }
        }
        String str6 = va3Var.f13240b.f4868f;
        if (str6 != null) {
            if (al2.m260O(str6)) {
                str6 = null;
            }
            if (str6 != null) {
                c40 c40Var2 = c40.INSTANCE;
                yv2.INSTANCE.getClass();
                String lowerCase = al2.m275d0(str6).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String strReplace = lowerCase.replace('.', ',');
                strReplace.getClass();
                Pattern patternCompile2 = Pattern.compile("[#$\\[\\]/]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(strReplace).replaceAll("_");
                strReplaceAll2.getClass();
                c40Var2.getClass();
                y30 y30VarM1291b2 = c40.m1291b(5, strReplaceAll2);
                if (y30VarM1291b2 != null && (taskM8726e = y30VarM1291b2.m8726e(va3Var.f13240b.f4863a)) != null) {
                    taskM8726e.addOnFailureListener(new xv2());
                }
            }
        }
        if (loginActivity.getIntent().getIntExtra("mode", 0) == 1 && RemoteLib.INSTANCE.getLoadedAtStart()) {
            loginActivity.setResult(-1);
            loginActivity.finish();
        } else {
            if (loginActivity.getIntent().getIntExtra("mode", 0) != 1) {
                loginActivity.f1821I = false;
                loginActivity.m1483w();
                return;
            }
            loginActivity.f1821I = false;
            String string2 = loginActivity.getString(R.string.loading_app);
            string2.getClass();
            loginActivity.m1480t(string2);
            loginActivity.m1477q(MainActivity.class);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i = this.f15246a;
        Object obj2 = this.f15247b;
        switch (i) {
            case 4:
                ((C0330ez) obj2).invoke(obj);
                break;
            case 5:
                ((f11) obj2).invoke(obj);
                break;
            case 6:
                ((f11) obj2).invoke(obj);
                break;
            case 7:
                ((s00) obj2).invoke(obj);
                break;
            case 8:
                ((u00) obj2).invoke(obj);
                break;
            case 9:
                ((w00) obj2).invoke(obj);
                break;
            default:
                ((lv0) obj2).invoke(obj);
                break;
        }
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        int i = this.f15246a;
        Object obj = this.f15247b;
        switch (i) {
            case 15:
                return ((FirebaseInAppMessagingDisplayRegistrar) obj).buildFirebaseInAppMessagingUI(c0865t7);
            default:
                return ((FirebaseInAppMessagingRegistrar) obj).providesFirebaseInAppMessaging(c0865t7);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws IOException {
        Exception exception;
        int i = this.f15246a;
        Object obj = this.f15247b;
        switch (i) {
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                ry0 ry0Var = (ry0) obj;
                ry0Var.getClass();
                if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
                    return task;
                }
                Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
                ((ln0) ((mn0) ry0Var.f11744d)).f7353c.m2846s().delete();
                return ry0Var.m7146e();
            default:
                ((C0865t7) obj).getClass();
                Bundle bundle = (Bundle) task.getResult(IOException.class);
                if (bundle == null) {
                    qm0.m6795e("SERVICE_NOT_AVAILABLE");
                    return null;
                }
                String string = bundle.getString("registration_id");
                if (string != null || (string = bundle.getString("unregistered")) != null) {
                    return string;
                }
                String string2 = bundle.getString("error");
                if ("RST".equals(string2)) {
                    qm0.m6795e("INSTANCE_ID_RESET");
                    return null;
                }
                if (string2 != null) {
                    qm0.m6795e(string2);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                qm0.m6795e("SERVICE_NOT_AVAILABLE");
                return null;
        }
    }

    public /* synthetic */ C1084z4(Object obj, int i) {
        this.f15246a = i;
        this.f15247b = obj;
    }
}
