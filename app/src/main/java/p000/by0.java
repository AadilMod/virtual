package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes.dex */
public abstract class by0 {

    /* JADX INFO: renamed from: a */
    public static final Object[] f1483a = new Object[0];

    /* JADX INFO: renamed from: b */
    public static final char[] f1484b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: c */
    public static final ji3 f1485c = new ji3("NONE", 5);

    /* JADX INFO: renamed from: d */
    public static final ji3 f1486d = new ji3("PENDING", 5);

    /* JADX INFO: renamed from: e */
    public static final rj0 f1487e;

    /* JADX INFO: renamed from: f */
    public static final rj0[] f1488f;

    /* JADX INFO: renamed from: g */
    public static volatile boolean f1489g = false;

    /* JADX INFO: renamed from: h */
    public static boolean f1490h = true;

    static {
        rj0 rj0Var = new rj0("register", -1, 1L, true);
        f1487e = rj0Var;
        f1488f = new rj0[]{rj0Var, new rj0("unregister", -1, 1L, true)};
    }

    /* JADX INFO: renamed from: A */
    public static oq2 m1226A(String str, tt0 tt0Var, int i) {
        boolean z = (i & 2) == 0;
        oq2 oq2Var = new oq2(tt0Var);
        if (z) {
            oq2Var.setDaemon(true);
        }
        oq2Var.setName(str);
        oq2Var.start();
        return oq2Var;
    }

