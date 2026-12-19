package com.euphony.lead_break_alert.neoforge;

import com.euphony.lead_break_alert.LeadBreakAlert;
import net.neoforged.fml.common.Mod;

@Mod(LeadBreakAlert.MOD_ID)
public final class LeadBreakAlertNeoForge {
    public LeadBreakAlertNeoForge() {
        LeadBreakAlert.init();
    }
}
