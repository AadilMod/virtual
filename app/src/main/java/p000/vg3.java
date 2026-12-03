package p000;

import android.graphics.Bitmap;
import com.aadil.virtual.helper.NativeBridge;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class vg3 implements InterfaceC1076yx, InterfaceC0813ru, InterfaceC0533ki, InterfaceC0315ek, InterfaceC0989wk, InterfaceC1110zu, vq2, s90, bj0, ku0, InterfaceC1112zw, ng2, k71 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ vg3 f13363b = new vg3(1);

    /* JADX INFO: renamed from: c */
    public static final vg3 f13364c = new vg3(2);

    /* JADX INFO: renamed from: d */
    public static final vg3 f13365d = new vg3(3);

    /* JADX INFO: renamed from: e */
    public static final vg3 f13366e = new vg3(4);

    /* JADX INFO: renamed from: f */
    public static final vg3 f13367f = new vg3(5);

    /* JADX INFO: renamed from: m */
    public static final vg3 f13368m = new vg3(7);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13369a;

    public vg3(qm0 qm0Var) {
        this.f13369a = 22;
    }

    /* JADX INFO: renamed from: s */
    public static ji0 m7984s() {
        ji0 ji0Var = new ji0();
        ji0Var.f6192a = new Random();
        ji0Var.f6193b = 120000000000L;
        ji0Var.f6194c = 1.6d;
        ji0Var.f6195d = 0.2d;
        ji0Var.f6196e = 1000000000L;
        return ji0Var;
    }

    /* JADX INFO: renamed from: t */
    public static ku2 m7985t(Object obj) {
        kw0 kw0Var = (kw0) obj;
        ku2 ku2Var = kw0Var.unknownFields;
        if (ku2Var != ku2.f6956f) {
            return ku2Var;
        }
        ku2 ku2VarM4872c = ku2.m4872c();
        kw0Var.unknownFields = ku2VarM4872c;
        return ku2VarM4872c;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m7986u(int i, C0250cs c0250cs, Object obj) throws f81 {
        AbstractC0044as abstractC0044as = (AbstractC0044as) c0250cs.f2552e;
        int i2 = c0250cs.f2549b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            c0250cs.m1828W(0);
            ((ku2) obj).m4875d(i3 << 3, Long.valueOf(abstractC0044as.mo645x()));
            return true;
        }
        if (i4 == 1) {
            c0250cs.m1828W(1);
            ((ku2) obj).m4875d((i3 << 3) | 1, Long.valueOf(abstractC0044as.mo642u()));
            return true;
        }
        if (i4 == 2) {
            ((ku2) obj).m4875d((i3 << 3) | 2, c0250cs.m1856n());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new f81("Protocol message end-group tag did not match expected tag.");
            }
            if (i4 != 5) {
                throw f81.m2994c();
            }
            c0250cs.m1828W(5);
            ((ku2) obj).m4875d(5 | (i3 << 3), Integer.valueOf(abstractC0044as.mo641t()));
            return true;
        }
        ku2 ku2VarM4872c = ku2.m4872c();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0250cs.m1838e() != Integer.MAX_VALUE && m7986u(i7, c0250cs, ku2VarM4872c)) {
        }
        if (i6 != c0250cs.f2549b) {
            throw new f81("Protocol message end-group tag did not match expected tag.");
        }
        if (ku2VarM4872c.f6961e) {
            ku2VarM4872c.f6961e = false;
        }
        ((ku2) obj).m4875d(i5 | 3, ku2VarM4872c);
        return true;
    }

    @Override // p000.InterfaceC0315ek
    /* JADX INFO: renamed from: a */
    public Class mo2742a() {
        return InputStream.class;
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        AbstractC0694on.m6246n(new ou1((Throwable) obj));
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 2) {
            return new C0492je((String) objArr[0], (C0566le) objArr[1]);
        }
        qm0.m6793c(objArr.length, "Array of size 2 expected but got ");
        return null;
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: b */
    public void mo2754b(Object obj) {
        ((ScheduledExecutorService) obj).shutdown();
    }

    @Override // p000.InterfaceC0989wk, p000.InterfaceC1026xk
    /* JADX INFO: renamed from: c */
    public byte[] mo164c(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // p000.en1
    /* JADX INFO: renamed from: d */
    public byte[] mo2254d(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: e */
    public Object mo5624e() {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, x01.m8425d("grpc-timer-%d"));
        try {
            scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            qm0.m6797h(e2);
            return null;
        }
        return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
    }

    @Override // p000.s90
    /* JADX INFO: renamed from: g */
    public File mo1002g(na1 na1Var) {
        return null;
    }

    @Override // p000.bj0
    /* JADX INFO: renamed from: h */
    public void mo1066h(Object obj) {
        ((List) obj).clear();
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: i */
    public Bitmap mo4790i(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: j */
    public Bitmap mo4791j(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    /* JADX INFO: renamed from: k */
    public void mo4707k(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p000.en1
    /* JADX INFO: renamed from: l */
    public Object mo2259l(byte[] bArr) {
        if (bArr.length < 3) {
            throw new NumberFormatException("Malformed status code ".concat(new String(bArr, l71.f7095a)));
        }
        return Integer.valueOf((bArr[2] - 48) + ((bArr[1] - 48) * 10) + ((bArr[0] - 48) * 100));
    }

    @Override // p000.InterfaceC0315ek
    /* JADX INFO: renamed from: n */
    public Object mo2743n(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    @Override // p000.vq2
    /* JADX INFO: renamed from: p */
    public long mo7987p() {
        switch (this.f13369a) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
            default:
                Instant instantNow = Instant.now();
                long nanos = TimeUnit.SECONDS.toNanos(instantNow.getEpochSecond());
                long nano = instantNow.getNano();
                long j = nanos + nano;
                return (((nano ^ nanos) > 0L ? 1 : ((nano ^ nanos) == 0L ? 0 : -1)) < 0) | ((nanos ^ j) >= 0) ? j : ((j >>> 63) ^ 1) + Long.MAX_VALUE;
        }
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        Object objMo5693g = c0865t7.mo5693g(new d22(mc1.class, Executor.class));
        objMo5693g.getClass();
        return ye3.m8841i((Executor) objMo5693g);
    }

    @Override // p000.InterfaceC0047av
    /* JADX INFO: renamed from: r */
    public int mo168r(AbstractC0969w0 abstractC0969w0, int i, Object obj, int i2) {
        return abstractC0969w0.mo729A();
    }

    public String toString() {
        switch (this.f13369a) {
            case 28:
                return "service config is unused";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vg3(int i) {
        this.f13369a = i;
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: o */
    public void mo4793o() {
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: m */
    public void mo4792m(int i) {
    }

    @Override // p000.s90
    /* JADX INFO: renamed from: f */
    public void mo1001f(na1 na1Var, o51 o51Var) {
    }
}