    /* JADX INFO: renamed from: B */
    public static final Object[] m1227B(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArrCopyOf, i2);
                    }
                    i = i2;
                }
            }
        }
        return f1483a;
    }

    /* JADX INFO: renamed from: C */
    public static final Object[] m1228C(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: D */
    public static byte[] m1229D(C0728pk c0728pk) throws IOException {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i = 0;
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i2 = 0;
            while (i2 < iMin2) {
                int i3 = c0728pk.read(bArr, i2, iMin2 - i2);
                if (i3 == -1) {
                    return m1243h(arrayDeque, i);
                }
                i2 += i3;
                i += i3;
            }
            long j = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            if (j > 2147483647L) {
                iMin = Integer.MAX_VALUE;
            } else {
                iMin = j < -2147483648L ? Integer.MIN_VALUE : (int) j;
            }
        }
        if (c0728pk.read() == -1) {
            return m1243h(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* JADX INFO: renamed from: E */
    public static Object m1230E(Object obj) {
        if (obj instanceof JSONObject) {
            return m1231F((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            if (obj.equals(JSONObject.NULL)) {
                return null;
            }
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(m1230E(jSONArray.get(i)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    public static HashMap m1231F(JSONObject jSONObject) {
        HashMap map = new HashMap(jSONObject.length());
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m1230E(jSONObject.get(next)));
        }
        return map;
    }

    /* JADX INFO: renamed from: G */
    public static final au2 m1232G(InterfaceC0659nx interfaceC0659nx, InterfaceC1113zx interfaceC1113zx, Object obj) {
        au2 au2Var = null;
        if ((interfaceC0659nx instanceof InterfaceC0512jy) && interfaceC1113zx.get(bu2.f1454a) != null) {
            InterfaceC0512jy callerFrame = (InterfaceC0512jy) interfaceC0659nx;
            while (!(callerFrame instanceof ga0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof au2) {
                    au2Var = (au2) callerFrame;
                    break;
                }
            }
            if (au2Var != null) {
                au2Var.m738a0(interfaceC1113zx, obj);
            }
        }
        return au2Var;
    }

    /* JADX INFO: renamed from: H */
    public static byte[] m1233H(byte[]... bArr) {
        int i = 0;
        int length = 0;
        while (true) {
            if (i >= bArr.length) {
                break;
            }
            length += bArr[i].length;
            i++;
        }
        byte[] bArr2 = new byte[length];
        int i2 = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i2, length2);
            i2 += length2;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: I */
    public static void m1234I(String str, bc3 bc3Var, fc3 fc3Var, cc3 cc3Var, ya3 ya3Var) {
        try {
            do0.m2306i(bc3Var);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoOutput(true);
            byte[] bytes = bc3Var.zza().getBytes(Charset.defaultCharset());
            int length = bytes.length;
            httpURLConnection.setFixedLengthStreamingMode(length);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(60000);
            ya3Var.m8780c(httpURLConnection);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream(), length);
            try {
                bufferedOutputStream.write(bytes, 0, length);
                bufferedOutputStream.close();
                m1235J(httpURLConnection, fc3Var, cc3Var);
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            fc3Var.zza("TIMEOUT");
        } catch (IOException e) {
            e = e;
            fc3Var.zza(e.getMessage());
        } catch (NullPointerException e2) {
            e = e2;
            fc3Var.zza(e.getMessage());
        } catch (UnknownHostException unused2) {
            fc3Var.zza("<<Network Error>>");
        } catch (JSONException e3) {
            e = e3;
            fc3Var.zza(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m1235J(HttpURLConnection httpURLConnection, fc3 fc3Var, cc3 cc3Var) {
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                boolean z = false;
                InputStream inputStream = responseCode >= 200 && responseCode < 300 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
                String string = sb.toString();
                if (responseCode >= 200 && responseCode < 300) {
                    z = true;
                }
                if (z) {
                    try {
                        fc3Var.mo821l(cc3Var.zza(string));
                    } catch (Exception e) {
                        throw new ib3("Json conversion failed! ".concat(String.valueOf(e.getMessage())), e);
                    }
                } else {
                    fc3Var.zza(zx0.m9284F(string));
                }
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        } catch (ib3 e2) {
            e = e2;
            fc3Var.zza(e.getMessage());
        } catch (SocketTimeoutException unused) {
            fc3Var.zza("TIMEOUT");
        } catch (IOException e3) {
            e = e3;
            fc3Var.zza(e.getMessage());
        }
        httpURLConnection.disconnect();
    }

    /* JADX INFO: renamed from: a */
    public static zl0 m1236a(zl0 zl0Var) {
        m1239d(zl0Var);
        if (zl0Var instanceof lk0) {
            return zl0Var;
        }
        C1073yu c1073yu = (C1073yu) zl0Var;
        ArrayList arrayList = c1073yu.f15127a;
        int i = c1073yu.f15128b;
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        if (listUnmodifiableList.size() == 1) {
            return m1236a((zl0) listUnmodifiableList.get(0));
        }
        ArrayList arrayList2 = c1073yu.f15127a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (((zl0) obj) instanceof C1073yu) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it = listUnmodifiableList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(m1236a((zl0) it.next()));
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    zl0 zl0Var2 = (zl0) obj2;
                    if (zl0Var2 instanceof lk0) {
                        arrayList4.add(zl0Var2);
                    } else if (zl0Var2 instanceof C1073yu) {
                        C1073yu c1073yu2 = (C1073yu) zl0Var2;
                        if (li2.m5061b(c1073yu2.f15128b, i)) {
                            arrayList4.addAll(Collections.unmodifiableList(c1073yu2.f15127a));
                        } else {
                            arrayList4.add(c1073yu2);
                        }
                    }
                }
                return arrayList4.size() == 1 ? (zl0) arrayList4.get(0) : new C1073yu(i, arrayList4);
            }
        }
        return c1073yu;
    }

    /* JADX INFO: renamed from: b */
    public static C1073yu m1237b(lk0 lk0Var, C1073yu c1073yu) {
        boolean zM8944e = c1073yu.m8944e();
        ArrayList arrayList = c1073yu.f15127a;
        if (zM8944e) {
            List listSingletonList = Collections.singletonList(lk0Var);
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.addAll(listSingletonList);
            return new C1073yu(c1073yu.f15128b, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = Collections.unmodifiableList(arrayList).iterator();
        while (it.hasNext()) {
            arrayList3.add(m1238c(lk0Var, (zl0) it.next()));
        }
        return new C1073yu(2, arrayList3);
    }

    /* JADX INFO: renamed from: c */
    public static zl0 m1238c(zl0 zl0Var, zl0 zl0Var2) {
        C1073yu c1073yu;
        C1073yu c1073yuM1237b;
        m1239d(zl0Var);
        m1239d(zl0Var2);
        boolean z = zl0Var instanceof lk0;
        if (z && (zl0Var2 instanceof lk0)) {
            c1073yuM1237b = new C1073yu(1, Arrays.asList((lk0) zl0Var, (lk0) zl0Var2));
        } else if (z && (zl0Var2 instanceof C1073yu)) {
            c1073yuM1237b = m1237b((lk0) zl0Var, (C1073yu) zl0Var2);
        } else if ((zl0Var instanceof C1073yu) && (zl0Var2 instanceof lk0)) {
            c1073yuM1237b = m1237b((lk0) zl0Var2, (C1073yu) zl0Var);
        } else {
            C1073yu c1073yu2 = (C1073yu) zl0Var;
            C1073yu c1073yu3 = (C1073yu) zl0Var2;
            ArrayList arrayList = c1073yu2.f15127a;
            int i = c1073yu2.f15128b;
            iw2.m4271v((Collections.unmodifiableList(arrayList).isEmpty() || Collections.unmodifiableList(c1073yu3.f15127a).isEmpty()) ? false : true, "Found an empty composite filter", new Object[0]);
            if (c1073yu2.m8944e() && c1073yu3.m8944e()) {
                List listUnmodifiableList = Collections.unmodifiableList(c1073yu3.f15127a);
                ArrayList arrayList2 = new ArrayList(c1073yu2.f15127a);
                arrayList2.addAll(listUnmodifiableList);
                c1073yu = new C1073yu(i, arrayList2);
            } else {
                C1073yu c1073yu4 = i == 2 ? c1073yu2 : c1073yu3;
                if (i == 2) {
                    c1073yu2 = c1073yu3;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = Collections.unmodifiableList(c1073yu4.f15127a).iterator();
                while (it.hasNext()) {
                    arrayList3.add(m1238c((zl0) it.next(), c1073yu2));
                }
                c1073yu = new C1073yu(2, arrayList3);
            }
            c1073yuM1237b = c1073yu;
        }
        return m1236a(c1073yuM1237b);
    }

    /* JADX INFO: renamed from: d */
    public static void m1239d(zl0 zl0Var) {
        iw2.m4271v((zl0Var instanceof lk0) || (zl0Var instanceof C1073yu), "Only field filters and composite filters are accepted.", new Object[0]);
    }

    /* JADX INFO: renamed from: e */
    public static String m1240e(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i = 0; i < length; i++) {
            int i2 = (bArr[i] & 240) >>> 4;
            char[] cArr = f1484b;
            sb.append(cArr[i2]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m1241f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX INFO: renamed from: g */
    public static int m1242g(Context context, String str) {
        if (str == null) {
            C0933v1.m7865l("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new ns1(context).f8673a.areNotificationsEnabled() ? 0 : -1;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m1243h(ArrayDeque arrayDeque, int i) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: i */
    public static zl0 m1244i(zl0 zl0Var) {
        m1239d(zl0Var);
        if (zl0Var instanceof lk0) {
            return zl0Var;
        }
        C1073yu c1073yu = (C1073yu) zl0Var;
        if (Collections.unmodifiableList(c1073yu.f15127a).size() == 1) {
            return m1244i((zl0) zl0Var.mo5093b().get(0));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableList(c1073yu.f15127a).iterator();
        while (it.hasNext()) {
            arrayList.add(m1244i((zl0) it.next()));
        }
        zl0 zl0VarM1236a = m1236a(new C1073yu(c1073yu.f15128b, arrayList));
        if (m1253r(zl0VarM1236a)) {
            return zl0VarM1236a;
        }
        iw2.m4271v(zl0VarM1236a instanceof C1073yu, "field filters are already in DNF form.", new Object[0]);
        C1073yu c1073yu2 = (C1073yu) zl0VarM1236a;
        boolean zM8944e = c1073yu2.m8944e();
        ArrayList arrayList2 = c1073yu2.f15127a;
        iw2.m4271v(zM8944e, "Disjunction of filters all of which are already in DNF form is itself in DNF form.", new Object[0]);
        iw2.m4271v(Collections.unmodifiableList(arrayList2).size() > 1, "Single-filter composite filters are already in DNF form.", new Object[0]);
        zl0 zl0VarM1238c = (zl0) Collections.unmodifiableList(arrayList2).get(0);
        for (int i = 1; i < Collections.unmodifiableList(arrayList2).size(); i++) {
            zl0VarM1238c = m1238c(zl0VarM1238c, (zl0) Collections.unmodifiableList(arrayList2).get(i));
        }
        return zl0VarM1238c;
    }

    /* JADX INFO: renamed from: j */
    public static zl0 m1245j(zl0 zl0Var) {
        m1239d(zl0Var);
        ArrayList arrayList = new ArrayList();
        if (!(zl0Var instanceof lk0)) {
            C1073yu c1073yu = (C1073yu) zl0Var;
            Iterator it = Collections.unmodifiableList(c1073yu.f15127a).iterator();
            while (it.hasNext()) {
                arrayList.add(m1245j((zl0) it.next()));
            }
            return new C1073yu(c1073yu.f15128b, arrayList);
        }
        if (!(zl0Var instanceof w41)) {
            return zl0Var;
        }
        w41 w41Var = (w41) zl0Var;
        Iterator it2 = w41Var.f7317b.m3547G().mo2206a().iterator();
        while (it2.hasNext()) {
            arrayList.add(lk0.m5091e(w41Var.f7318c, kk0.EQUAL, (gx2) it2.next()));
        }
        return new C1073yu(2, arrayList);
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC1113zx m1246k(InterfaceC1113zx interfaceC1113zx, InterfaceC1113zx interfaceC1113zx2, boolean z) {
        Boolean bool = Boolean.FALSE;
        int i = 4;
        boolean zBooleanValue = ((Boolean) interfaceC1113zx.fold(bool, new C0453ia(i))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC1113zx2.fold(bool, new C0453ia(i))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return interfaceC1113zx.plus(interfaceC1113zx2);
        }
        C0453ia c0453ia = new C0453ia(5);
        ef0 ef0Var = ef0.f3479a;
        InterfaceC1113zx interfaceC1113zx3 = (InterfaceC1113zx) interfaceC1113zx.fold(ef0Var, c0453ia);
        Object objFold = interfaceC1113zx2;
        if (zBooleanValue2) {
            objFold = interfaceC1113zx2.fold(ef0Var, new C0453ia(6));
        }
        return interfaceC1113zx3.plus((InterfaceC1113zx) objFold);
    }

    /* JADX INFO: renamed from: l */
    public static final so0 m1247l(pj2 pj2Var, InterfaceC1113zx interfaceC1113zx, int i, EnumC0839sj enumC0839sj) {
        return ((((i < 0 || i >= 2) && i != -2) || enumC0839sj != EnumC0839sj.f11981b) && !((i == 0 || i == -3) && enumC0839sj == EnumC0839sj.f11980a)) ? new C0649nn(pj2Var, interfaceC1113zx, i, enumC0839sj) : pj2Var;
    }

    /* JADX INFO: renamed from: m */
    public static ColorStateList m1248m(Context context, int i) {
        ColorStateList colorStateListM8035a;
        ColorStateList colorStateList;
        x82 x82Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        y82 y82Var = new y82(resources, theme);
        synchronized (z82.f15311c) {
            try {
                SparseArray sparseArray = (SparseArray) z82.f15310b.get(y82Var);
                colorStateListM8035a = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (x82Var = (x82) sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else {
                    if (x82Var.f14283b.equals(resources.getConfiguration())) {
                        if (theme != null || x82Var.f14284c != 0) {
                            if (theme == null || x82Var.f14284c != theme.hashCode()) {
                            }
                        }
                        colorStateList = x82Var.f14282a;
                    }
                    sparseArray.remove(i);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = z82.f15309a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListM8035a = AbstractC0960vs.m8035a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateListM8035a == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (z82.f15311c) {
            try {
                WeakHashMap weakHashMap = z82.f15310b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(y82Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(y82Var, sparseArray2);
                }
                sparseArray2.append(i, new x82(colorStateListM8035a, y82Var.f14790a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListM8035a;
    }

    /* JADX INFO: renamed from: n */
    public static float m1249n(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return pd0.m6454b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: o */
    public static Intent m1250o(AbstractActivityC1012x6 abstractActivityC1012x6) {
        Intent parentActivityIntent = abstractActivityC1012x6.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strM1252q = m1252q(abstractActivityC1012x6, abstractActivityC1012x6.getComponentName());
            if (strM1252q == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(abstractActivityC1012x6, strM1252q);
            try {
                return m1252q(abstractActivityC1012x6, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strM1252q + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: p */
    public static Intent m1251p(AbstractActivityC1012x6 abstractActivityC1012x6, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM1252q = m1252q(abstractActivityC1012x6, componentName);
        if (strM1252q == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM1252q);
        return m1252q(abstractActivityC1012x6, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* JADX INFO: renamed from: q */
    public static String m1252q(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m1253r(zl0 zl0Var) {
        Object obj;
        if (zl0Var instanceof lk0) {
            return true;
        }
        boolean z = zl0Var instanceof C1073yu;
        if (z) {
            C1073yu c1073yu = (C1073yu) zl0Var;
            ArrayList arrayList = c1073yu.f15127a;
            int size = arrayList.size();
            int i = 0;
            do {
                if (i >= size) {
                    if (!c1073yu.m8944e()) {
                        break;
                    }
                    return true;
                }
                obj = arrayList.get(i);
                i++;
            } while (!(((zl0) obj) instanceof C1073yu));
        }
        if (z) {
            C1073yu c1073yu2 = (C1073yu) zl0Var;
            if (c1073yu2.f15128b == 2) {
                for (zl0 zl0Var2 : Collections.unmodifiableList(c1073yu2.f15127a)) {
                    if (!(zl0Var2 instanceof lk0)) {
                        if (zl0Var2 instanceof C1073yu) {
                            C1073yu c1073yu3 = (C1073yu) zl0Var2;
                            ArrayList arrayList2 = c1073yu3.f15127a;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                if (((zl0) obj2) instanceof C1073yu) {
                                }
                            }
                            if (c1073yu3.m8944e()) {
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static final InterfaceC1113zx m1254s(InterfaceC0440hy interfaceC0440hy, InterfaceC1113zx interfaceC1113zx) {
        InterfaceC1113zx interfaceC1113zxM1246k = m1246k(interfaceC0440hy.mo3907b(), interfaceC1113zx, true);
        q50 q50Var = ja0.f6084a;
        return (interfaceC1113zxM1246k == q50Var || interfaceC1113zxM1246k.get(vg3.f13363b) != null) ? interfaceC1113zxM1246k : interfaceC1113zxM1246k.plus(q50Var);
    }

    /* JADX INFO: renamed from: t */
    public static float m1255t(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return pd0.m6455c(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    /* JADX INFO: renamed from: u */
    public static HashMap m1256u(String str) throws IOException {
        try {
            return m1231F(new JSONObject(str));
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m1257x(Object obj) throws IOException {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof String) {
            return JSONObject.quote((String) obj);
        }
        if (obj instanceof Number) {
            try {
                return JSONObject.numberToString((Number) obj);
            } catch (JSONException e) {
                throw new IOException("Could not serialize number", e);
            }
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? "true" : "false";
        }
        try {
            JSONStringer jSONStringer = new JSONStringer();
            m1258y(obj, jSONStringer);
            return jSONStringer.toString();
        } catch (JSONException e2) {
            throw new IOException("Failed to serialize JSON", e2);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m1258y(Object obj, JSONStringer jSONStringer) throws JSONException {
        if (obj instanceof Map) {
            jSONStringer.object();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONStringer.key((String) entry.getKey());
                m1258y(entry.getValue(), jSONStringer);
            }
            jSONStringer.endObject();
            return;
        }
        if (!(obj instanceof Collection)) {
            jSONStringer.value(obj);
            return;
        }
        jSONStringer.array();
        Iterator it = ((Collection) obj).iterator();
        while (it.hasNext()) {
            m1258y(it.next(), jSONStringer);
        }
        jSONStringer.endArray();
    }

    /* JADX INFO: renamed from: z */
    public static void m1259z(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            kz2.m4910b(viewGroup, z);
        } else if (f1490h) {
            try {
                kz2.m4910b(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                f1490h = false;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public abstract boolean mo1260v(ze2 ze2Var);

    /* JADX INFO: renamed from: w */
    public abstract void mo1261w(ze2 ze2Var);
}
