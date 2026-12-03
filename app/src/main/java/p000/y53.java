package p000;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public final class y53 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final az0 f14740a;

    /* JADX INFO: renamed from: b */
    public final int f14741b;

    /* JADX INFO: renamed from: c */
    public final C0864t6 f14742c;

    /* JADX INFO: renamed from: d */
    public final long f14743d;

    /* JADX INFO: renamed from: e */
    public final long f14744e;

    public y53(az0 az0Var, int i, C0864t6 c0864t6, long j, long j2) {
        this.f14740a = az0Var;
        this.f14741b = i;
        this.f14742c = c0864t6;
        this.f14743d = j;
        this.f14744e = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static C1037xv m8740a(v53 v53Var, AbstractC0679og abstractC0679og, int i) {
        vk3 vk3Var = abstractC0679og.f9013v;
        C1037xv c1037xv = vk3Var == null ? null : vk3Var.f13409d;
        if (c1037xv != null && c1037xv.f14592b) {
            int[] iArr = c1037xv.f14594d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = c1037xv.f14596f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                    if (v53Var.f13179l < c1037xv.f14595e) {
                        return c1037xv;
                    }
                } else if (v53Var.f13179l < c1037xv.f14595e) {
                    return c1037xv;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (v53Var.f13179l < c1037xv.f14595e) {
                        return c1037xv;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        az0 az0Var = this.f14740a;
        if (az0Var.m797e()) {
            ka2 ka2Var = (ka2) ja2.m4419w().f6097b;
            if (ka2Var == null || ka2Var.f6703b) {
                v53 v53Var = (v53) az0Var.f1060j.get(this.f14742c);
                if (v53Var != null) {
                    Object obj = v53Var.f13169b;
                    if (obj instanceof AbstractC0679og) {
                        AbstractC0679og abstractC0679og = (AbstractC0679og) obj;
                        long j3 = this.f14743d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        int i7 = abstractC0679og.f9007p;
                        if (ka2Var != null) {
                            z &= ka2Var.f6704c;
                            i = ka2Var.f6705d;
                            i3 = ka2Var.f6706e;
                            i2 = ka2Var.f6702a;
                            if (abstractC0679og.f9013v != null && !abstractC0679og.m5871n()) {
                                C1037xv c1037xvM8740a = m8740a(v53Var, abstractC0679og, this.f14741b);
                                if (c1037xvM8740a == null) {
                                    return;
                                }
                                boolean z2 = c1037xvM8740a.f14593c && j3 > 0;
                                i3 = c1037xvM8740a.f14595e;
                                z = z2;
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i8 = i;
                        int iElapsedRealtime = -1;
                        if (task.isSuccessful()) {
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i6 = -1;
                            i5 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof C0826s6) {
                                Status status = ((C0826s6) exception).getStatus();
                                i4 = status.f1894a;
                                C0926uv c0926uv = status.f1897d;
                                if (c0926uv != null) {
                                    i5 = i4;
                                    i6 = c0926uv.f13008b;
                                }
                            } else {
                                i4 = 101;
                            }
                            i5 = i4;
                            i6 = -1;
                        }
                        if (z) {
                            long j4 = this.f14744e;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        z53 z53Var = new z53(new qn1(this.f14741b, i5, i6, j, j2, null, null, i7, iElapsedRealtime), i2, i8, i3);
                        a73 a73Var = az0Var.f1063m;
                        a73Var.sendMessage(a73Var.obtainMessage(18, z53Var));
                    }
                }
            }
        }
    }
}
