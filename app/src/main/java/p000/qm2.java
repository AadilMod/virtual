package p000;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.aadil.virtual.data.model.AppLinks;
import com.aadil.virtual.data.model.DeviceInfo;
import com.aadil.virtual.data.model.VipInfo;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.firebase.auth.FirebaseAuth;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class qm2 extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public kt0 f11049e0;

    /* JADX INFO: renamed from: f0 */
    public final nm2 f11050f0 = new nm2(this, 0);

    /* JADX INFO: renamed from: g0 */
    public final SimpleDateFormat f11051g0 = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());

    /* JADX INFO: renamed from: h0 */
    public final Handler f11052h0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i0 */
    public final pm2 f11053i0 = new pm2(this, 0);

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_subscription, viewGroup, false);
        int i2 = R.id.btnBack;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnBack);
        if (textView != null) {
            i2 = R.id.btnPlans;
            MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnPlans);
            if (materialButton != null) {
                i2 = R.id.btnReset;
                MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnReset);
                if (materialButton2 != null) {
                    i2 = R.id.cardDetails;
                    if (((LinearLayout) zx0.m9291g(viewInflate, R.id.cardDetails)) != null) {
                        i2 = R.id.cardMismatch;
                        LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.cardMismatch);
                        if (linearLayout != null) {
                            i2 = R.id.detailRows;
                            LinearLayout linearLayout2 = (LinearLayout) zx0.m9291g(viewInflate, R.id.detailRows);
                            if (linearLayout2 != null) {
                                i2 = R.id.deviceRows;
                                LinearLayout linearLayout3 = (LinearLayout) zx0.m9291g(viewInflate, R.id.deviceRows);
                                if (linearLayout3 != null) {
                                    i2 = R.id.progressTime;
                                    LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) zx0.m9291g(viewInflate, R.id.progressTime);
                                    if (linearProgressIndicator != null) {
                                        i2 = R.id.tvChip;
                                        TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvChip);
                                        if (textView2 != null) {
                                            i2 = R.id.tvCountdown;
                                            TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvCountdown);
                                            if (textView3 != null) {
                                                i2 = R.id.tvDaysLeft;
                                                TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvDaysLeft);
                                                if (textView4 != null) {
                                                    i2 = R.id.tvPercent;
                                                    TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.tvPercent);
                                                    if (textView5 != null) {
                                                        i2 = R.id.tvPlan;
                                                        TextView textView6 = (TextView) zx0.m9291g(viewInflate, R.id.tvPlan);
                                                        if (textView6 != null) {
                                                            i2 = R.id.tvStatus;
                                                            TextView textView7 = (TextView) zx0.m9291g(viewInflate, R.id.tvStatus);
                                                            if (textView7 != null) {
                                                                LinearLayout linearLayout4 = (LinearLayout) viewInflate;
                                                                this.f11049e0 = new kt0(linearLayout4, textView, materialButton, materialButton2, linearLayout, linearLayout2, linearLayout3, linearProgressIndicator, textView2, textView3, textView4, textView5, textView6, textView7);
                                                                linearLayout4.getClass();
                                                                do0.m2299a(linearLayout4);
                                                                kt0 kt0Var = this.f11049e0;
                                                                kt0Var.getClass();
                                                                kt0Var.f6932b.setOnClickListener(new View.OnClickListener(this) { // from class: mm2

                                                                    /* JADX INFO: renamed from: b */
                                                                    public final /* synthetic */ qm2 f7925b;

                                                                    {
                                                                        this.f7925b = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        int i3 = i;
                                                                        qm2 qm2Var = this.f7925b;
                                                                        switch (i3) {
                                                                            case 0:
                                                                                qm2Var.m3857r().m681N();
                                                                                break;
                                                                            case 1:
                                                                                Context contextM3841R = qm2Var.m3841R();
                                                                                C0598m9.INSTANCE.getClass();
                                                                                AppLinks appLinksM5277i = C0598m9.m5277i();
                                                                                do0.m2317y(contextM3841R, appLinksM5277i.resolve(appLinksM5277i.getContact()));
                                                                                break;
                                                                            default:
                                                                                ae0.m158j(qm2Var.m3840Q(), "swap_horiz", "Reset VIP device?", "We will move your VIP to this device after the request is approved. The other device will lose VIP.", null, new C0829s9("Request reset", new nm2(qm2Var, 1)), null, "Cancel", null, null, null, 16208);
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                kt0 kt0Var2 = this.f11049e0;
                                                                kt0Var2.getClass();
                                                                final int i3 = 1;
                                                                kt0Var2.f6933c.setOnClickListener(new View.OnClickListener(this) { // from class: mm2

                                                                    /* JADX INFO: renamed from: b */
                                                                    public final /* synthetic */ qm2 f7925b;

                                                                    {
                                                                        this.f7925b = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        int i4 = i3;
                                                                        qm2 qm2Var = this.f7925b;
                                                                        switch (i4) {
                                                                            case 0:
                                                                                qm2Var.m3857r().m681N();
                                                                                break;
                                                                            case 1:
                                                                                Context contextM3841R = qm2Var.m3841R();
                                                                                C0598m9.INSTANCE.getClass();
                                                                                AppLinks appLinksM5277i = C0598m9.m5277i();
                                                                                do0.m2317y(contextM3841R, appLinksM5277i.resolve(appLinksM5277i.getContact()));
                                                                                break;
                                                                            default:
                                                                                ae0.m158j(qm2Var.m3840Q(), "swap_horiz", "Reset VIP device?", "We will move your VIP to this device after the request is approved. The other device will lose VIP.", null, new C0829s9("Request reset", new nm2(qm2Var, 1)), null, "Cancel", null, null, null, 16208);
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                kt0 kt0Var3 = this.f11049e0;
                                                                kt0Var3.getClass();
                                                                final int i4 = 2;
                                                                kt0Var3.f6934d.setOnClickListener(new View.OnClickListener(this) { // from class: mm2

                                                                    /* JADX INFO: renamed from: b */
                                                                    public final /* synthetic */ qm2 f7925b;

                                                                    {
                                                                        this.f7925b = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        int i5 = i4;
                                                                        qm2 qm2Var = this.f7925b;
                                                                        switch (i5) {
                                                                            case 0:
                                                                                qm2Var.m3857r().m681N();
                                                                                break;
                                                                            case 1:
                                                                                Context contextM3841R = qm2Var.m3841R();
                                                                                C0598m9.INSTANCE.getClass();
                                                                                AppLinks appLinksM5277i = C0598m9.m5277i();
                                                                                do0.m2317y(contextM3841R, appLinksM5277i.resolve(appLinksM5277i.getContact()));
                                                                                break;
                                                                            default:
                                                                                ae0.m158j(qm2Var.m3840Q(), "swap_horiz", "Reset VIP device?", "We will move your VIP to this device after the request is approved. The other device will lose VIP.", null, new C0829s9("Request reset", new nm2(qm2Var, 1)), null, "Cancel", null, null, null, 16208);
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                kt0 kt0Var4 = this.f11049e0;
                                                                kt0Var4.getClass();
                                                                LinearLayout linearLayout5 = kt0Var4.f6931a;
                                                                linearLayout5.getClass();
                                                                return linearLayout5;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        this.f11049e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        x03.INSTANCE.getClass();
        x03.m8435c(this.f11050f0);
        x03.m8439g();
        m6819Y();
        this.f11052h0.post(this.f11053i0);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        this.f11052h0.removeCallbacks(this.f11053i0);
        x03.INSTANCE.getClass();
        x03.m8440h(this.f11050f0);
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: W */
    public final void m6817W(String str, String str2, String str3, String str4, String str5) {
        LayoutInflater layoutInflaterM3855p = m3855p();
        kt0 kt0Var = this.f11049e0;
        kt0Var.getClass();
        View viewInflate = layoutInflaterM3855p.inflate(R.layout.view_device_row, (ViewGroup) kt0Var.f6937g, false);
        int i = R.id.devChip;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.devChip);
        if (textView != null) {
            i = R.id.devIcon;
            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.devIcon);
            if (textView2 != null) {
                i = R.id.devId;
                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.devId);
                if (textView3 != null) {
                    i = R.id.devSub;
                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.devSub);
                    if (textView4 != null) {
                        i = R.id.devTitle;
                        TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.devTitle);
                        if (textView5 != null) {
                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                            textView2.setText(str);
                            textView5.setText(str2);
                            textView4.setText(str3);
                            textView3.setVisibility(!al2.m260O(str4) ? 0 : 8);
                            if (str4.length() > 10) {
                                str4 = al2.m273b0(10, str4).concat("...");
                            }
                            textView3.setText("ID ".concat(str4));
                            textView.setVisibility(str5 == null ? 8 : 0);
                            textView.setText(str5);
                            textView.setBackgroundResource(R.drawable.bg_chip_active);
                            kt0 kt0Var2 = this.f11049e0;
                            kt0Var2.getClass();
                            kt0Var2.f6937g.addView(linearLayout);
                            return;
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: X */
    public final void m6818X(String str, String str2, String str3) {
        LayoutInflater layoutInflaterM3855p = m3855p();
        kt0 kt0Var = this.f11049e0;
        kt0Var.getClass();
        View viewInflate = layoutInflaterM3855p.inflate(R.layout.item_kv_row, (ViewGroup) kt0Var.f6936f, false);
        int i = R.id.kvIcon;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.kvIcon);
        if (textView != null) {
            i = R.id.kvLabel;
            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.kvLabel);
            if (textView2 != null) {
                i = R.id.kvValue;
                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.kvValue);
                if (textView3 != null) {
                    textView.setText(str);
                    textView2.setText(str2);
                    textView3.setText(str3);
                    kt0 kt0Var2 = this.f11049e0;
                    kt0Var2.getClass();
                    kt0Var2.f6936f.addView((LinearLayout) viewInflate);
                    return;
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX INFO: renamed from: Y */
    public final void m6819Y() {
        String str;
        String str2;
        String model;
        kt0 kt0Var = this.f11049e0;
        if (kt0Var == null) {
            return;
        }
        MaterialButton materialButton = kt0Var.f6934d;
        TextView textView = kt0Var.f6939i;
        if (m3861v()) {
            Context contextM3841R = m3841R();
            x03.INSTANCE.getClass();
            VipInfo vipInfoM8438f = x03.m8438f();
            if (vipInfoM8438f == null) {
                m3857r().m681N();
                return;
            }
            w03 w03VarM8442j = x03.m8442j(contextM3841R);
            kt0Var.f6944n.setText("VIP Subscription");
            TextView textView2 = kt0Var.f6943m;
            String plan = vipInfoM8438f.getPlan();
            if (al2.m260O(plan)) {
                plan = "Premium access";
            }
            textView2.setText(plan);
            int i = om2.f9854a[w03VarM8442j.ordinal()];
            if (i == 1) {
                textView.setText("ACTIVE");
                textView.setBackgroundResource(R.drawable.bg_chip_active);
            } else if (i != 2) {
                textView.setText("EXPIRED");
                textView.setBackgroundResource(R.drawable.bg_chip_warn);
            } else {
                textView.setText("OTHER DEVICE");
                textView.setBackgroundResource(R.drawable.bg_chip_warn);
            }
            m6820Z();
            va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
            kt0Var.f6936f.removeAllViews();
            if (va3VarM1721e == null || (str = va3VarM1721e.f13240b.f4868f) == null) {
                str = "-";
            }
            m6818X("mail", "Email", str);
            String plan2 = vipInfoM8438f.getPlan();
            if (al2.m260O(plan2)) {
                plan2 = "VIP Access";
            }
            m6818X("workspace_premium", "Plan", plan2);
            if (!al2.m260O(vipInfoM8438f.getAmount())) {
                m6818X("credit_card", "Amount paid", vipInfoM8438f.getAmount());
            }
            long start = vipInfoM8438f.getStart();
            SimpleDateFormat simpleDateFormat = this.f11051g0;
            String str3 = start > 0 ? simpleDateFormat.format(new Date(vipInfoM8438f.getStart())) : "-";
            str3.getClass();
            m6818X("event_available", "Started", str3);
            String str4 = vipInfoM8438f.getEnd() > 0 ? simpleDateFormat.format(new Date(vipInfoM8438f.getEnd())) : "-";
            str4.getClass();
            m6818X("event_busy", "Ends", str4);
            kt0Var.f6937g.removeAllViews();
            DeviceInfo deviceInfoCurrent = DeviceInfo.Companion.current(contextM3841R);
            DeviceInfo deviceData = vipInfoM8438f.getDeviceData();
            boolean z = w03VarM8442j == w03.ACTIVE;
            String uniqueDeviceId = deviceData != null ? deviceData.getUniqueDeviceId() : null;
            if (uniqueDeviceId == null) {
                uniqueDeviceId = "";
            }
            if (al2.m260O(uniqueDeviceId)) {
                uniqueDeviceId = vipInfoM8438f.getUniqueDeviceId();
            }
            String str5 = uniqueDeviceId;
            boolean z2 = !al2.m260O(str5) && str5.equals(deviceInfoCurrent.getUniqueDeviceId());
            if (!z2 && !z && (deviceData != null || !al2.m260O(str5))) {
                if (deviceData == null || (model = deviceData.getModel()) == null) {
                    str2 = "Unknown device";
                } else {
                    str2 = al2.m260O(model) ? null : model;
                    if (str2 == null) {
                        str2 = "Unknown device";
                    }
                }
                if (deviceData == null) {
                    deviceData = new DeviceInfo(null, null, 0, null, null, null, 0L, 127, null);
                }
                m6817W("smartphone", str2, deviceData.androidText(), str5, "VIP DEVICE");
            } else if (deviceData == null && al2.m260O(str5)) {
                m6817W("link_off", "Not linked yet", "VIP links to the first device that uses it", "", null);
            }
            String model2 = deviceInfoCurrent.getModel();
            if (al2.m260O(model2)) {
                model2 = Build.MODEL;
            }
            String str6 = model2;
            str6.getClass();
            m6817W("phone_android", str6, deviceInfoCurrent.androidText(), deviceInfoCurrent.getUniqueDeviceId(), (z || z2) ? "VIP DEVICE" : "THIS DEVICE");
            kt0Var.f6935e.setVisibility(w03VarM8442j == w03.DEVICE_MISMATCH ? 0 : 8);
            materialButton.setEnabled(!vipInfoM8438f.getResetPending());
            materialButton.setText(vipInfoM8438f.getResetPending() ? "Reset requested" : "Reset device");
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m6820Z() {
        VipInfo vipInfo;
        long j;
        kt0 kt0Var = this.f11049e0;
        if (kt0Var == null) {
            return;
        }
        TextView textView = kt0Var.f6940j;
        x03.INSTANCE.getClass();
        VipInfo vipInfoM8438f = x03.m8438f();
        if (vipInfoM8438f == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long end = vipInfoM8438f.getEnd() - jCurrentTimeMillis;
        if (end < 0) {
            end = 0;
        }
        long j2 = end / 86400000;
        long end2 = vipInfoM8438f.getEnd();
        TextView textView2 = kt0Var.f6941k;
        if (end2 > jCurrentTimeMillis) {
            String str = "";
            textView2.setText(j2 + " day" + (j2 == 1 ? "" : "s") + " left");
            long j3 = j2 / 365;
            long j4 = j2 % 365;
            j = 1000;
            long j5 = (end / 3600000) % 24;
            vipInfo = vipInfoM8438f;
            long j6 = (end / 60000) % 60;
            long j7 = (end / 1000) % 60;
            if (j3 > 0) {
                str = j3 + "y ";
            }
            textView.setText(str + j4 + "d " + j5 + "h " + j6 + "m " + j7 + "s");
        } else {
            vipInfo = vipInfoM8438f;
            j = 1000;
            textView2.setText("Ended");
            textView.setText(this.f11051g0.format(new Date(vipInfo.getEnd())));
        }
        long end3 = vipInfo.getEnd() - vipInfo.getStart();
        long j8 = end3 < 1 ? 1L : end3;
        long jM3356e = gf2.m3356e(vipInfo.getEnd() - jCurrentTimeMillis, 0L, j8);
        kt0Var.f6938h.setProgress((int) ((jM3356e * j) / j8));
        kt0Var.f6942l.setText(String.format(Locale.US, "%.1f%% of your plan remaining", Arrays.copyOf(new Object[]{Double.valueOf((jM3356e * 100.0d) / j8)}, 1)));
    }
}
