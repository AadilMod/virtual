package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import java.util.Calendar;

/* JADX INFO: renamed from: n7 */
/* JADX INFO: loaded from: classes.dex */
public final class C0633n7 extends AbstractC0746q1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8259c = 0;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C0752q7 f8260d;

    /* JADX INFO: renamed from: e */
    public final Object f8261e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0633n7(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7, Context context) {
        super(layoutInflaterFactory2C0752q7);
        this.f8260d = layoutInflaterFactory2C0752q7;
        this.f8261e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: f */
    public final IntentFilter mo5563f() {
        switch (this.f8259c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: g */
    public final int mo5564g() {
        Location lastKnownLocation;
        boolean z;
        long j;
        int i = this.f8259c;
        Object obj = this.f8261e;
        switch (i) {
            case 0:
                return ((PowerManager) obj).isPowerSaveMode() ? 2 : 1;
            default:
                s31 s31Var = (s31) obj;
                t92 t92Var = (t92) s31Var.f11803d;
                LocationManager locationManager = (LocationManager) s31Var.f11802c;
                if (t92Var.f12313b > System.currentTimeMillis()) {
                    z = t92Var.f12312a;
                } else {
                    Context context = (Context) s31Var.f11801b;
                    Location lastKnownLocation2 = null;
                    if (ho3.m3798b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("network")) {
                                lastKnownLocation = locationManager.getLastKnownLocation("network");
                            } else {
                                lastKnownLocation = null;
                            }
                            break;
                        } catch (Exception unused) {
                        }
                    } else {
                        lastKnownLocation = null;
                    }
                    if (ho3.m3798b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                    if (lastKnownLocation2 == null || lastKnownLocation == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > lastKnownLocation.getTime()) {
                        lastKnownLocation = lastKnownLocation2;
                    }
                    z = false;
                    if (lastKnownLocation != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (C0441hz.f5290d == null) {
                            C0441hz.f5290d = new C0441hz();
                        }
                        C0441hz c0441hz = C0441hz.f5290d;
                        c0441hz.m3913a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis - 86400000);
                        c0441hz.m3913a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis);
                        z = c0441hz.f5293c == 1;
                        long j2 = c0441hz.f5292b;
                        long j3 = c0441hz.f5291a;
                        c0441hz.m3913a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j4 = c0441hz.f5292b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        t92Var.f12312a = z;
                        t92Var.f12313b = j;
                    } else {
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z = true;
                        }
                    }
                }
                return z ? 2 : 1;
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: l */
    public final void mo5565l() {
        int i = this.f8259c;
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = this.f8260d;
        switch (i) {
            case 0:
                layoutInflaterFactory2C0752q7.m6669l(true, true);
                break;
            default:
                layoutInflaterFactory2C0752q7.m6669l(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0633n7(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7, s31 s31Var) {
        super(layoutInflaterFactory2C0752q7);
        this.f8260d = layoutInflaterFactory2C0752q7;
        this.f8261e = s31Var;
    }
}
