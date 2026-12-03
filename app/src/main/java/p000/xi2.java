package p000;

/* JADX INFO: loaded from: classes.dex */
public final class xi2 {

    /* JADX INFO: renamed from: a */
    public double f14432a;

    /* JADX INFO: renamed from: b */
    public double f14433b;

    /* JADX INFO: renamed from: c */
    public boolean f14434c;

    /* JADX INFO: renamed from: d */
    public double f14435d;

    /* JADX INFO: renamed from: e */
    public double f14436e;

    /* JADX INFO: renamed from: f */
    public double f14437f;

    /* JADX INFO: renamed from: g */
    public double f14438g;

    /* JADX INFO: renamed from: h */
    public double f14439h;

    /* JADX INFO: renamed from: i */
    public double f14440i;

    /* JADX INFO: renamed from: j */
    public final jd0 f14441j;

    public xi2() {
        this.f14432a = Math.sqrt(1500.0d);
        this.f14433b = 0.5d;
        this.f14434c = false;
        this.f14440i = Double.MAX_VALUE;
        this.f14441j = new jd0();
    }

    /* JADX INFO: renamed from: a */
    public final void m8560a(float f) {
        if (f < 0.0f) {
            pt1.m6581o("Damping ratio must be non-negative");
        } else {
            this.f14433b = f;
            this.f14434c = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8561b(float f) {
        if (f <= 0.0f) {
            pt1.m6581o("Spring stiffness constant must be positive.");
        } else {
            this.f14432a = Math.sqrt(f);
            this.f14434c = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final jd0 m8562c(double d, double d2, long j) {
        double dSin;
        double dCos;
        if (!this.f14434c) {
            if (this.f14440i == Double.MAX_VALUE) {
                C0933v1.m7860g("Error: Final position of the spring must be set before the animation starts");
                return null;
            }
            double d3 = this.f14433b;
            if (d3 > 1.0d) {
                double d4 = this.f14432a;
                this.f14437f = (Math.sqrt((d3 * d3) - 1.0d) * d4) + ((-d3) * d4);
                double d5 = this.f14433b;
                double d6 = this.f14432a;
                this.f14438g = ((-d5) * d6) - (Math.sqrt((d5 * d5) - 1.0d) * d6);
            } else if (d3 >= 0.0d && d3 < 1.0d) {
                this.f14439h = Math.sqrt(1.0d - (d3 * d3)) * this.f14432a;
            }
            this.f14434c = true;
        }
        double d7 = j / 1000.0d;
        double d8 = d - this.f14440i;
        double d9 = this.f14433b;
        if (d9 > 1.0d) {
            double d10 = this.f14438g;
            double d11 = ((d10 * d8) - d2) / (d10 - this.f14437f);
            double d12 = d8 - d11;
            dSin = (Math.pow(2.718281828459045d, this.f14437f * d7) * d11) + (Math.pow(2.718281828459045d, d10 * d7) * d12);
            double d13 = this.f14438g;
            double dPow = Math.pow(2.718281828459045d, d13 * d7) * d12 * d13;
            double d14 = this.f14437f;
            dCos = (Math.pow(2.718281828459045d, d14 * d7) * d11 * d14) + dPow;
        } else if (d9 == 1.0d) {
            double d15 = this.f14432a;
            double d16 = (d15 * d8) + d2;
            double d17 = (d16 * d7) + d8;
            double dPow2 = Math.pow(2.718281828459045d, (-d15) * d7) * d17;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f14432a) * d7) * d17;
            double d18 = -this.f14432a;
            dCos = (Math.pow(2.718281828459045d, d18 * d7) * d16) + (dPow3 * d18);
            dSin = dPow2;
        } else {
            double d19 = 1.0d / this.f14439h;
            double d20 = this.f14432a;
            double d21 = ((d9 * d20 * d8) + d2) * d19;
            dSin = ((Math.sin(this.f14439h * d7) * d21) + (Math.cos(this.f14439h * d7) * d8)) * Math.pow(2.718281828459045d, (-d9) * d20 * d7);
            double d22 = this.f14432a;
            double d23 = this.f14433b;
            double d24 = (-d22) * dSin * d23;
            double dPow4 = Math.pow(2.718281828459045d, (-d23) * d22 * d7);
            double d25 = this.f14439h;
            double dSin2 = Math.sin(d25 * d7) * (-d25) * d8;
            double d26 = this.f14439h;
            dCos = (((Math.cos(d26 * d7) * d21 * d26) + dSin2) * dPow4) + d24;
        }
        float f = (float) (dSin + this.f14440i);
        jd0 jd0Var = this.f14441j;
        jd0Var.f6134a = f;
        jd0Var.f6135b = (float) dCos;
        return jd0Var;
    }

    public xi2(float f) {
        this.f14432a = Math.sqrt(1500.0d);
        this.f14433b = 0.5d;
        this.f14434c = false;
        this.f14441j = new jd0();
        this.f14440i = f;
    }
}
