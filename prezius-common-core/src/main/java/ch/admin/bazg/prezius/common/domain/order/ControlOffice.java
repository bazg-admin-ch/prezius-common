package ch.admin.bazg.prezius.common.domain.order;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ControlOffice {
    BAZG("00", "BAZG", false, false, false, Tenant.BAZG),
    ZEMK("01", "ZEMK", false, true, true, Tenant.BAZG),
    BIEC("02", "BIEC", true, true, true, Tenant.BAZG),
    NOIC("03", "NOIC", true, false, true, Tenant.BAZG),
    VSGC("04", "VSGC", true, false, true, Tenant.BAZG),
    CFEC("05", "CFEC", true, true,true, Tenant.BAZG),
    GDPC("06", "GDPC", true, true, true, Tenant.BAZG),
    ZFHC("07", "ZFHC", true, true, true, Tenant.BAZG),
    BASC("08", "BASC", false, true, false, Tenant.BAZG),
    CDFC("09", "CDFC", true, true, true, Tenant.NE);

    private final String code;
    private final String name;
    private final boolean canDoHallmarkProcess;
    private final boolean canDoAnalysisProcess;
    private final boolean canDoContractProcess;
    private final Tenant tenant;
}
