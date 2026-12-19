package com.euphony.lead_break_alert.fabric;

import com.euphony.lead_break_alert.LeadBreakAlert;
import net.fabricmc.api.ModInitializer;

public final class LeadBreakAlertFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        LeadBreakAlert.init();
    }
}
