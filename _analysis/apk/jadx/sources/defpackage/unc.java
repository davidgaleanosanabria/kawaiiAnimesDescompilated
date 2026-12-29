package defpackage;

import android.accounts.Account;
import android.net.Network;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class unc implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ unc(byte b) {
        this.a = b;
    }

    public static void a(oj4 oj4Var, Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.S(parcel, 1, oj4Var.D);
        od7.S(parcel, 2, oj4Var.E);
        od7.S(parcel, 3, oj4Var.F);
        od7.Z(parcel, 4, oj4Var.G);
        od7.R(parcel, 5, oj4Var.H);
        od7.b0(parcel, 6, oj4Var.I, i);
        od7.N(parcel, 7, oj4Var.J);
        od7.Y(parcel, 8, oj4Var.K, i);
        od7.b0(parcel, 10, oj4Var.L, i);
        od7.b0(parcel, 11, oj4Var.M, i);
        od7.L(parcel, 12, oj4Var.N);
        od7.S(parcel, 13, oj4Var.O);
        od7.L(parcel, 14, oj4Var.P);
        od7.Z(parcel, 15, oj4Var.Q);
        od7.h0(parcel, iD0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        int iQ4 = 0;
        boolean zL = false;
        byte[] bArrH = null;
        String strN = null;
        ArrayList arrayListQ = null;
        ArrayList arrayListK = null;
        ArrayList arrayListQ2 = null;
        String strN2 = null;
        switch (this.a) {
            case 0:
                int iZ = sb7.Z(parcel);
                doc[] docVarArr = null;
                String[] strArr = null;
                while (parcel.dataPosition() < iZ) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 2) {
                        iQ = sb7.Q(parcel, i);
                    } else if (c == 3) {
                        docVarArr = (doc[]) sb7.p(parcel, i, doc.CREATOR);
                    } else if (c != 4) {
                        sb7.V(parcel, i);
                    } else {
                        int iT = sb7.T(parcel, i);
                        int iDataPosition = parcel.dataPosition();
                        if (iT == 0) {
                            strArr = null;
                        } else {
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition + iT);
                            strArr = strArrCreateStringArray;
                        }
                    }
                }
                sb7.t(parcel, iZ);
                return new tnc(iQ, docVarArr, strArr);
            case 1:
                int iZ2 = sb7.Z(parcel);
                long jS = 0;
                boolean zL2 = false;
                String strN3 = null;
                String strN4 = null;
                tnc[] tncVarArr = null;
                byte[] bArrH2 = null;
                while (parcel.dataPosition() < iZ2) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 2:
                            strN3 = sb7.n(parcel, i2);
                            break;
                        case 3:
                            strN4 = sb7.n(parcel, i2);
                            break;
                        case 4:
                            tncVarArr = (tnc[]) sb7.p(parcel, i2, tnc.CREATOR);
                            break;
                        case 5:
                            zL2 = sb7.L(parcel, i2);
                            break;
                        case 6:
                            bArrH2 = sb7.h(parcel, i2);
                            break;
                        case 7:
                            jS = sb7.S(parcel, i2);
                            break;
                        default:
                            sb7.V(parcel, i2);
                            break;
                    }
                }
                sb7.t(parcel, iZ2);
                return new xnc(strN3, strN4, tncVarArr, zL2, bArrH2, jS);
            case 2:
                int iZ3 = sb7.Z(parcel);
                while (parcel.dataPosition() < iZ3) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 2) {
                        sb7.V(parcel, i3);
                    } else {
                        bArrH = sb7.h(parcel, i3);
                    }
                }
                sb7.t(parcel, iZ3);
                return new aoc(bArrH);
            case 3:
                int iZ4 = sb7.Z(parcel);
                String strN5 = null;
                byte[] bArrH3 = null;
                byte[][] bArrI = null;
                byte[][] bArrI2 = null;
                byte[][] bArrI3 = null;
                byte[][] bArrI4 = null;
                int[] iArrJ = null;
                byte[][] bArrI5 = null;
                int[] iArrJ2 = null;
                byte[][] bArrI6 = null;
                while (parcel.dataPosition() < iZ4) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 2:
                            strN5 = sb7.n(parcel, i4);
                            break;
                        case 3:
                            bArrH3 = sb7.h(parcel, i4);
                            break;
                        case 4:
                            bArrI = sb7.i(parcel, i4);
                            break;
                        case 5:
                            bArrI2 = sb7.i(parcel, i4);
                            break;
                        case 6:
                            bArrI3 = sb7.i(parcel, i4);
                            break;
                        case 7:
                            bArrI4 = sb7.i(parcel, i4);
                            break;
                        case '\b':
                            iArrJ = sb7.j(parcel, i4);
                            break;
                        case '\t':
                            bArrI5 = sb7.i(parcel, i4);
                            break;
                        case '\n':
                            iArrJ2 = sb7.j(parcel, i4);
                            break;
                        case 11:
                            bArrI6 = sb7.i(parcel, i4);
                            break;
                        default:
                            sb7.V(parcel, i4);
                            break;
                    }
                }
                sb7.t(parcel, iZ4);
                return new coc(strN5, bArrH3, bArrI, bArrI2, bArrI3, bArrI4, iArrJ, bArrI5, iArrJ2, bArrI6);
            case 4:
                int iZ5 = sb7.Z(parcel);
                double dO = 0.0d;
                long jS2 = 0;
                boolean zL3 = false;
                int iQ5 = 0;
                int iQ6 = 0;
                int iQ7 = 0;
                String strN6 = null;
                String strN7 = null;
                byte[] bArrH4 = null;
                while (parcel.dataPosition() < iZ5) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 2:
                            strN6 = sb7.n(parcel, i5);
                            break;
                        case 3:
                            jS2 = sb7.S(parcel, i5);
                            break;
                        case 4:
                            zL3 = sb7.L(parcel, i5);
                            break;
                        case 5:
                            dO = sb7.O(parcel, i5);
                            break;
                        case 6:
                            strN7 = sb7.n(parcel, i5);
                            break;
                        case 7:
                            bArrH4 = sb7.h(parcel, i5);
                            break;
                        case '\b':
                            iQ5 = sb7.Q(parcel, i5);
                            break;
                        case '\t':
                            iQ6 = sb7.Q(parcel, i5);
                            break;
                        case '\n':
                            iQ7 = sb7.Q(parcel, i5);
                            break;
                        default:
                            sb7.V(parcel, i5);
                            break;
                    }
                }
                sb7.t(parcel, iZ5);
                return new doc(strN6, jS2, zL3, dO, strN7, bArrH4, iQ5, iQ6, iQ7);
            case 5:
                int iZ6 = sb7.Z(parcel);
                String strN8 = null;
                doc docVar = null;
                while (parcel.dataPosition() < iZ6) {
                    int i6 = parcel.readInt();
                    char c2 = (char) i6;
                    if (c2 == 2) {
                        strN2 = sb7.n(parcel, i6);
                    } else if (c2 == 3) {
                        strN8 = sb7.n(parcel, i6);
                    } else if (c2 == 4) {
                        docVar = (doc) sb7.m(parcel, i6, doc.CREATOR);
                    } else if (c2 != 5) {
                        sb7.V(parcel, i6);
                    } else {
                        zL = sb7.L(parcel, i6);
                    }
                }
                sb7.t(parcel, iZ6);
                return new foc(strN2, strN8, docVar, zL);
            case 6:
                int iZ7 = sb7.Z(parcel);
                while (parcel.dataPosition() < iZ7) {
                    int i7 = parcel.readInt();
                    if (((char) i7) != 2) {
                        sb7.V(parcel, i7);
                    } else {
                        arrayListQ2 = sb7.q(parcel, i7, foc.CREATOR);
                    }
                }
                sb7.t(parcel, iZ7);
                return new hoc(arrayListQ2);
            case 7:
                int iZ8 = sb7.Z(parcel);
                int iQ8 = 0;
                while (parcel.dataPosition() < iZ8) {
                    int i8 = parcel.readInt();
                    char c3 = (char) i8;
                    if (c3 == 1) {
                        iQ4 = sb7.Q(parcel, i8);
                    } else if (c3 != 2) {
                        sb7.V(parcel, i8);
                    } else {
                        iQ8 = sb7.Q(parcel, i8);
                    }
                }
                sb7.t(parcel, iZ8);
                return new joc(iQ4, iQ8);
            case 8:
                int iZ9 = sb7.Z(parcel);
                while (true) {
                    SparseArray sparseArray = null;
                    while (true) {
                        if (parcel.dataPosition() >= iZ9) {
                            sb7.t(parcel, iZ9);
                            return new gg2(sparseArray);
                        }
                        int i9 = parcel.readInt();
                        if (((char) i9) != 1) {
                            sb7.V(parcel, i9);
                        } else {
                            Parcelable.Creator<tma> creator = tma.CREATOR;
                            int iT2 = sb7.T(parcel, i9);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iT2 != 0) {
                                int i10 = parcel.readInt();
                                SparseArray sparseArray2 = new SparseArray();
                                for (int i11 = 0; i11 < i10; i11++) {
                                    sparseArray2.append(parcel.readInt(), parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
                                }
                                parcel.setDataPosition(iDataPosition2 + iT2);
                                sparseArray = sparseArray2;
                            }
                        }
                    }
                }
                break;
            case 9:
                int iZ10 = sb7.Z(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = oj4.R;
                qy3[] qy3VarArr = oj4.S;
                qy3[] qy3VarArr2 = qy3VarArr;
                int iQ9 = 0;
                int iQ10 = 0;
                int iQ11 = 0;
                boolean zL4 = false;
                int iQ12 = 0;
                boolean zL5 = false;
                String strN9 = null;
                IBinder iBinderP = null;
                Account account = null;
                String strN10 = null;
                while (parcel.dataPosition() < iZ10) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iQ9 = sb7.Q(parcel, i12);
                            break;
                        case 2:
                            iQ10 = sb7.Q(parcel, i12);
                            break;
                        case 3:
                            iQ11 = sb7.Q(parcel, i12);
                            break;
                        case 4:
                            strN9 = sb7.n(parcel, i12);
                            break;
                        case 5:
                            iBinderP = sb7.P(parcel, i12);
                            break;
                        case 6:
                            scopeArr = (Scope[]) sb7.p(parcel, i12, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = sb7.g(parcel, i12);
                            break;
                        case '\b':
                            account = (Account) sb7.m(parcel, i12, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            sb7.V(parcel, i12);
                            break;
                        case '\n':
                            qy3VarArr = (qy3[]) sb7.p(parcel, i12, qy3.CREATOR);
                            break;
                        case 11:
                            qy3VarArr2 = (qy3[]) sb7.p(parcel, i12, qy3.CREATOR);
                            break;
                        case '\f':
                            zL4 = sb7.L(parcel, i12);
                            break;
                        case '\r':
                            iQ12 = sb7.Q(parcel, i12);
                            break;
                        case 14:
                            zL5 = sb7.L(parcel, i12);
                            break;
                        case 15:
                            strN10 = sb7.n(parcel, i12);
                            break;
                    }
                }
                sb7.t(parcel, iZ10);
                return new oj4(iQ9, iQ10, iQ11, strN9, iBinderP, scopeArr, bundle, account, qy3VarArr, qy3VarArr2, zL4, iQ12, zL5, strN10);
            case 10:
                int iZ11 = sb7.Z(parcel);
                while (parcel.dataPosition() < iZ11) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 2) {
                        sb7.V(parcel, i13);
                    } else {
                        iQ3 = sb7.Q(parcel, i13);
                    }
                }
                sb7.t(parcel, iZ11);
                return new ooc(iQ3);
            case 11:
                int iZ12 = sb7.Z(parcel);
                long jS3 = 0;
                long jS4 = 0;
                int iQ13 = 0;
                byte[] bArrH5 = null;
                String strN11 = null;
                Bundle bundleG = null;
                String strN12 = null;
                while (parcel.dataPosition() < iZ12) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            jS3 = sb7.S(parcel, i14);
                            break;
                        case 2:
                            bArrH5 = sb7.h(parcel, i14);
                            break;
                        case 3:
                            strN11 = sb7.n(parcel, i14);
                            break;
                        case 4:
                            bundleG = sb7.g(parcel, i14);
                            break;
                        case 5:
                            iQ13 = sb7.Q(parcel, i14);
                            break;
                        case 6:
                            jS4 = sb7.S(parcel, i14);
                            break;
                        case 7:
                            strN12 = sb7.n(parcel, i14);
                            break;
                        default:
                            sb7.V(parcel, i14);
                            break;
                    }
                }
                sb7.t(parcel, iZ12);
                return new rpc(jS3, bArrH5, strN11, bundleG, iQ13, jS4, strN12);
            case 12:
                int iZ13 = sb7.Z(parcel);
                while (parcel.dataPosition() < iZ13) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 1) {
                        sb7.V(parcel, i15);
                    } else {
                        arrayListK = sb7.k(parcel, i15);
                    }
                }
                sb7.t(parcel, iZ13);
                return new tpc(arrayListK);
            case 13:
                int iZ14 = sb7.Z(parcel);
                while (parcel.dataPosition() < iZ14) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 1) {
                        sb7.V(parcel, i16);
                    } else {
                        arrayListQ = sb7.q(parcel, i16, rpc.CREATOR);
                    }
                }
                sb7.t(parcel, iZ14);
                return new wpc(arrayListQ);
            case 14:
                int iZ15 = sb7.Z(parcel);
                double dO2 = 0.0d;
                boolean zL6 = false;
                boolean zL7 = false;
                boolean zL8 = false;
                boolean zL9 = false;
                boolean zL10 = false;
                boolean zL11 = false;
                boolean zL12 = false;
                boolean zL13 = false;
                boolean zL14 = false;
                boolean zL15 = false;
                String strN13 = null;
                ArrayList arrayListO = null;
                gy5 gy5Var = null;
                gm1 gm1Var = null;
                ArrayList arrayListO2 = null;
                qmc qmcVar = null;
                ooc oocVar = null;
                Boolean boolM = null;
                while (parcel.dataPosition() < iZ15) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 2:
                            strN13 = sb7.n(parcel, i17);
                            break;
                        case 3:
                            arrayListO = sb7.o(parcel, i17);
                            break;
                        case 4:
                            zL6 = sb7.L(parcel, i17);
                            break;
                        case 5:
                            gy5Var = (gy5) sb7.m(parcel, i17, gy5.CREATOR);
                            break;
                        case 6:
                            zL7 = sb7.L(parcel, i17);
                            break;
                        case 7:
                            gm1Var = (gm1) sb7.m(parcel, i17, gm1.CREATOR);
                            break;
                        case '\b':
                            zL8 = sb7.L(parcel, i17);
                            break;
                        case '\t':
                            dO2 = sb7.O(parcel, i17);
                            break;
                        case '\n':
                            zL9 = sb7.L(parcel, i17);
                            break;
                        case 11:
                            zL10 = sb7.L(parcel, i17);
                            break;
                        case '\f':
                            zL11 = sb7.L(parcel, i17);
                            break;
                        case '\r':
                            arrayListO2 = sb7.o(parcel, i17);
                            break;
                        case 14:
                            zL12 = sb7.L(parcel, i17);
                            break;
                        case 15:
                            sb7.Q(parcel, i17);
                            break;
                        case 16:
                            zL13 = sb7.L(parcel, i17);
                            break;
                        case 17:
                            qmcVar = (qmc) sb7.m(parcel, i17, qmc.CREATOR);
                            break;
                        case 18:
                            oocVar = (ooc) sb7.m(parcel, i17, ooc.CREATOR);
                            break;
                        case 19:
                            zL14 = sb7.L(parcel, i17);
                            break;
                        case 20:
                            zL15 = sb7.L(parcel, i17);
                            break;
                        case 21:
                            boolM = sb7.M(parcel, i17);
                            break;
                        default:
                            sb7.V(parcel, i17);
                            break;
                    }
                }
                sb7.t(parcel, iZ15);
                return new hm1(strN13, arrayListO, zL6, gy5Var, zL7, gm1Var, zL8, dO2, zL9, zL10, zL11, arrayListO2, zL12, zL13, qmcVar, oocVar, zL14, zL15, boolM);
            case 15:
                int iZ16 = sb7.Z(parcel);
                long jS5 = 0;
                int iQ14 = 0;
                String strN14 = null;
                Long lValueOf = null;
                Float fValueOf = null;
                String strN15 = null;
                String strN16 = null;
                Double dValueOf = null;
                while (parcel.dataPosition() < iZ16) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            iQ14 = sb7.Q(parcel, i18);
                            break;
                        case 2:
                            strN14 = sb7.n(parcel, i18);
                            break;
                        case 3:
                            jS5 = sb7.S(parcel, i18);
                            break;
                        case 4:
                            int iT3 = sb7.T(parcel, i18);
                            if (iT3 == 0) {
                                lValueOf = null;
                            } else {
                                sb7.c0(parcel, iT3, 8);
                                lValueOf = Long.valueOf(parcel.readLong());
                            }
                            break;
                        case 5:
                            int iT4 = sb7.T(parcel, i18);
                            if (iT4 == 0) {
                                fValueOf = null;
                            } else {
                                sb7.c0(parcel, iT4, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            }
                            break;
                        case 6:
                            strN15 = sb7.n(parcel, i18);
                            break;
                        case 7:
                            strN16 = sb7.n(parcel, i18);
                            break;
                        case '\b':
                            int iT5 = sb7.T(parcel, i18);
                            if (iT5 == 0) {
                                dValueOf = null;
                            } else {
                                sb7.c0(parcel, iT5, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            }
                            break;
                        default:
                            sb7.V(parcel, i18);
                            break;
                    }
                }
                sb7.t(parcel, iZ16);
                return new xqc(iQ14, strN14, jS5, lValueOf, fValueOf, strN15, strN16, dValueOf);
            case 16:
                int iZ17 = sb7.Z(parcel);
                String strN17 = null;
                while (parcel.dataPosition() < iZ17) {
                    int i19 = parcel.readInt();
                    char c4 = (char) i19;
                    if (c4 == 2) {
                        strN = sb7.n(parcel, i19);
                    } else if (c4 == 3) {
                        iQ2 = sb7.Q(parcel, i19);
                    } else if (c4 != 4) {
                        sb7.V(parcel, i19);
                    } else {
                        strN17 = sb7.n(parcel, i19);
                    }
                }
                sb7.t(parcel, iZ17);
                return new nd7(iQ2, strN, strN17);
            case 17:
                int iZ18 = sb7.Z(parcel);
                int iQ15 = -1;
                int iQ16 = 0;
                int iQ17 = 0;
                int iQ18 = 0;
                boolean zL16 = false;
                String strN18 = null;
                String strN19 = null;
                String strN20 = null;
                String strN21 = null;
                String strN22 = null;
                ArrayList arrayListQ3 = null;
                String strN23 = null;
                String strN24 = null;
                String strN25 = null;
                byte[] bArrH6 = null;
                String strN26 = null;
                zyc zycVar = null;
                Integer numR = null;
                Boolean boolM2 = null;
                Network network = null;
                while (parcel.dataPosition() < iZ18) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 2:
                            strN18 = sb7.n(parcel, i20);
                            break;
                        case 3:
                            strN19 = sb7.n(parcel, i20);
                            break;
                        case 4:
                            strN20 = sb7.n(parcel, i20);
                            break;
                        case 5:
                            strN21 = sb7.n(parcel, i20);
                            break;
                        case 6:
                            strN22 = sb7.n(parcel, i20);
                            break;
                        case 7:
                            iQ16 = sb7.Q(parcel, i20);
                            break;
                        case '\b':
                            arrayListQ3 = sb7.q(parcel, i20, upb.CREATOR);
                            break;
                        case '\t':
                            iQ17 = sb7.Q(parcel, i20);
                            break;
                        case '\n':
                            iQ15 = sb7.Q(parcel, i20);
                            break;
                        case 11:
                            strN23 = sb7.n(parcel, i20);
                            break;
                        case '\f':
                            strN24 = sb7.n(parcel, i20);
                            break;
                        case '\r':
                            iQ18 = sb7.Q(parcel, i20);
                            break;
                        case 14:
                            strN25 = sb7.n(parcel, i20);
                            break;
                        case 15:
                            bArrH6 = sb7.h(parcel, i20);
                            break;
                        case 16:
                            strN26 = sb7.n(parcel, i20);
                            break;
                        case 17:
                            zL16 = sb7.L(parcel, i20);
                            break;
                        case 18:
                            zycVar = (zyc) sb7.m(parcel, i20, zyc.CREATOR);
                            break;
                        case 19:
                            numR = sb7.R(parcel, i20);
                            break;
                        case 20:
                            boolM2 = sb7.M(parcel, i20);
                            break;
                        case 21:
                            network = (Network) sb7.m(parcel, i20, Network.CREATOR);
                            break;
                        default:
                            sb7.V(parcel, i20);
                            break;
                    }
                }
                sb7.t(parcel, iZ18);
                return new CastDevice(strN18, strN19, strN20, strN21, strN22, iQ16, arrayListQ3, iQ17, iQ15, strN23, strN24, iQ18, strN25, bArrH6, strN26, zL16, zycVar, numR, boolM2, network);
            case 18:
                int iZ19 = sb7.Z(parcel);
                long jS6 = -1;
                int iQ19 = 0;
                int iQ20 = 0;
                boolean zL17 = false;
                String strN27 = null;
                while (parcel.dataPosition() < iZ19) {
                    int i21 = parcel.readInt();
                    char c5 = (char) i21;
                    if (c5 == 1) {
                        zL17 = sb7.L(parcel, i21);
                    } else if (c5 == 2) {
                        strN27 = sb7.n(parcel, i21);
                    } else if (c5 == 3) {
                        iQ19 = sb7.Q(parcel, i21);
                    } else if (c5 == 4) {
                        iQ20 = sb7.Q(parcel, i21);
                    } else if (c5 != 5) {
                        sb7.V(parcel, i21);
                    } else {
                        jS6 = sb7.S(parcel, i21);
                    }
                }
                sb7.t(parcel, iZ19);
                return new etc(iQ19, iQ20, jS6, strN27, zL17);
            case 19:
                int iZ20 = sb7.Z(parcel);
                long jS7 = 0;
                int iQ21 = 0;
                int iQ22 = 0;
                int iQ23 = 0;
                int iQ24 = 0;
                int iQ25 = 0;
                int iQ26 = 0;
                int iQ27 = 0;
                int iQ28 = 0;
                int iQ29 = 0;
                int iQ30 = 0;
                int iQ31 = 0;
                int iQ32 = 0;
                int iQ33 = 0;
                int iQ34 = 0;
                int iQ35 = 0;
                int iQ36 = 0;
                int iQ37 = 0;
                int iQ38 = 0;
                int iQ39 = 0;
                int iQ40 = 0;
                int iQ41 = 0;
                int iQ42 = 0;
                int iQ43 = 0;
                int iQ44 = 0;
                int iQ45 = 0;
                int iQ46 = 0;
                int iQ47 = 0;
                boolean zL18 = false;
                boolean zL19 = false;
                ArrayList arrayListO3 = null;
                int[] iArrJ3 = null;
                String strN28 = null;
                IBinder iBinderP2 = null;
                while (parcel.dataPosition() < iZ20) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 2:
                            arrayListO3 = sb7.o(parcel, i22);
                            break;
                        case 3:
                            iArrJ3 = sb7.j(parcel, i22);
                            break;
                        case 4:
                            jS7 = sb7.S(parcel, i22);
                            break;
                        case 5:
                            strN28 = sb7.n(parcel, i22);
                            break;
                        case 6:
                            iQ21 = sb7.Q(parcel, i22);
                            break;
                        case 7:
                            iQ22 = sb7.Q(parcel, i22);
                            break;
                        case '\b':
                            iQ23 = sb7.Q(parcel, i22);
                            break;
                        case '\t':
                            iQ24 = sb7.Q(parcel, i22);
                            break;
                        case '\n':
                            iQ25 = sb7.Q(parcel, i22);
                            break;
                        case 11:
                            iQ26 = sb7.Q(parcel, i22);
                            break;
                        case '\f':
                            iQ27 = sb7.Q(parcel, i22);
                            break;
                        case '\r':
                            iQ28 = sb7.Q(parcel, i22);
                            break;
                        case 14:
                            iQ29 = sb7.Q(parcel, i22);
                            break;
                        case 15:
                            iQ30 = sb7.Q(parcel, i22);
                            break;
                        case 16:
                            iQ31 = sb7.Q(parcel, i22);
                            break;
                        case 17:
                            iQ32 = sb7.Q(parcel, i22);
                            break;
                        case 18:
                            iQ33 = sb7.Q(parcel, i22);
                            break;
                        case 19:
                            iQ34 = sb7.Q(parcel, i22);
                            break;
                        case 20:
                            iQ35 = sb7.Q(parcel, i22);
                            break;
                        case 21:
                            iQ36 = sb7.Q(parcel, i22);
                            break;
                        case 22:
                            iQ37 = sb7.Q(parcel, i22);
                            break;
                        case 23:
                            iQ38 = sb7.Q(parcel, i22);
                            break;
                        case 24:
                            iQ39 = sb7.Q(parcel, i22);
                            break;
                        case 25:
                            iQ40 = sb7.Q(parcel, i22);
                            break;
                        case 26:
                            iQ41 = sb7.Q(parcel, i22);
                            break;
                        case 27:
                            iQ42 = sb7.Q(parcel, i22);
                            break;
                        case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                            iQ43 = sb7.Q(parcel, i22);
                            break;
                        case i57.RECOVER_FULLSCREEN_DISPLAY_ENABLED_FIELD_NUMBER /* 29 */:
                            iQ44 = sb7.Q(parcel, i22);
                            break;
                        case i57.RECOVER_FULLSCREEN_DISPLAY_MAX_BACKGROUND_AGE_MS_FIELD_NUMBER /* 30 */:
                            iQ45 = sb7.Q(parcel, i22);
                            break;
                        case i57.ENABLE_DATA_LIBRARY_TOKEN_ATTRIBUTES_FIELD_NUMBER /* 31 */:
                            iQ46 = sb7.Q(parcel, i22);
                            break;
                        case ' ':
                            iQ47 = sb7.Q(parcel, i22);
                            break;
                        case i57.ENABLE_DATA_LIBRARY_REQUEST_ATTRIBUTES_FIELD_NUMBER /* 33 */:
                            iBinderP2 = sb7.P(parcel, i22);
                            break;
                        case i57.ENABLE_WEB_VIEW_PROBE_FIELD_NUMBER /* 34 */:
                            zL18 = sb7.L(parcel, i22);
                            break;
                        case i57.ENABLE_WORKMANAGER_FALLBACK_FIELD_NUMBER /* 35 */:
                            zL19 = sb7.L(parcel, i22);
                            break;
                        default:
                            sb7.V(parcel, i22);
                            break;
                    }
                }
                sb7.t(parcel, iZ20);
                return new te7(arrayListO3, iArrJ3, jS7, strN28, iQ21, iQ22, iQ23, iQ24, iQ25, iQ26, iQ27, iQ28, iQ29, iQ30, iQ31, iQ32, iQ33, iQ34, iQ35, iQ36, iQ37, iQ38, iQ39, iQ40, iQ41, iQ42, iQ43, iQ44, iQ45, iQ46, iQ47, iBinderP2, zL18, zL19);
            case 20:
                int iZ21 = sb7.Z(parcel);
                String strN29 = "";
                String strN30 = strN29;
                String strN31 = strN30;
                String strN32 = strN31;
                int iQ48 = 100;
                long jS8 = -2147483648L;
                boolean zL20 = true;
                boolean zL21 = true;
                long jS9 = 0;
                long jS10 = 0;
                long jS11 = 0;
                long jS12 = 0;
                long jS13 = 0;
                long jS14 = 0;
                long jS15 = 0;
                long jS16 = 0;
                long jS17 = 0;
                long jS18 = 0;
                boolean zL22 = false;
                int iQ49 = 0;
                boolean zL23 = false;
                boolean zL24 = false;
                int iQ50 = 0;
                int iQ51 = 0;
                boolean zL25 = false;
                String strN33 = null;
                String strN34 = null;
                String strN35 = null;
                String strN36 = null;
                String strN37 = null;
                String strN38 = null;
                Boolean boolM3 = null;
                ArrayList arrayListO4 = null;
                String strN39 = null;
                String strN40 = null;
                while (parcel.dataPosition() < iZ21) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 2:
                            strN33 = sb7.n(parcel, i23);
                            break;
                        case 3:
                            strN34 = sb7.n(parcel, i23);
                            break;
                        case 4:
                            strN35 = sb7.n(parcel, i23);
                            break;
                        case 5:
                            strN36 = sb7.n(parcel, i23);
                            break;
                        case 6:
                            jS9 = sb7.S(parcel, i23);
                            break;
                        case 7:
                            jS10 = sb7.S(parcel, i23);
                            break;
                        case '\b':
                            strN37 = sb7.n(parcel, i23);
                            break;
                        case '\t':
                            zL20 = sb7.L(parcel, i23);
                            break;
                        case '\n':
                            zL22 = sb7.L(parcel, i23);
                            break;
                        case 11:
                            jS8 = sb7.S(parcel, i23);
                            break;
                        case '\f':
                            strN38 = sb7.n(parcel, i23);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case i57.ENABLE_DATA_LIBRARY_REQUEST_ATTRIBUTES_FIELD_NUMBER /* 33 */:
                        default:
                            sb7.V(parcel, i23);
                            break;
                        case 14:
                            jS11 = sb7.S(parcel, i23);
                            break;
                        case 15:
                            iQ49 = sb7.Q(parcel, i23);
                            break;
                        case 16:
                            zL21 = sb7.L(parcel, i23);
                            break;
                        case 18:
                            zL23 = sb7.L(parcel, i23);
                            break;
                        case 21:
                            boolM3 = sb7.M(parcel, i23);
                            break;
                        case 22:
                            jS12 = sb7.S(parcel, i23);
                            break;
                        case 23:
                            arrayListO4 = sb7.o(parcel, i23);
                            break;
                        case 25:
                            strN29 = sb7.n(parcel, i23);
                            break;
                        case 26:
                            strN30 = sb7.n(parcel, i23);
                            break;
                        case 27:
                            strN39 = sb7.n(parcel, i23);
                            break;
                        case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                            zL24 = sb7.L(parcel, i23);
                            break;
                        case i57.RECOVER_FULLSCREEN_DISPLAY_ENABLED_FIELD_NUMBER /* 29 */:
                            jS13 = sb7.S(parcel, i23);
                            break;
                        case i57.RECOVER_FULLSCREEN_DISPLAY_MAX_BACKGROUND_AGE_MS_FIELD_NUMBER /* 30 */:
                            iQ48 = sb7.Q(parcel, i23);
                            break;
                        case i57.ENABLE_DATA_LIBRARY_TOKEN_ATTRIBUTES_FIELD_NUMBER /* 31 */:
                            strN31 = sb7.n(parcel, i23);
                            break;
                        case ' ':
                            iQ50 = sb7.Q(parcel, i23);
                            break;
                        case i57.ENABLE_WEB_VIEW_PROBE_FIELD_NUMBER /* 34 */:
                            jS14 = sb7.S(parcel, i23);
                            break;
                        case i57.ENABLE_WORKMANAGER_FALLBACK_FIELD_NUMBER /* 35 */:
                            strN40 = sb7.n(parcel, i23);
                            break;
                        case i57.ENABLE_LOAD_SUCCESS_OPERATIVE_EVENT_FIELD_NUMBER /* 36 */:
                            strN32 = sb7.n(parcel, i23);
                            break;
                        case i57.PARALLEL_NATIVE_ASSET_CACHING_FIELD_NUMBER /* 37 */:
                            jS15 = sb7.S(parcel, i23);
                            break;
                        case i57.ENABLE_SKADNETWORK_ID_COMPRESSION_FIELD_NUMBER /* 38 */:
                            iQ51 = sb7.Q(parcel, i23);
                            break;
                        case '\'':
                            jS16 = sb7.S(parcel, i23);
                            break;
                        case '(':
                            jS17 = sb7.S(parcel, i23);
                            break;
                        case ')':
                            zL25 = sb7.L(parcel, i23);
                            break;
                        case '*':
                            jS18 = sb7.S(parcel, i23);
                            break;
                    }
                }
                sb7.t(parcel, iZ21);
                return new kvc(strN33, strN34, strN35, strN36, jS9, jS10, strN37, zL20, zL22, jS8, strN38, jS11, iQ49, zL21, zL23, boolM3, jS12, arrayListO4, strN29, strN30, strN39, zL24, jS13, iQ48, strN31, iQ50, jS14, strN40, strN32, jS15, iQ51, jS16, jS17, zL25, jS18);
            case 21:
                int iZ22 = sb7.Z(parcel);
                int iQ52 = 0;
                String strN41 = null;
                String strN42 = null;
                String strN43 = null;
                String strN44 = null;
                String strN45 = null;
                String strN46 = null;
                while (parcel.dataPosition() < iZ22) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            strN41 = sb7.n(parcel, i24);
                            break;
                        case 2:
                            strN42 = sb7.n(parcel, i24);
                            break;
                        case 3:
                            strN43 = sb7.n(parcel, i24);
                            break;
                        case 4:
                            strN44 = sb7.n(parcel, i24);
                            break;
                        case 5:
                            strN45 = sb7.n(parcel, i24);
                            break;
                        case 6:
                            iQ52 = sb7.Q(parcel, i24);
                            break;
                        case 7:
                            strN46 = sb7.n(parcel, i24);
                            break;
                        default:
                            sb7.V(parcel, i24);
                            break;
                    }
                }
                sb7.t(parcel, iZ22);
                return new cr8(strN41, strN42, strN43, strN44, strN45, iQ52, strN46);
            default:
                int iZ23 = sb7.Z(parcel);
                int iQ53 = 0;
                boolean zL26 = false;
                boolean zL27 = false;
                boolean zL28 = false;
                boolean zL29 = false;
                boolean zL30 = false;
                String strN47 = null;
                String strN48 = null;
                String strN49 = null;
                String strN50 = null;
                String strN51 = null;
                while (parcel.dataPosition() < iZ23) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 2:
                            iQ53 = sb7.Q(parcel, i25);
                            break;
                        case 3:
                            zL26 = sb7.L(parcel, i25);
                            break;
                        case 4:
                            zL27 = sb7.L(parcel, i25);
                            break;
                        case 5:
                            strN47 = sb7.n(parcel, i25);
                            break;
                        case 6:
                            strN48 = sb7.n(parcel, i25);
                            break;
                        case 7:
                            strN49 = sb7.n(parcel, i25);
                            break;
                        case '\b':
                            strN50 = sb7.n(parcel, i25);
                            break;
                        case '\t':
                            strN51 = sb7.n(parcel, i25);
                            break;
                        case '\n':
                            zL28 = sb7.L(parcel, i25);
                            break;
                        case 11:
                            zL29 = sb7.L(parcel, i25);
                            break;
                        case '\f':
                            zL30 = sb7.L(parcel, i25);
                            break;
                        default:
                            sb7.V(parcel, i25);
                            break;
                    }
                }
                sb7.t(parcel, iZ23);
                return new zyc(iQ53, zL26, zL27, strN47, strN48, strN49, strN50, strN51, zL28, zL29, zL30);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tnc[i];
            case 1:
                return new xnc[i];
            case 2:
                return new aoc[i];
            case 3:
                return new coc[i];
            case 4:
                return new doc[i];
            case 5:
                return new foc[i];
            case 6:
                return new hoc[i];
            case 7:
                return new joc[i];
            case 8:
                return new gg2[i];
            case 9:
                return new oj4[i];
            case 10:
                return new ooc[i];
            case 11:
                return new rpc[i];
            case 12:
                return new tpc[i];
            case 13:
                return new wpc[i];
            case 14:
                return new hm1[i];
            case 15:
                return new xqc[i];
            case 16:
                return new nd7[i];
            case 17:
                return new CastDevice[i];
            case 18:
                return new etc[i];
            case 19:
                return new te7[i];
            case 20:
                return new kvc[i];
            case 21:
                return new cr8[i];
            default:
                return new zyc[i];
        }
    }
}
