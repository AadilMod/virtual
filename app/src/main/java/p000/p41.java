package p000;

import android.view.View;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p41 implements InterfaceC1112zw, InterfaceC1008x2, ku0, vy1, vm2, eu1, InterfaceC0057b4, nq1, ks2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10138a;

    public /* synthetic */ p41(int i) {
        this.f10138a = i;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6402a() {
        throw new C0961vt(5);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6403b(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + obj);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m6404c(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m6405d(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m6406e(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m6407f(String str, long j, Object obj, int i, Object obj2) {
        throw new IllegalArgumentException(str + j + obj + i + obj2);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m6408h(String str, long j, Object obj, long j2) throws IOException {
        throw new IOException(str + j + obj + j2);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m6409i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m6410j(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m6411k() {
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m6412l(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m6413m(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        switch (this.f10138a) {
            case 0:
                zx0.m9302s("Service fetch error: " + ((Throwable) obj).getMessage());
                break;
            case 1:
            case 3:
            case 5:
            default:
                zx0.m9302s("Impressions store read fail: " + ((Throwable) obj).getMessage());
                break;
            case 2:
                zx0.m9302s("Cache write error: " + ((Throwable) obj).getMessage());
                break;
            case 4:
                zx0.m9302s("Impression store read fail: " + ((Throwable) obj).getMessage());
                break;
            case 6:
                zx0.m9300q();
                break;
            case 7:
                zx0.m9302s("Cache read error: " + ((Throwable) obj).getMessage());
                break;
        }
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        switch (this.f10138a) {
            case 3:
                return C0618mt.f8013a;
            case 8:
                C0023am c0023am = (C0023am) obj;
                int iM5079t = li2.m5079t(c0023am.m280t().m7056x());
                if (iM5079t == 0 || iM5079t == 1 || iM5079t == 2 || iM5079t == 3) {
                    return xj1.m8563a(c0023am);
                }
                zx0.m9300q();
                return dk1.f3026a;
            default:
                zm1 zm1Var = (zm1) obj;
                zm1Var.getClass();
                s31 s31Var = k02.f6469a;
                s31Var.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    s31Var.m7207r(zm1Var, byteArrayOutputStream);
                    break;
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
        }
    }

    @Override // p000.InterfaceC0057b4
    /* JADX INFO: renamed from: g */
    public void mo892g(Object obj) {
        ((Boolean) obj).booleanValue();
        int i = MainActivity.f1823M;
    }

    @Override // p000.vm2
    public Object get() {
        switch (this.f10138a) {
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                Logger logger = ve1.f13341c;
                ArrayList arrayList = new ArrayList();
                try {
                    boolean z = tx1.f12562b;
                    arrayList.add(tx1.class);
                    break;
                } catch (ClassNotFoundException e) {
                    logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e);
                }
                try {
                    int i = be2.f1255b;
                    arrayList.add(be2.class);
                    break;
                } catch (ClassNotFoundException e2) {
                    logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e2);
                }
                return Collections.unmodifiableList(arrayList);
            case 23:
                Logger logger2 = wh1.f13886c;
                ArrayList arrayList2 = new ArrayList();
                try {
                    arrayList2.add(ot1.class);
                    break;
                } catch (ClassNotFoundException e3) {
                    logger2.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e3);
                }
                try {
                    arrayList2.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
                    break;
                } catch (ClassNotFoundException e4) {
                    logger2.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e4);
                }
                try {
                    arrayList2.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
                    break;
                } catch (ClassNotFoundException e5) {
                    logger2.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e5);
                }
                return Collections.unmodifiableList(arrayList2);
            default:
                Logger logger3 = xp1.f14536d;
                ArrayList arrayList3 = new ArrayList();
                try {
                    boolean z2 = ab0.f152a;
                    arrayList3.add(ab0.class);
                    break;
                } catch (ClassNotFoundException e6) {
                    logger3.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e6);
                }
                try {
                    arrayList3.add(Class.forName("io.grpc.binder.internal.IntentNameResolverProvider"));
                    break;
                } catch (ClassNotFoundException e7) {
                    logger3.log(Level.FINE, "Unable to find IntentNameResolverProvider", (Throwable) e7);
                }
                return Collections.unmodifiableList(arrayList3);
        }
    }

    @Override // p000.eu1
    /* JADX INFO: renamed from: r */
    public y23 mo2816r(View view, y23 y23Var) {
        switch (this.f10138a) {
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                int i = LoginActivity.f1818K;
                view.getClass();
                a61 a61VarMo5527h = y23Var.f14701a.mo5527h(519);
                a61VarMo5527h.getClass();
                view.setPadding(a61VarMo5527h.f76a, a61VarMo5527h.f77b, a61VarMo5527h.f78c, a61VarMo5527h.f79d);
                break;
            default:
                int i2 = MainActivity.f1823M;
                view.getClass();
                a61 a61VarMo5527h2 = y23Var.f14701a.mo5527h(647);
                a61VarMo5527h2.getClass();
                view.setPadding(a61VarMo5527h2.f76a, a61VarMo5527h2.f77b, a61VarMo5527h2.f78c, 0);
                break;
        }
        return y23Var;
    }

    @Override // p000.InterfaceC1008x2
    public void run() {
        zx0.m9300q();
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        return !((Boolean) obj).booleanValue();
    }
}
